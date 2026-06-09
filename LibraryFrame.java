import java.util.*;
import java.awt.*;
import java.awt.event.*;

class Book {
    int bookid;
    String title;
    String author;
    boolean isIssued;

    Book(int bookid, String title, String author, boolean isIssued) {
        this.bookid = bookid;
        this.title = title;
        this.author = author;
        this.isIssued = isIssued;
    }
}

class TotalBooks {
    ArrayList<Book> b = new ArrayList<>();

    TotalBooks() {
        b.add(new Book(101, "Ash", "Ashwini", false));
        b.add(new Book(102, "Abhi", "Abhishek", false));
        b.add(new Book(103, "Gyan", "Gyaneshwar", false));
        b.add(new Book(104, "Kavya", "Kavitha", false));
    }
}

public class LibraryFrame {

    Frame f;
    TotalBooks t = new TotalBooks();

    LibraryFrame() {

        f = new Frame("Library Management System");
        f.setLayout(null);

        Label l = new Label("Library Management System");
        l.setBounds(150, 50, 250, 30);
        f.add(l);

        Button b1 = new Button("Issue Book");
        b1.setBounds(150, 100, 200, 30);
        f.add(b1);

        Button b2 = new Button("Return Book");
        b2.setBounds(150, 150, 200, 30);
        f.add(b2);

        Button b3 = new Button("Available Books");
        b3.setBounds(150, 200, 200, 30);
        f.add(b3);

        Button b4 = new Button("Add Book");
        b4.setBounds(150, 250, 200, 30);
        f.add(b4);

        Button b5 = new Button("Delete Book");
        b5.setBounds(150, 300, 200, 30);
        f.add(b5);

        b1.addActionListener(e -> issueBook());
        b2.addActionListener(e -> returnBook());
        b3.addActionListener(e -> displayBooks());
        b4.addActionListener(e -> addBook());
        b5.addActionListener(e -> deleteBook());

        f.setSize(500, 500);
        f.setBackground(Color.PINK);
        f.setVisible(true);

        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    void issueBook() {

        String s = getInput("Enter Book ID to Issue");

        if (s == null || s.trim().isEmpty())
            return;

        int id = Integer.parseInt(s);

        for (Book x : t.b) {
            if (x.bookid == id) {

                if (!x.isIssued) {
                    x.isIssued = true;
                    showMessage("Book Issued Successfully");
                } else {
                    showMessage("Book Not Available");
                }
                return;
            }
        }

        showMessage("Book Not Found");
    }

    void returnBook() {

        String s = getInput("Enter Book ID to Return");

        if (s == null || s.trim().isEmpty())
            return;

        int id = Integer.parseInt(s);

        for (Book x : t.b) {

            if (x.bookid == id) {

                if (x.isIssued) {
                    x.isIssued = false;
                    showMessage("Book Returned Successfully");
                } else {
                    showMessage("Book Was Not Issued");
                }

                return;
            }
        }

        showMessage("Book Not Found");
    }

    void displayBooks() {

        Frame bookFrame = new Frame("Available Books");

        TextArea ta = new TextArea();

        for (Book x : t.b) {
            if (!x.isIssued) {
                ta.append(
                        x.bookid + "  "
                                + x.title + "  "
                                + x.author + "\n");
            }
        }

        bookFrame.add(ta);
        bookFrame.setSize(400, 300);
        bookFrame.setVisible(true);
    }

    void addBook() {

        String idStr = getInput("Enter Book ID");

        if (idStr == null || idStr.trim().isEmpty())
            return;

        String title = getInput("Enter Title");

        if (title == null)
            return;

        String author = getInput("Enter Author");

        if (author == null)
            return;

        int id = Integer.parseInt(idStr);

        t.b.add(new Book(id, title, author, false));

        showMessage("Book Added Successfully");
    }

    void deleteBook() {

        String s = getInput("Enter Book ID to Delete");

        if (s == null || s.trim().isEmpty())
            return;

        int id = Integer.parseInt(s);

        for (int i = 0; i < t.b.size(); i++) {

            if (t.b.get(i).bookid == id) {

                t.b.remove(i);
                showMessage("Book Deleted Successfully");
                return;
            }
        }

        showMessage("Book Not Found");
    }

    void showMessage(String msg) {

        Dialog d = new Dialog(f, "Message", true);

        d.setLayout(new FlowLayout());

        Label l = new Label(msg);
        Button ok = new Button("OK");

        ok.addActionListener(e -> d.dispose());

        d.add(l);
        d.add(ok);

        d.setSize(250, 120);
        d.setVisible(true);
    }

    String getInput(String title) {

        final String[] result = { null };

        Dialog d = new Dialog(f, title, true);
        d.setLayout(new FlowLayout());

        TextField tf = new TextField(20);

        Button submit = new Button("Submit");

        submit.addActionListener(e -> {
            result[0] = tf.getText();
            d.dispose();
        });

        d.add(tf);
        d.add(submit);

        d.setSize(300, 120);
        d.setVisible(true);

        return result[0];
    }

    public static void main(String[] args) {
        new LibraryFrame();
    }
}