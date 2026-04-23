package com.example.demo1;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;

import java.util.Random;

public class HelloController {
    Random rn = new Random();

    Button[][] buttons = new Button[3][3];
    private boolean[][] states = new boolean[3][3];

    private boolean[][] states_pet = new boolean[5][5];
    Button[][] buttons_pet = new Button[5][5];

    private int clicks = 0;
    @FXML
    private ToggleGroup velikost;
    @FXML
    private RadioButton tri,pet,sedm;

    @FXML
    private GridPane gridPane;
    @FXML
    private Label clickLabel;
    @FXML
    private Button newgameButton;


    @FXML
    public void initialize() {
        tri.setSelected(true);
        newGame();
    }


    @FXML
    protected void newGame(){
        gridPane.getChildren().clear();
        if (tri.isSelected()) {
            clicks = 0;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    Button button = new Button();
                    button.setPrefSize(80, 80);
                    buttons[row][col] = button;
                    int random = rn.nextInt(0, 2);
                    if (random == 1) {
                        states[row][col] = true;
                    } else {
                        states[row][col] = false;
                    }

                    nastavBarvu(row, col);
                    int r = row;
                    int c = col;
                    button.setOnAction(e -> {
                        prepni(r, c);
                        prepni(r - 1, c);
                        prepni(r + 1, c);
                        prepni(r, c - 1);
                        prepni(r, c + 1);
                        clicks++;
                        clickLabel.setText("Počet kliknutí: " + clicks);
                        checkState();
                    });

                    clickLabel.setText("Počet kliknutí: " + clicks);
                    gridPane.add(button, col, row);
                }
            }
        } else if (pet.isSelected()) {

            clicks = 0;
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {
                    Button button = new Button();
                    button.setPrefSize(50, 50);
                    buttons_pet[row][col] = button;
                    int random = rn.nextInt(0, 2);
                    if (random == 1) {
                        states_pet[row][col] = true;
                    } else {
                        states_pet[row][col] = false;
                    }

                    nastavBarvu(row, col);
                    int r = row;
                    int c = col;
                    button.setOnAction(e -> {
                        prepni(r, c);
                        prepni(r - 1, c);
                        prepni(r + 1, c);
                        prepni(r, c - 1);
                        prepni(r, c + 1);
                        clicks++;
                        clickLabel.setText("Počet kliknutí: " + clicks);
                        checkState();
                    });

                    clickLabel.setText("Počet kliknutí: " + clicks);
                    gridPane.add(button, col, row);
                }
            }
        }
    }

    @FXML
    public void prepni(int row, int col) {
        if (tri.isSelected()) {
            if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                states[row][col] = !states[row][col];
                nastavBarvu(row, col);
            }
        } else if (pet.isSelected()) {
            if (row >= 0 && row < 5 && col >= 0 && col < 5) {
                states_pet[row][col] = !states_pet[row][col];
                nastavBarvu(row, col);
            }
        }
    }

    public void nastavBarvu(int row, int col) {
        if (tri.isSelected()) {
            if (states[row][col]) {
                buttons[row][col].setStyle("-fx-background-color: red;");
            } else {
                buttons[row][col].setStyle("-fx-background-color: lightgray;");
            }
        } else if (pet.isSelected()) {
            if (states_pet[row][col]) {
                buttons_pet[row][col].setStyle("-fx-background-color: red;");
            } else {
                buttons_pet[row][col].setStyle("-fx-background-color: lightgray;");
            }
        }
    }

    private void checkState() {
        int out = 0;
        if (tri.isSelected()) {
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (!states[row][col]) {
                        out++;
                    }
                }
            }
            if (out == 9) {
                System.out.println("Vyhral jsi");
            }
        } else if (pet.isSelected()) {
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {
                    if (!states_pet[row][col]) {
                        out++;
                    }
                }
            }
            if (out == 25) {
                System.out.println("Vyhral jsi");
            }
        }
    }


}
