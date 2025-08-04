package com.zbi.stacktrace;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.util.Objects;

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


    private TextControl textControl = new TextControl();
    private boolean isProgrammaticChange = false;  // Prevent infinite loops. and it detects changes made by buttons etc

    // this function handles key press event, pushes typed chars into our main stack
    @FXML
    public void initialize() {
        textArea.addEventFilter(KeyEvent.KEY_TYPED, event -> {
            if (!isProgrammaticChange) {
                String character = event.getCharacter();
                if (character.length() > 0 && character.charAt(0) != 8) { // Not backspace,cause 8th ascii char is backspace,so we dont push this in stack
                    textControl.pushChar(character.charAt(0));
                }
            }
        });
    }

    //TODO
    // Status :
    // menu undo,redo
    @FXML
    public void onClickMenuUndo(ActionEvent actionEvent) {
        System.out.println("menu Undo Button clicked");
        Character undoneChar = textControl.undo();
        if (undoneChar != null) {
            isProgrammaticChange = true;
            String currentText = textArea.getText();
            if (currentText.length() > 0) {
                textArea.setText(currentText.substring(0, currentText.length() - 1));
                textArea.positionCaret(currentText.length() - 1);
            }
            isProgrammaticChange = false;
        }
    }

    @FXML
    public void onClickMenuRedo(ActionEvent actionEvent) {
        System.out.println("menu Redo Button clicked");
        Character redoneChar = textControl.redo();
        if (redoneChar != null) {
            isProgrammaticChange = true;
            textArea.appendText(String.valueOf(redoneChar));
            isProgrammaticChange = false;
        }
    }

    @FXML
    public void onClickBtnUndo(ActionEvent actionEvent) {
        System.out.println("Undo Button clicked");
        Character undoneChar = textControl.undo();
        if (undoneChar != null) {
            isProgrammaticChange = true;
            String currentText = textArea.getText();
            if (currentText.length() > 0) {
                textArea.setText(currentText.substring(0, currentText.length() - 1));
                textArea.positionCaret(currentText.length() - 1);
            }
            isProgrammaticChange = false;
        }
    }

    @FXML
    public void onClickBtnRedo(ActionEvent actionEvent) {
        System.out.println("Redo Button clicked");
        Character redoneChar = textControl.redo();
        if (redoneChar != null) {
            isProgrammaticChange = true;
            textArea.appendText(String.valueOf(redoneChar));
            isProgrammaticChange = false;
        }
    }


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


    //test code for javafx capability
    @FXML
    public void onKeyType(KeyEvent event) {
        String c = event.getCharacter();
        System.out.println(c);
        if (Objects.equals(c, " ")) System.out.println("punc detected");
//        System.out.println(textArea.caretPositionProperty().toString());
        System.out.println(textArea.getCaretPosition());
//        textArea.positionCaret(1); // set caret position to stack.size so that cant be edited mid senctence


    }

    public void tesst() {
        System.out.println(textArea.getCursor().toString());
    }

}
