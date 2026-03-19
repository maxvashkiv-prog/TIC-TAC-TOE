package example;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        String[][] board = {
                {"1\uFE0F⃣", "2\uFE0F⃣", "3\uFE0F⃣"},
                {"4\uFE0F⃣", "5\uFE0F⃣", "6\uFE0F⃣"},
                {"7\uFE0F⃣", "8\uFE0F⃣", "9\uFE0F⃣"}
        };

        System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
        System.out.println("---------");
        System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
        System.out.println("---------");
        System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);

        Scanner scanner = new Scanner(System.in);
        boolean validMove = false;
        for (; !validMove; ) {
            // ввід
            // якщо клітинка вільна -> validMove = true
            // інакше "Клітинка зайнята"

            for (int x = 0; x < 5; x++) {

                System.out.println("Вибери X від 1-9: ");
                char symbol = scanner.next().charAt(0);

                if (symbol == '1') {
                    if (board[0][0].equals("❌") || board[0][0].equals("🟢")) {
                    } else {
                        board[0][0] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '2') {
                    if (board[0][1].equals("❌") || board[0][1].equals("🟢")) {
                    } else {
                        board[0][1] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '3') {
                    if (board[0][2].equals("❌") || board[0][2].equals("🟢")) {
                    } else {
                        board[0][2] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '4') {
                    if (board[1][0].equals("❌") || board[1][0].equals("🟢")) {
                    } else {
                        board[1][0] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '5') {
                    if (board[1][1].equals("❌") || board[1][1].equals("🟢")) {
                    } else {
                        board[1][1] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '6') {
                    if (board[1][2].equals("❌") || board[1][2].equals("🟢")) {
                    } else {
                        board[1][2] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '7') {
                    if (board[2][0].equals("❌") || board[2][0].equals("🟢")) {
                    } else {
                        board[2][0] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '8') {
                    if (board[2][1].equals("❌") || board[2][1].equals("🟢")) {
                    } else {
                        board[2][1] = "❌";
                        validMove = true;
                    }
                } else if (symbol == '9') {
                    if (board[2][2].equals("❌") || board[2][2].equals("🟢")) {
                    } else {
                        board[2][2] = "❌";
                        validMove = true;
                    }
                }

                System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
                System.out.println("---------");
                System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
                System.out.println("---------");
                System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);

                if ((board[0][0].equals(board[0][1]) && board[0][1].equals(board[0][2])) ||
                        (board[1][0].equals(board[1][1]) && board[1][1].equals(board[1][2])) ||
                        (board[2][0].equals(board[2][1]) && board[2][1].equals(board[2][2])) ||
                        (board[0][0].equals(board[1][0]) && board[1][0].equals(board[2][0])) ||
                        (board[0][1].equals(board[1][1]) && board[1][1].equals(board[2][1])) ||
                        (board[0][2].equals(board[1][2]) && board[1][2].equals(board[2][2])) ||
                        (board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2])) ||
                        (board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0]))) {
                    boolean isFull = true;

                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            if (!board[i][j].equals("❌") && !board[i][j].equals("🟢")) {
                                isFull = false;
                            }
                        }
                    }

                    if (isFull) {
                        System.out.println("Нічия (кінець гри)");
                        return;
                    }
                    System.out.println("X WIN");
                    return;
                }
                boolean invalid = false;
                for (; !invalid; ) {
                    System.out.println("Вибери O від 1-9: ");
                    char symbol1 = scanner.next().charAt(0);

                    if (symbol1 == '1') {
                        if (board[0][0].equals("🟢") || board[0][0].equals("❌")) {
                        } else {
                            board[0][0] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '2') {
                        if (board[0][1].equals("🟢") || board[0][1].equals("❌")) {
                        } else {
                            board[0][1] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '3') {
                        if (board[0][2].equals("🟢") || board[0][2].equals("❌")) {
                        } else {
                            board[0][2] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '4') {
                        if (board[1][0].equals("🟢") || board[1][0].equals("❌")) {
                        } else {
                            board[1][0] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '5') {
                        if (board[1][1].equals("🟢") || board[1][1].equals("❌")) {
                        } else {
                            board[1][1] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '6') {
                        if (board[1][2].equals("🟢") || board[1][2].equals("❌")) {
                        } else {
                            board[1][2] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '7') {
                        if (board[2][0].equals("🟢") || board[2][0].equals("❌")) {
                        } else {
                            board[2][0] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '8') {
                        if (board[2][1].equals("🟢") || board[2][1].equals("❌")) {
                        } else {
                            board[2][1] = "🟢";
                            invalid = true;
                        }
                    } else if (symbol1 == '9') {
                        if (board[2][2].equals("🟢") || board[2][2].equals("❌")) {
                        } else {
                            board[2][2] = "🟢";
                            invalid = true;
                        }
                    }
                    System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
                    System.out.println("---------");
                    System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
                    System.out.println("---------");
                    System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);

                    if ((board[0][0].equals(board[0][1]) && board[0][1].equals(board[0][2])) ||
                            (board[1][0].equals(board[1][1]) && board[1][1].equals(board[1][2])) ||
                            (board[2][0].equals(board[2][1]) && board[2][1].equals(board[2][2])) ||
                            (board[0][0].equals(board[1][0]) && board[1][0].equals(board[2][0])) ||
                            (board[0][1].equals(board[1][1]) && board[1][1].equals(board[2][1])) ||
                            (board[0][2].equals(board[1][2]) && board[1][2].equals(board[2][2])) ||
                            (board[0][0].equals(board[1][1]) && board[1][1].equals(board[2][2])) ||
                            (board[0][2].equals(board[1][1]) && board[1][1].equals(board[2][0]))) {
                        boolean isFull = true;

                        for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                if (!board[i][j].equals("❌") && !board[i][j].equals("🟢")) {
                                    isFull = false;
                                }
                            }
                        }

                        if (isFull) {
                            System.out.println("Нічия (кінець гри)");
                            return;
                        }
                        System.out.println("O WIN");
                        return;
                    }
                }
            }
        }
    }
}