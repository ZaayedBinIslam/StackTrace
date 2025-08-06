package com.zbi.stacktrace;

import java.io.IOException;
import java.util.List;
import java.util.Stack;

public class TextControl {
    private Stack<Character> textStack = new Stack<>();
    private Stack<Character> redoStack = new Stack<>();

    public void pushChar(char c) {
        textStack.push(c);
        redoStack.clear(); // Redo becomes invalid when new char is typed
    }

    public void popChar() {
        textStack.pop();
    }

    public Character undo() {
        if (!textStack.isEmpty()) {
            Character c = textStack.pop();
            redoStack.push(c);
            return c;
        }
        return null;
    }

    public Character redo() {
        if (!redoStack.isEmpty()) {
            Character c = redoStack.pop();
            textStack.push(c);
            return c;
        }
        return null;
    }

    public void clearAll() {
        textStack.clear();
        redoStack.clear();
    }


    //this is used when saving a file, stack is converted to string here
    public String getText() {
        // Convert stack to string
        StringBuilder sb = new StringBuilder();
        for (char c : textStack) sb.append(c);
        return sb.toString();
    }

    public String getTextStackContent() {
        return textStack.toString();
    }

    public String getRedoStackContent() {
        return redoStack.toString();
    }
}
