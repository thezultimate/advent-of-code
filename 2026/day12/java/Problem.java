import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Problem {

    public record RoomMap(String[] recursive, String[] mundane) {}
    public record Door(long row, long col, String side) {}
    public record Edge(Door target, long distance) {}
    public record DoorOffsets(int left, int right, int up, int down) {}
    public record BoundaryDoor(String side, long offset, Door node) {}
    public record RoomGraph(Map<Door, List<Edge>> graph, List<BoundaryDoor> boundaryDoors, long width, long height, Map<Door, Integer> componentByDoor, int componentCount) {}
    public record PlacedRoom(RoomGraph room, long rowOffset, long colOffset, int firstComponent) {}
    public record ExposedDoor(BoundaryDoor door, int component) {}
    public record DoorLink(Door from, Door to, int component) {}
    public record DfsFrame(Door door, Door parent, Iterator<Door> neighbors) {}
    public record BlockEdge(Door from, Door to) {}
    
    public long problemPart1(String[] input, int recursiveExpansionRound) {
        // Tried building the whole grid, too large, failed. The large graph should be compressed into a more manageable representation.
        
        Map<String, RoomMap> roomMap = getRoomMap(input); // Get the mapping of room names to their recursive and mundane layouts.
        Map<String, RoomGraph> childRooms = new HashMap<>();
        for (Map.Entry<String, RoomMap> entry : roomMap.entrySet())
            childRooms.put(entry.getKey(), buildMundaneRoom(entry.getValue().mundane()));
        for (int round = 0; round < recursiveExpansionRound; round++) {
            Map<String, RoomGraph> nextRooms = new HashMap<>();
            for (Map.Entry<String, RoomMap> entry : roomMap.entrySet())
                nextRooms.put(entry.getKey(), assembleRoom(entry.getValue().recursive(), childRooms, false));
            childRooms = nextRooms;
        }

        RoomGraph workshop = assembleRoom(roomMap.get("T").recursive(), childRooms, true);
        List<Door> entrances = new ArrayList<>();
        Set<Door> exits = new HashSet<>();
        for (BoundaryDoor door : workshop.boundaryDoors()) {
            if (door.side().equals("left"))
                entrances.add(door.node());
            else if (door.side().equals("right"))
                exits.add(door.node());
        }
        return dijkstra(workshop.graph(), entrances, exits);
    }

    public RoomGraph buildMundaneRoom(String[] input) {
        DoorOffsets offsets = getDoorOffsets(input);
        int lastRow = input.length - 1;
        int lastCol = input[0].length() - 1;
        List<BoundaryDoor> boundaryDoors = List.of(
            new BoundaryDoor("left", offsets.left(), new Door(offsets.left(), 0, "left")),
            new BoundaryDoor("right", offsets.right(), new Door(offsets.right(), lastCol, "right")),
            new BoundaryDoor("up", offsets.up(), new Door(0, offsets.up(), "up")),
            new BoundaryDoor("down", offsets.down(), new Door(lastRow, offsets.down(), "down"))
        );
        Map<String, Long> distances = getMundaneDoorsShortestPaths(input, offsets);
        Map<Door, List<Edge>> graph = new HashMap<>();
        for (BoundaryDoor from : boundaryDoors) {
            List<Edge> edges = new ArrayList<>();
            for (BoundaryDoor to : boundaryDoors) {
                Long distance = distances.get(from.side() + ":" + to.side());
                if (distance != null)
                    edges.add(new Edge(to.node(), distance));
            }
            graph.put(from.node(), edges);
        }
        return indexRoomGraph(graph, boundaryDoors, input[0].length(), input.length);
    }

    public RoomGraph assembleRoom(String[] recursiveTemplate, Map<String, RoomGraph> childRooms, boolean workshop) {
        int tileRows = recursiveTemplate.length;
        int tileCols = recursiveTemplate[0].length();
        String firstRoomName = String.valueOf(recursiveTemplate[0].charAt(0));
        RoomGraph firstRoom = childRooms.get(firstRoomName);
        long childWidth = firstRoom.width();
        long childHeight = firstRoom.height();
        PlacedRoom[][] tiles = new PlacedRoom[tileRows][tileCols];
        int componentCount = 0;
        for (int row = 0; row < tileRows; row++) {
            for (int col = 0; col < tileCols; col++) {
                String roomName = String.valueOf(recursiveTemplate[row].charAt(col));
                RoomGraph child = childRooms.get(roomName);
                tiles[row][col] = new PlacedRoom(child, row * childHeight, col * childWidth, componentCount);
                componentCount += child.componentCount();
            }
        }

        int[] parents = new int[componentCount];
        for (int i = 0; i < parents.length; i++)
            parents[i] = i;
        List<DoorLink> links = new ArrayList<>();
        List<ExposedDoor> exposedDoors = new ArrayList<>();
        for (int row = 0; row < tileRows; row++) {
            for (int col = 0; col < tileCols; col++) {
                PlacedRoom tile = tiles[row][col];
                for (BoundaryDoor door : tile.room().boundaryDoors()) {
                    String side = door.side();
                    boolean verticalSide = side.equals("left") || side.equals("right");
                    boolean exposed = (col == 0 && side.equals("left"))
                            || (col == tileCols - 1 && side.equals("right"))
                            || (!workshop && ((row == 0 && side.equals("up"))
                            || (row == tileRows - 1 && side.equals("down"))));
                    if (exposed) {
                        long offset = door.offset() + (verticalSide ? tile.rowOffset() : tile.colOffset());
                        Door node = moveDoor(door.node(), tile.rowOffset(), tile.colOffset());
                        int component = tile.firstComponent() + tile.room().componentByDoor().get(door.node());
                        exposedDoors.add(new ExposedDoor(new BoundaryDoor(side, offset, node), component));
                    }
                }
                if (col + 1 < tileCols)
                    linkRooms(tile, "right", tiles[row][col + 1], "left", parents, links);
                if (row + 1 < tileRows)
                    linkRooms(tile, "down", tiles[row + 1][col], "up", parents, links);
            }
        }

        int[] boundaryCounts = new int[componentCount];
        boolean[] reachesLeft = new boolean[componentCount];
        boolean[] reachesRight = new boolean[componentCount];
        for (ExposedDoor exposed : exposedDoors) {
            int root = findComponent(parents, exposed.component());
            boundaryCounts[root]++;
            if (exposed.door().side().equals("left"))
                reachesLeft[root] = true;
            if (exposed.door().side().equals("right"))
                reachesRight[root] = true;
        }
        boolean[] keep = new boolean[componentCount];
        for (int i = 0; i < componentCount; i++) {
            int root = findComponent(parents, i);
            keep[i] = workshop ? reachesLeft[root] && reachesRight[root] : boundaryCounts[root] >= 2;
        }

        Map<Door, List<Edge>> graph = new HashMap<>();
        for (PlacedRoom[] tileRow : tiles) {
            for (PlacedRoom tile : tileRow) {
                for (Map.Entry<Door, List<Edge>> entry : tile.room().graph().entrySet()) {
                    if (!keep[tile.firstComponent() + tile.room().componentByDoor().get(entry.getKey())])
                        continue;
                    Door from = moveDoor(entry.getKey(), tile.rowOffset(), tile.colOffset());
                    List<Edge> edges = new ArrayList<>();
                    for (Edge edge : entry.getValue()) {
                        Door to = moveDoor(edge.target(), tile.rowOffset(), tile.colOffset());
                        edges.add(new Edge(to, edge.distance()));
                    }
                    graph.put(from, edges);
                }
            }
        }
        for (DoorLink link : links) {
            if (keep[link.component()]) {
                graph.get(link.from()).add(new Edge(link.to(), 1));
                graph.get(link.to()).add(new Edge(link.from(), 1));
            }
        }
        List<BoundaryDoor> boundaryDoors = new ArrayList<>();
        for (ExposedDoor exposed : exposedDoors) {
            if (keep[exposed.component()])
                boundaryDoors.add(exposed.door());
        }
        return compressRoomGraph(graph, boundaryDoors, tileCols * childWidth, tileRows * childHeight);
    }

    public Door moveDoor(Door door, long rowOffset, long colOffset) {
        return new Door(door.row() + rowOffset, door.col() + colOffset, door.side());
    }

    public RoomGraph compressRoomGraph(Map<Door, List<Edge>> graph, List<BoundaryDoor> boundaryDoors, long width, long height) {
        Set<Door> boundary = new HashSet<>();
        for (BoundaryDoor door : boundaryDoors)
            boundary.add(door.node());

        Map<Door, Map<Door, Long>> neighbors = new HashMap<>();
        for (Map.Entry<Door, List<Edge>> entry : graph.entrySet()) {
            Map<Door, Long> distances = new HashMap<>();
            for (Edge edge : entry.getValue()) {
                Long previous = distances.get(edge.target());
                if (previous == null || edge.distance() < previous)
                    distances.put(edge.target(), edge.distance());
            }
            neighbors.put(entry.getKey(), distances);
        }

        graph.clear();

        contractCorridors(neighbors, boundary);
        while (contractBlocks(neighbors, boundary))
            contractCorridors(neighbors, boundary);

        for (Map.Entry<Door, Map<Door, Long>> entry : neighbors.entrySet()) {
            List<Edge> edges = new ArrayList<>();
            for (Map.Entry<Door, Long> edge : entry.getValue().entrySet())
                edges.add(new Edge(edge.getKey(), edge.getValue()));
            graph.put(entry.getKey(), edges);
        }
        return indexRoomGraph(graph, boundaryDoors, width, height);
    }

    public void contractCorridors(Map<Door, Map<Door, Long>> neighbors, Set<Door> boundary) {
        Deque<Door> pending = new ArrayDeque<>();
        for (Door door : neighbors.keySet()) {
            if (!boundary.contains(door) && neighbors.get(door).size() <= 2)
                pending.add(door);
        }
        while (!pending.isEmpty()) {
            Door door = pending.remove();
            Map<Door, Long> adjacent = neighbors.remove(door);
            if (adjacent == null)
                continue;

            List<Door> ends = new ArrayList<>(adjacent.keySet());
            for (Door end : ends)
                neighbors.get(end).remove(door);

            if (ends.size() == 2) {
                Door first = ends.get(0);
                Door second = ends.get(1);
                long distance = adjacent.get(first) + adjacent.get(second);
                keepShorterEdge(neighbors, first, second, distance);
            }
            for (Door end : ends) {
                if (!boundary.contains(end) && neighbors.get(end).size() <= 2)
                    pending.add(end);
            }
        }

    }

    public boolean contractBlocks(Map<Door, Map<Door, Long>> neighbors, Set<Door> boundary) {
        List<Set<Door>> blocks = findBlocks(neighbors);
        Map<Door, Integer> blockCounts = new HashMap<>();
        for (Set<Door> block : blocks) {
            for (Door door : block)
                blockCounts.put(door, blockCounts.getOrDefault(door, 0) + 1);
        }

        boolean changed = false;
        for (Set<Door> block : blocks) {
            List<Door> ports = new ArrayList<>(2);
            for (Door door : block) {
                if (boundary.contains(door) || blockCounts.get(door) > 1)
                    ports.add(door);
                if (ports.size() > 2)
                    break;
            }
            if (ports.size() > 2 || block.size() == ports.size())
                continue;

            if (ports.size() == 2) {
                Map<Door, List<Edge>> blockGraph = new HashMap<>();
                for (Door door : block) {
                    List<Edge> edges = new ArrayList<>();
                    for (Map.Entry<Door, Long> edge : neighbors.get(door).entrySet()) {
                        if (block.contains(edge.getKey()))
                            edges.add(new Edge(edge.getKey(), edge.getValue()));
                    }
                    blockGraph.put(door, edges);
                }
                Door first = ports.get(0);
                Door second = ports.get(1);
                long distance = dijkstra(blockGraph, List.of(first), Set.of(second));
                keepShorterEdge(neighbors, first, second, distance);
            }
            for (Door door : block) {
                if (ports.contains(door))
                    continue;
                for (Door neighbor : neighbors.remove(door).keySet())
                    neighbors.get(neighbor).remove(door);
            }
            changed = true;
        }
        return changed;
    }

    public List<Set<Door>> findBlocks(Map<Door, Map<Door, Long>> neighbors) {
        List<Set<Door>> blocks = new ArrayList<>();
        Map<Door, Integer> discovery = new HashMap<>();
        Map<Door, Integer> low = new HashMap<>();
        Deque<DfsFrame> pending = new ArrayDeque<>();
        Deque<BlockEdge> edges = new ArrayDeque<>();
        int nextIndex = 0;
        for (Door start : neighbors.keySet()) {
            if (discovery.containsKey(start))
                continue;
            discovery.put(start, nextIndex);
            low.put(start, nextIndex++);
            pending.push(new DfsFrame(start, null, neighbors.get(start).keySet().iterator()));

            while (!pending.isEmpty()) {
                DfsFrame frame = pending.peek();
                Door current = frame.door();
                Door parent = frame.parent();
                if (frame.neighbors().hasNext()) {
                    Door next = frame.neighbors().next();
                    if (next.equals(parent))
                        continue;
                    Integer index = discovery.get(next);
                    if (index == null) {
                        edges.push(new BlockEdge(current, next));
                        discovery.put(next, nextIndex);
                        low.put(next, nextIndex++);
                        pending.push(new DfsFrame(next, current, neighbors.get(next).keySet().iterator()));
                    } else if (index < discovery.get(current)) {
                        edges.push(new BlockEdge(current, next));
                        low.put(current, Math.min(low.get(current), index));
                    }
                    continue;
                }

                pending.pop();
                if (parent == null)
                    continue;
                int earliest = low.get(current);
                low.put(parent, Math.min(low.get(parent), earliest));
                if (earliest >= discovery.get(parent)) {
                    // This subtree cannot reach above the parent without going through it.
                    Set<Door> block = new HashSet<>();
                    BlockEdge edge;
                    do {
                        edge = edges.pop();
                        block.add(edge.from());
                        block.add(edge.to());
                    } while (!edge.from().equals(parent) || !edge.to().equals(current));
                    blocks.add(block);
                }
            }
        }
        return blocks;
    }

    public void keepShorterEdge(Map<Door, Map<Door, Long>> neighbors, Door first, Door second, long distance) {
        Long direct = neighbors.get(first).get(second);
        if (direct == null || distance < direct) {
            neighbors.get(first).put(second, distance);
            neighbors.get(second).put(first, distance);
        }
    }

    public RoomGraph indexRoomGraph(Map<Door, List<Edge>> graph, List<BoundaryDoor> boundaryDoors, long width, long height) {
        Map<Door, Integer> componentByDoor = new HashMap<>();
        Deque<Door> pending = new ArrayDeque<>();
        int componentCount = 0;
        for (Door start : graph.keySet()) {
            if (componentByDoor.putIfAbsent(start, componentCount) != null)
                continue;
            pending.add(start);
            while (!pending.isEmpty()) {
                Door current = pending.remove();
                for (Edge edge : graph.get(current)) {
                    if (componentByDoor.putIfAbsent(edge.target(), componentCount) == null)
                        pending.add(edge.target());
                }
            }
            componentCount++;
        }
        return new RoomGraph(graph, boundaryDoors, width, height, componentByDoor, componentCount);
    }

    public int findComponent(int[] parents, int component) {
        while (parents[component] != component) {
            parents[component] = parents[parents[component]];
            component = parents[component];
        }
        return component;
    }

    public void linkRooms(PlacedRoom currentRoom, String currentSide, PlacedRoom neighborRoom, String neighborSide, int[] parents, List<DoorLink> links) {
        Map<Long, Door> neighborByOffset = new HashMap<>();
        for (BoundaryDoor neighbor : neighborRoom.room().boundaryDoors()) {
            if (neighbor.side().equals(neighborSide))
                neighborByOffset.put(neighbor.offset(), neighbor.node());
        }
        for (BoundaryDoor current : currentRoom.room().boundaryDoors()) {
            if (!current.side().equals(currentSide))
                continue;
            Door to = neighborByOffset.get(current.offset());
            if (to == null)
                continue;
            Door from = current.node();
            int fromComponent = currentRoom.firstComponent() + currentRoom.room().componentByDoor().get(from);
            int toComponent = neighborRoom.firstComponent() + neighborRoom.room().componentByDoor().get(to);
            parents[findComponent(parents, fromComponent)] = findComponent(parents, toComponent);
            links.add(new DoorLink(moveDoor(from, currentRoom.rowOffset(), currentRoom.colOffset()), moveDoor(to, neighborRoom.rowOffset(), neighborRoom.colOffset()), fromComponent));
        }
    }

    public Map<String, Problem.RoomMap> getRoomMap(String[] input) {
        Map<String, RoomMap> roomMap = new HashMap<>();

        int index = 0;
        while (index < input.length) {
            if (input[index].isBlank()) {
                index++;
                continue;
            }

            String header = input[index];
            String name = header.substring("Room \"".length(), header.length() - 2);
            index++;

            while (index < input.length && input[index].isBlank())
                index++;
            int recursiveStart = index;
            while (index < input.length && !input[index].isBlank())
                index++;
            String[] recursive = Arrays.copyOfRange(input, recursiveStart, index);

            while (index < input.length && input[index].isBlank())
                index++;
            int mundaneStart = index;
            while (index < input.length && !input[index].isBlank() && !input[index].startsWith("Room \""))
                index++;
            String[] mundane = Arrays.copyOfRange(input, mundaneStart, index);

            roomMap.put(name, new RoomMap(recursive, mundane));
        }

        return roomMap;
    }

    public DoorOffsets getDoorOffsets(String[] input) {
        int lastRow = input.length - 1;
        int lastCol = input[0].length() - 1;
        int up = input[0].indexOf('.');
        int down = input[lastRow].indexOf('.');
        int left = -1;
        int right = -1;
        for (int row = 0; row < input.length; row++) {
            if (input[row].charAt(0) == '.')
                left = row;
            if (input[row].charAt(lastCol) == '.')
                right = row;
        }

        return new DoorOffsets(left, right, up, down);
    }

    public Map<String, Long> getMundaneDoorsShortestPaths(String[] input) {
        return getMundaneDoorsShortestPaths(input, getDoorOffsets(input));
    }

    public Map<String, Long> getMundaneDoorsShortestPaths(String[] input, DoorOffsets offsets) {
        Map<String, Long> shortestPaths = new HashMap<>();
        String topDoorCoordinate = "0," + offsets.up();
        String bottomDoorCoordinate = (input.length - 1) + "," + offsets.down();
        String leftDoorCoordinate = offsets.left() + ",0";
        String rightDoorCoordinate = offsets.right() + "," + (input[0].length() - 1);

        // Get shortest paths for mundane doors
        long leftRightShortestPath = bfs(input, leftDoorCoordinate, rightDoorCoordinate);
        if (leftRightShortestPath > 0) {
            shortestPaths.put("left:right", leftRightShortestPath);
            shortestPaths.put("right:left", leftRightShortestPath);
        }
        long topBottomShortestPath = bfs(input, topDoorCoordinate, bottomDoorCoordinate);
        if (topBottomShortestPath > 0) {
            shortestPaths.put("up:down", topBottomShortestPath);
            shortestPaths.put("down:up", topBottomShortestPath);
        }
        long topLeftShortestPath = bfs(input, topDoorCoordinate, leftDoorCoordinate);
        if (topLeftShortestPath > 0) {
            shortestPaths.put("up:left", topLeftShortestPath);
            shortestPaths.put("left:up", topLeftShortestPath);
        }
        long topRightShortestPath = bfs(input, topDoorCoordinate, rightDoorCoordinate);
        if (topRightShortestPath > 0) {
            shortestPaths.put("up:right", topRightShortestPath);
            shortestPaths.put("right:up", topRightShortestPath);
        }
        long bottomLeftShortestPath = bfs(input, bottomDoorCoordinate, leftDoorCoordinate);
        if (bottomLeftShortestPath > 0) {
            shortestPaths.put("down:left", bottomLeftShortestPath);
            shortestPaths.put("left:down", bottomLeftShortestPath);
        }
        long bottomRightShortestPath = bfs(input, bottomDoorCoordinate, rightDoorCoordinate);
        if (bottomRightShortestPath > 0) {
            shortestPaths.put("down:right", bottomRightShortestPath);
            shortestPaths.put("right:down", bottomRightShortestPath);
        }
                
        return shortestPaths;
    }

    public record CoordinateDistance(String coordinate, long distance) {}

    public long bfs(String[] input, String startCoordinate, String targetCoordinate) {
        Deque<CoordinateDistance> Q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        visited.add(startCoordinate);
        CoordinateDistance startCoordinateDistance = new CoordinateDistance(startCoordinate, 0);
        Q.add(startCoordinateDistance);

        while (!Q.isEmpty()) {
            CoordinateDistance current = Q.remove();
            String currentCoordinate = current.coordinate();
            long currentDistance = current.distance();
            if (currentCoordinate.equals(targetCoordinate))
                return currentDistance;
            
            String[] parts = currentCoordinate.split(",");
            int row = Integer.parseInt(parts[0]);
            int col = Integer.parseInt(parts[1]);

            // Left
            if (col > 0 && input[row].charAt(col - 1) == '.' && !visited.contains(row + "," + (col - 1))) {
                visited.add(row + "," + (col - 1));
                Q.add(new CoordinateDistance(row + "," + (col - 1), currentDistance + 1));
            }

            // Down
            if (row < input.length - 1 && input[row + 1].charAt(col) == '.' && !visited.contains((row + 1) + "," + col)) {
                visited.add((row + 1) + "," + col);
                Q.add(new CoordinateDistance((row + 1) + "," + col, currentDistance + 1));
            }

            // Right
            if (col < input[0].length() - 1 && input[row].charAt(col + 1) == '.' && !visited.contains(row + "," + (col + 1))) {
                visited.add(row + "," + (col + 1));
                Q.add(new CoordinateDistance(row + "," + (col + 1), currentDistance + 1));
            }

            // Up
            if (row > 0 && input[row - 1].charAt(col) == '.' && !visited.contains((row - 1) + "," + col)) {
                visited.add((row - 1) + "," + col);
                Q.add(new CoordinateDistance((row - 1) + "," + col, currentDistance + 1));
            }
        }

        return -1; // If target is not reachable
    }

    public record DoorDistance(Door door, long distance) {}

    public long dijkstra(Map<Door, List<Edge>> graph, List<Door> entrances, Set<Door> exits) {
        Map<Door, Long> bestDistances = new HashMap<>();
        List<DoorDistance> pending = new ArrayList<>();

        for (Door door : entrances) {
            bestDistances.put(door, 0L);
            pending.add(new DoorDistance(door, 0));
        }

        while (!pending.isEmpty()) {
            int cheapestIndex = 0;
            for (int i = 1; i < pending.size(); i++) {
                if (pending.get(i).distance() < pending.get(cheapestIndex).distance())
                    cheapestIndex = i;
            }

            DoorDistance current = pending.remove(cheapestIndex);
            Door door = current.door();
            long distance = current.distance();

            // Skip this entry if we've already found a shorter route to the door.
            if (distance > bestDistances.get(door))
                continue;

            if (exits.contains(door))
                return distance;

            List<Edge> outgoingEdges = graph.get(door);
            if (outgoingEdges == null)
                continue;

            for (Edge edge : outgoingEdges) {
                Door target = edge.target();
                long newDistance = distance + edge.distance();
                Long bestDistance = bestDistances.get(target);

                if (bestDistance == null || newDistance < bestDistance) {
                    bestDistances.put(target, newDistance);
                    pending.add(new DoorDistance(target, newDistance));
                }
            }
        }

        return -1; // No exit is reachable.
    }

    // public int problemPart2(String[] input) {
    //     return 0;
    // }
}