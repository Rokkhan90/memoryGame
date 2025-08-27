package com.rokkhan.memorygame;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.geometry.Insets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GameController {

    private final List<String> memoryImages = Arrays.asList(
            "ring.png", "amulett.png", "poison.png", "hbook.png", "abook.png",
            "stone.png", "mpotion.png", "hpotion.png", "horse.png", "cat.png",
            "goblin.png", "harpyie.png", "treant.png", "draco.png", "hydra.png",
            "wolf.png", "shield.png", "staff.png", "axe.png", "kolben.png", "bow.png",
            "wand.png", "sword.png", "dolch.png", "rogue.png", "paladin.png", "druid.png",
            "warlock.png", "hunter.png", "shamane.png", "mage.png", "warrior.png"
    );

    private Button firstCard = null;
    private Button secondCard = null;
    private boolean canClick = true;

    @FXML private GridPane gridPane;
    @FXML private MenuItem newGame3x4, newGame4x4, newGame3x6, newGame6x6, newGame8x4, newGame8x6, newGame8x8;
    @FXML private MenuItem closeItem, aboutItem;

    private final Image cardBack = new Image(getClass().getResource("/images/cardback.png").toExternalForm());

    @FXML
    public void initialize() {
        newGame3x4.setOnAction(e -> startNewGame(3, 4));
        newGame4x4.setOnAction(e -> startNewGame(4, 4));
        newGame3x6.setOnAction(e -> startNewGame(3, 6));
        newGame6x6.setOnAction(e -> startNewGame(6, 6));
        newGame8x4.setOnAction(e -> startNewGame(4, 8));
        newGame8x6.setOnAction(e -> startNewGame(6, 8));
        newGame8x8.setOnAction(e -> startNewGame(8, 8));

        closeItem.setOnAction(e -> ((Stage) gridPane.getScene().getWindow()).close());
        aboutItem.setOnAction(e -> System.out.println("Memory Game – JavaFX Edition"));
    }

    private void startNewGame(int rows, int cols) {
        List<String> shuffledImages = new ArrayList<>(memoryImages);
        Collections.shuffle(shuffledImages);

        List<String> selectedImages = new ArrayList<>();
        for (int i = 0; i < (rows * cols) / 2; i++) {
            String name = shuffledImages.get(i);
            selectedImages.add(name);
            selectedImages.add(name);
        }
        Collections.shuffle(selectedImages);
        java.util.Collections.shuffle(selectedImages);
        createGrid(rows, cols, selectedImages);
        resizeWindow(rows, cols);
    }

    private void createGrid(int rows, int cols, List<String> imageNames) {
        gridPane.getChildren().clear();
        gridPane.getColumnConstraints().clear();
        gridPane.getRowConstraints().clear();

        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setPadding(new Insets(10));

        for (int i = 0; i < cols; i++) {
            ColumnConstraints col = new ColumnConstraints(100);
            gridPane.getColumnConstraints().add(col);
        }

        for (int i = 0; i < rows; i++) {
            RowConstraints row = new RowConstraints(100);
            gridPane.getRowConstraints().add(row);
        }
        gridPane.setAlignment(Pos.CENTER);

        int index = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                String imageName = imageNames.get(index++);
                Image frontImage = new Image(getClass().getResource("/images/" + imageName).toExternalForm());

                Button card = new Button();
                card.setPrefSize(100, 100);
                card.setMaxSize(100, 100);
                card.setMinSize(100,100);
                card.setGraphic(createScaledImageView(cardBack, card));
                card.setUserData(frontImage);

                card.setOnAction(e -> handleCardClick(card));
                gridPane.add(card, col, row);
            }
        }
    }

    private void handleCardClick(Button card) {
        if (!canClick || ((ImageView) card.getGraphic()).getImage() != cardBack) return;

        Image frontImage = (Image) card.getUserData();
        card.setGraphic(createScaledImageView(frontImage, card));

        if (firstCard == null) {
            firstCard = card;
        } else if (secondCard == null && card != firstCard) {
            secondCard = card;
            canClick = false;

            Image img1 = (Image) firstCard.getUserData();
            Image img2 = (Image) secondCard.getUserData();

            if (img1.getUrl().equals(img2.getUrl())) {
                firstCard = null;
                secondCard = null;
                canClick = true;
                checkGameWon();
            } else {
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(ev -> {
                    firstCard.setGraphic(createScaledImageView(cardBack, firstCard));
                    secondCard.setGraphic(createScaledImageView(cardBack, secondCard));
                    firstCard = null;
                    secondCard = null;
                    canClick = true;
                });
                pause.play();
            }
        }
    }

    private ImageView createScaledImageView(Image image, Button button) {
        ImageView imageView = new ImageView(image);
        imageView.setSmooth(true);
        imageView.fitWidthProperty().bind(button.widthProperty());
        imageView.fitHeightProperty().bind(button.heightProperty());
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private void checkGameWon() {
        boolean allRevealed = gridPane.getChildren().stream()
                .filter(node -> node instanceof Button)
                .map(node -> (Button) node)
                .allMatch(btn -> ((ImageView) btn.getGraphic()).getImage() != cardBack);

        if (allRevealed) {
            System.out.println("🎉 Glückwunsch! Du hast alle Paare gefunden.");

        }
    }

    private void resizeWindow(int rows, int cols) {
        Stage stage = (Stage) gridPane.getScene().getWindow();

        int cardSize = 100;
        int hgap = 5;
        int vgap = 5;
        int spacing = 10;
        int padding = 2;
        int menuHeight = 20;

        int gridWidth = cols * cardSize + (cols - 1) * hgap + padding;
        int gridHeight = rows * cardSize + (rows - 1) * vgap + padding;

        int totalWidth = gridWidth + padding * 2;
        int totalHeight = gridHeight + padding * 2 + spacing + menuHeight;

        gridPane.setPrefSize(gridWidth, gridHeight);

        stage.setWidth(totalWidth);
        stage.setHeight(totalHeight);
        stage.sizeToScene();
        stage.centerOnScreen();
        //int buttonSize = 100;
        //stage.setMinWidth(cols * buttonSize + padding);
        //stage.setMinHeight(rows * buttonSize + padding);
        //stage.setWidth(cols * buttonSize + padding);
        //stage.setHeight(rows * buttonSize + padding);
    }
}