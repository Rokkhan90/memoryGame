module com.rokkhan.memorygame {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.almasb.fxgl.all;

    opens com.rokkhan.memorygame to javafx.fxml;
    exports com.rokkhan.memorygame;
}