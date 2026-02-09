module javaherencia.proyectofinal {
    requires javafx.controls;
    requires javafx.fxml;

    opens javaherencia.proyectofinal to javafx.fxml;
    exports javaherencia.proyectofinal;
}
