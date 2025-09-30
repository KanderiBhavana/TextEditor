import java.util.Scanner;
import java.util.Stack;

class EditorCore {
    private Stack<String> undoStack;
    private Stack<String> redoStack;
    private String text;

    public EditorCore() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
        text = "";
    }

    public void type(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Nothing to redo.");
        }
    }

    public String getText() {
        return text;
    }
}

public class TextEditor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EditorCore editor = new EditorCore();

        while (true) {
            System.out.println("\n--- Text Editor ---");
            System.out.println("1. Type Text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. Show Text");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice!");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter text to add: ");
                    String newText = sc.nextLine();
                    editor.type(newText);
                    break;
                case 2:
                    editor.undo();
                    break;
                case 3:
                    editor.redo();
                    break;
                case 4:
                    System.out.println("Current Text: " + editor.getText());
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}