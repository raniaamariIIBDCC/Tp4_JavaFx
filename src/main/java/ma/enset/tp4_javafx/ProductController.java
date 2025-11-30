package ma.enset.tp4_javafx;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    @FXML
    private TextField namefield;
    @FXML
    private TextField pricefield;
    @FXML
    private ListView<Product> productListView;

    private List<Product> productList = new ArrayList<>();

    @FXML
    private void addProduct() {
        String name = namefield.getText();
        double price;

        try {
            price = Double.parseDouble(pricefield.getText());
            Product product = new Product(price, name);
            productList.add(product);
            productListView.getItems().add(product);
            namefield.clear();
            pricefield.clear();
        } catch (NumberFormatException e){
            System.out.println("Veuillez entrer un prix valide");
        }
    }
}
