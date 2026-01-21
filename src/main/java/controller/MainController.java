package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import model.Product;
import service.InventoryService;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class MainController {

    private final InventoryService service = InventoryService.get();
    public Button handleLogout;

    @FXML private TextField nameField, categoryField, qtyField, priceField, searchField;
    @FXML private TableView<Product> table;
    @FXML private TableColumn<Product, Integer> idCol, qtyCol;
    @FXML private TableColumn<Product, String> nameCol, categoryCol;
    @FXML private TableColumn<Product, Double> priceCol;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(data -> data.getValue().idProperty().asObject());
        nameCol.setCellValueFactory(data -> data.getValue().nameProperty());
        categoryCol.setCellValueFactory(data -> data.getValue().categoryProperty());
        qtyCol.setCellValueFactory(data -> data.getValue().quantityProperty().asObject());
        priceCol.setCellValueFactory(data -> data.getValue().priceProperty().asObject());


        FilteredList<Product> filtered = new FilteredList<>(service.getProducts(), p -> true);
        table.setItems(filtered);


        searchField.textProperty().addListener((a,b,c) ->
                filtered.setPredicate(p ->
                        c.isEmpty() ||
                                p.getName().toLowerCase().contains(c.toLowerCase()) ||
                                p.getCategory().toLowerCase().contains(c.toLowerCase())
                )
        );

        table.setItems(filtered);
    }

    @FXML
    private void handleAdd() {
        service.add(
                nameField.getText(),
                categoryField.getText(),
                Integer.parseInt(qtyField.getText()),
                Double.parseDouble(priceField.getText())
        );


    }

    @FXML
    private void handleDelete() {
        service.delete(table.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void handleLogout(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/jaxeme/view/loginpage.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        }





    }

