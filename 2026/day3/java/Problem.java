public class Problem {
    
    public int problemPart1(String[] input) {
        int treeSquareCount = 0;

        for (int row = 0; row < input.length-1; row++) {
            for (int col = 0; col < input[row].length()-1; col++) {
                char topLeftTree = input[row].charAt(col);
                if (topLeftTree == '#') {
                    for (int nextRow = row+1; nextRow < input.length; nextRow++) {
                        int offset = nextRow - row;
                        if (col+offset >= input[row].length()) {
                            break;
                        }
                        char bottomLeftTree = input[row+offset].charAt(col);
                        char bottomRightTree = input[row+offset].charAt(col+offset);
                        char topRightTree = input[row].charAt(col+offset);
                        if (bottomLeftTree == '#' && bottomRightTree == '#' && topRightTree == '#') {
                            treeSquareCount++;
                        }
                    }
                }
            }
        }

        return treeSquareCount;
    }

    public int problemPart2(String[] input) {
        int treeSquareCount = 0;

        for (int row = 0; row < input.length-1; row++) {
            for (int col = 0; col < input[row].length()-1; col++) {
                char firstTree = input[row].charAt(col);
                if (firstTree == '#') {
                    // Right, then down
                    for (int nextRow = row; nextRow < input.length; nextRow++) {
                        for (int nextCol = col+1; nextCol < input[row].length(); nextCol++) {
                            char secondTree = input[nextRow].charAt(nextCol);
                            if (secondTree == '#') {
                                int colOffset = nextCol - col;
                                int rowOffset = nextRow - row;
                                int thirdTreeRow = nextRow + colOffset;
                                int thirdTreeCol = nextCol - rowOffset;
                                if (thirdTreeRow < input.length && thirdTreeCol >= 0 && thirdTreeCol < input[row].length()) {
                                    char thirdTree = input[thirdTreeRow].charAt(thirdTreeCol);
                                    if (thirdTree == '#') {
                                        int fourthTreeRow = thirdTreeRow - rowOffset;
                                        int fourthTreeCol = thirdTreeCol - colOffset;
                                        if (fourthTreeRow < input.length && fourthTreeCol >= 0 && fourthTreeCol < input[row].length()) {
                                            char fourthTree = input[fourthTreeRow].charAt(fourthTreeCol);
                                            if (fourthTree == '#') {
                                                treeSquareCount++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return treeSquareCount;
    }
}