module pk_pack_sim {
    requires javafx.controls;
    requires javafx.fxml;

    opens pk_pack_sim to javafx.fxml;
    exports pk_pack_sim;
}
