package  ips.poo.view;

import ips.poo.model.Registration;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;
import java.util.List;

public class MainWindow extends BorderPane {

    private TextField nameTextField;
    private TextArea messageTextArea;
    private ComboBox<String> itemComboBox;

    private RadioButton option1;
    private RadioButton option2;
    private RadioButton option3;

    private Label totalRegistrationsLabel;

    private List<Registration> registrations;

    public MainWindow(int spacing) {
        registrations = new ArrayList<>();

        createControls();
        organizeLayout(spacing);
        updateTotalRegistrations();
    }

    private void createControls() {
        nameTextField = new TextField();

        messageTextArea = new TextArea();
        messageTextArea.setPrefRowCount(5);

        itemComboBox = new ComboBox<>();
        itemComboBox.getItems().addAll("Item A", "Item B", "Item C");
        itemComboBox.setValue("Item A");

        option1 = new RadioButton("Option 1");
        option2 = new RadioButton("Option 2");
        option3 = new RadioButton("Option 3");

        ToggleGroup group = new ToggleGroup();
        option1.setToggleGroup(group);
        option2.setToggleGroup(group);
        option3.setToggleGroup(group);

        option2.setSelected(true);

        totalRegistrationsLabel = new Label();
    }

    private void organizeLayout(int spacing) {
        setTop(createMenuBar());
        setCenter(createCenterPane(spacing));
        setBottom(createBottomPane());
    }

    private MenuBar createMenuBar() {
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu viewMenu = new Menu("View");
        Menu helpMenu = new Menu("Help");

        MenuItem newItem = new MenuItem("New");
        MenuItem exitItem = new MenuItem("Exit");

        newItem.setOnAction(event -> handleNew());
        exitItem.setOnAction(event -> handleExit());

        fileMenu.getItems().addAll(newItem, new SeparatorMenuItem(), exitItem);
        menuBar.getMenus().addAll(fileMenu, editMenu, viewMenu, helpMenu);

        return menuBar;
    }

    private GridPane createCenterPane(int spacing) {
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(12);

        Label optionsLabel = new Label("Options:");

        option1.setOnAction(event -> handleOptionSelected());
        option2.setOnAction(event -> handleOptionSelected());
        option3.setOnAction(event -> handleOptionSelected());

        HBox radioBox = new HBox(10, optionsLabel, option1, option2, option3);
        radioBox.setAlignment(Pos.CENTER_LEFT);

        Label comboLabel = new Label("Selecione:");

        itemComboBox.setOnAction(event -> handleComboSelection());

        HBox firstLine = new HBox(spacing, radioBox, comboLabel, itemComboBox);
        firstLine.setAlignment(Pos.CENTER_LEFT);

        Label nameLabel = new Label("Name:");
        nameTextField.setPrefWidth(350);
        nameTextField.setOnAction(event -> handleNameEntered());

        Label messageLabel = new Label("Message:");
        messageTextArea.setPrefWidth(350);

        grid.add(firstLine, 0, 0, 2, 1);
        grid.add(nameLabel, 0, 1);
        grid.add(nameTextField, 1, 1);
        grid.add(messageLabel, 0, 2);
        grid.add(messageTextArea, 1, 2);
        grid.add(totalRegistrationsLabel, 1, 3);

        return grid;
    }

    private HBox createBottomPane() {
        Button okButton = new Button("OK");
        Button cancelButton = new Button("Cancel");
        Button clearButton = new Button("Clear");

        okButton.setPrefWidth(100);
        cancelButton.setPrefWidth(100);
        clearButton.setPrefWidth(100);

        okButton.setOnAction(event -> handleOk());
        cancelButton.setOnAction(event -> handleCancel());
        clearButton.setOnAction(event -> handleClear());

        HBox buttonBox = new HBox(10, okButton, cancelButton, clearButton);
        buttonBox.setAlignment(Pos.CENTER_RIGHT);
        buttonBox.setPadding(new Insets(10));

        return buttonBox;
    }

    private void handleOk() {
        Registration registration = new Registration(
                getSelectedOption(),
                itemComboBox.getValue(),
                nameTextField.getText(),
                messageTextArea.getText()
        );

        registrations.add(registration);

        System.out.println("Registo criado:");
        System.out.println(registration);

        updateTotalRegistrations();
        clearForm();
    }

    private void handleCancel() {
        System.out.println("Operation Canceled");
        clearForm();
    }

    private void handleClear() {
        clearForm();
    }

    private void handleNew() {
        clearForm();
        System.out.println("New Register");
    }

    private void handleExit() {
        System.out.println("Exit");
        System.exit(0);
    }

    private void handleComboSelection() {
        System.out.println("Item selected: " + itemComboBox.getValue());
    }

    private void handleOptionSelected() {
        System.out.println("Option selected: " + getSelectedOption());
    }

    private void handleNameEntered() {
        System.out.println("Name entered: " + nameTextField.getText());
    }

    private String getSelectedOption() {
        if (option1.isSelected()) {
            return option1.getText();
        }

        if (option2.isSelected()) {
            return option2.getText();
        }

        if (option3.isSelected()) {
            return option3.getText();
        }

        return "No option selected";
    }

    private void updateTotalRegistrations() {
        totalRegistrationsLabel.setText(
                "Total of registers: " + registrations.size()
        );
    }

    private void clearForm() {
        option2.setSelected(true);
        itemComboBox.setValue("Item A");
        nameTextField.clear();
        messageTextArea.clear();
    }
}