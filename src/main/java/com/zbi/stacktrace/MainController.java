package com.zbi.stacktrace;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

public class MainController {

    @FXML
    private TextField searchField;

    @FXML
    private Button searchButton;

    @FXML
    private TextArea textArea;

    @FXML
    private Button undoButton;

    @FXML
    private Button redoButton;

    @FXML
    private MenuItem menuItemUndo;

    @FXML
    private MenuItem menuItemDecFont;

    @FXML
    private MenuItem menuItemIncFont;

    @FXML
    private MenuItem menuItemOpen;

    @FXML
    private MenuItem menuItemNew;

    @FXML
    private MenuItem about;

    @FXML
    private MenuItem menuItemSaveCompress;

    @FXML
    private MenuItem menuItemRedo;

    @FXML
    private MenuItem menuItemSave;

    @FXML
    private MenuItem menuItemQuit;


    //Menu Items

    //TODO
    // Status :
    // file operations
    @FXML
    public void onClickNew(ActionEvent actionEvent) {
        System.out.println("New Button clicked");
    }

    @FXML
    public void onClickOpen(ActionEvent actionEvent) {
        System.out.println("Open Button clicked");
    }

    //TODO
    // Status : Done
    // quit
    @FXML
    public void onClickQuit(ActionEvent actionEvent) {
        System.out.println("You clicked quit");
        Platform.exit();
    }

    //TODO
    // Status : Done
    // font + -
    @FXML
    public void onClickIncFont(ActionEvent actionEvent) {
        System.out.println("Inc Font Button clicked");
        String style = textArea.getStyle();
//        System.out.println(style);
        String[] tokens = style.split(":"); //splits into 2 parts
        String fontSizeToken = tokens[1].replaceAll("[^0-9]", "").trim(); // trims leading space
        int fontSize = Integer.parseInt(fontSizeToken);
        fontSize += 2;
        String newStyle = tokens[0].concat(": ".concat(String.valueOf(fontSize)));
//        System.out.println(newStyle);
        textArea.setStyle(newStyle);

    }

    @FXML
    public void onClickDecFont(ActionEvent actionEvent) {
        System.out.println("Dec Font Button clicked");
        String style = textArea.getStyle();
//        System.out.println(style);
        String[] tokens = style.split(":"); //splits into 2 parts
        String fontSizeToken = tokens[1].replaceAll("[^0-9]", "").trim(); // trims leading space
        int fontSize = Integer.parseInt(fontSizeToken);
        fontSize -= 2;
        String newStyle = tokens[0].concat(": ".concat(String.valueOf(fontSize)));
//        System.out.println(newStyle);
        textArea.setStyle(newStyle);
    }


    //TODO
    // Status :
    // menu undo,redo
    @FXML
    public void onClickMenuUndo(ActionEvent actionEvent) {
        System.out.println("menu Undo Button clicked");
    }

    @FXML
    public void onClickMenuRedo(ActionEvent actionEvent) {
        System.out.println("menu Redo Button clicked");
    }

    //TODO
    // Status :
    // about
    @FXML
    public void onClickAbout(ActionEvent actionEvent) {
        System.out.println("About Button clicked");
    }

    //TODO
    // Status :
    // Save options
    @FXML
    public void onClickSave(ActionEvent actionEvent) {
        System.out.println("Save Button clicked");
    }

    @FXML
    public void onClickSaveCompress(ActionEvent actionEvent) {
        System.out.println("Save Compress Button clicked");
    }
    //TODO
    // Status :
    // search
    @FXML
    public void onClickSearch(ActionEvent actionEvent) {
        System.out.println("Search Button clicked");
    }


    //TODO
    // Status :
    // Bottom Undo Redo btns
    @FXML
    public void onClickBtnUndo(ActionEvent actionEvent) {
        System.out.println("Undo Button clicked");
    }

    @FXML
    public void onClickBtnRedo(ActionEvent actionEvent) {
        System.out.println("Redo Button clicked");
    }

    public void onKeyType(KeyEvent event) {
        System.out.println(event.getCharacter());

    }

}
