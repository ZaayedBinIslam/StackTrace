package com.zbi.stacktrace;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.File;
import java.util.Objects;

public class MainController {

    private Stage primaryStage;
    private File currentFile = null;

    public void setStage(Stage stage) {
        this.primaryStage = stage;
    }

    private int lastSearchIndex = -1;
    private String lastSearchWord = "";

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
        //key type event
        textArea.addEventFilter(KeyEvent.KEY_TYPED, event -> {
            if (!isProgrammaticChange) {
                String character = event.getCharacter();
                if (character.length() > 0 && character.charAt(0) != 8) { // Not backspace,cause 8th ascii char is backspace,so we dont push this in stack
                    textControl.pushChar(character.charAt(0));
                }
                else if(character.charAt(0) == 8){
                    textControl.popChar();
                }
            }
        });

        //forces caret in end position cause its stack based text editor
        textArea.caretPositionProperty().addListener((obs, oldPos, newPos) -> {
            if (!isProgrammaticChange) {
                // Force caret to end
                textArea.positionCaret(textArea.getLength());
            }
        });

        //also disable mouse based cursor moving
        textArea.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            if (!isProgrammaticChange) {
                textArea.positionCaret(textArea.getLength());
                event.consume();  // block the click from changing caret
            }
        });

    }

    //TODO
    // Status : done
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
    // Status : done
    // file operations
    @FXML
    public void onClickNew(ActionEvent actionEvent) {
        if (!textControl.getText().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Save File?");
            alert.setHeaderText("Do you want to save the current file?");
            alert.setContentText("Unsaved changes will be lost.");

            ButtonType saveButton = new ButtonType("Yes");
            ButtonType discardButton = new ButtonType("No");
            ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

            alert.getButtonTypes().setAll(saveButton, discardButton, cancelButton);

            alert.showAndWait().ifPresent(type -> {
                if (type == saveButton) {
                    onClickSave(actionEvent);
                    clearEditor();
                    // this Resets search state
                    lastSearchIndex = -1;
                    lastSearchWord = "";
                } else if (type == discardButton) {
                    clearEditor();
                    // this Resets search state
                    lastSearchIndex = -1;
                    lastSearchWord = "";
                }
                // else Cancel → do nothing
            });
        } else {
            clearEditor();
            // this Resets search state
            lastSearchIndex = -1;
            lastSearchWord = "";
        }
    }

    private void clearEditor() {
        textArea.clear();
        textControl.clearAll();
        currentFile = null;
        primaryStage.setTitle("Untitled");
    }

    @FXML
    public void onClickOpen(ActionEvent actionEvent) {
        System.out.println("Open Button clicked");
        File file = FileManager.showOpenDialog(primaryStage);
        if (file != null) {
            String content = FileManager.loadFromFile(file);
            textArea.setText(content);
            textControl.clearAll();
            for (char c : content.toCharArray()) {
                textControl.pushChar(c);
            }
            currentFile = file;
            primaryStage.setTitle(file.getName());

            // this Resets search state
            lastSearchIndex = -1;
            lastSearchWord = "";
        }
    }


    @FXML
    public void onClickSave(ActionEvent actionEvent) {
        System.out.println("Save Button clicked");
        if (currentFile == null) {
            File file = FileManager.showSaveDialog(primaryStage);
            if (file != null) {
                FileManager.saveToFile(file, textControl.getText());  // use stack
                currentFile = file;
                primaryStage.setTitle(file.getName());
            }
        } else {
            FileManager.saveToFile(currentFile, textControl.getText());  // use stack
        }
    }

    @FXML
    public void onClickSaveCompress(ActionEvent actionEvent) {
        System.out.println("Save Compress Button clicked");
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
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About StackTrace");
        alert.setHeaderText("StackTrace - Smart Text Editor");
        String aboutText = """
                StackTrace - A simple, featureful text editor
                Version: 1.0.0
                Created by:
                 Md Zaayed Bin Islam C241289
                 Mohammad Shihab Uddin C233247
                 Shahjidul Alam Wasi C241032
                 Mashud Bin Alam Ruhan C241037
                 Ismail hossain Jilani C241006
               
                Specical Thanks to:
                 Prof. Mohammed Shamsul Alam
                 Honorable Dean
                 Faculty of Science & Engineering
                 IIUC
                """;
        alert.setContentText(aboutText);
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.showAndWait();
    }


    //TODO
    // Status :done
    // search
    @FXML
    public void onClickSearch(ActionEvent actionEvent) {
        System.out.println("Search Button clicked");
        String query = searchField.getText().trim();
        if (query.isEmpty()) return;

        String areaText = textArea.getText();  // Use content directly from textArea

        // If new word is searched, reset index
        if (!query.equalsIgnoreCase(lastSearchWord)) {
            lastSearchIndex = areaText.indexOf(query);
            lastSearchWord = query;
        } else {
            lastSearchIndex = areaText.indexOf(query, lastSearchIndex + query.length());
        }

        if (lastSearchIndex >= 0) {
            isProgrammaticChange = true;
            textArea.selectRange(lastSearchIndex, lastSearchIndex + query.length());
//            textArea.positionCaret(lastSearchIndex + query.length());
            textArea.requestFocus(); //highlights word
            isProgrammaticChange = false;
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Search");
            alert.setHeaderText(null);
            alert.setContentText("No more matches found.");
            alert.showAndWait();
            lastSearchIndex = -1;
        }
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
