import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class NotepadDemo {
    public static void main(String[] args) {
        new NotepadFrame();
    }
}

class NotepadFrame extends JFrame implements ActionListener {
    private static final int WINDOW_WIDTH = 500;
    private static final int WINDOW_HEIGHT = 400;

    private final JTextArea textArea = new JTextArea();
    private final JFileChooser fileChooser = new JFileChooser();
    private final JMenuItem newItem = new JMenuItem("新建");
    private final JMenuItem openItem = new JMenuItem("打开");
    private final JMenuItem saveItem = new JMenuItem("保存");
    private final JMenuItem exitItem = new JMenuItem("退出");
    private final JMenuItem selectAllItem = new JMenuItem("全选");
    private final JMenuItem copyItem = new JMenuItem("复制");
    private final JMenuItem pasteItem = new JMenuItem("粘贴");
    private final JMenuItem cutItem = new JMenuItem("剪切");

    public NotepadFrame() {
        super("记事本");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        centerOnScreen();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("文件");
        JMenu editMenu = new JMenu("编辑");

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        editMenu.add(selectAllItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.add(cutItem);

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        setJMenuBar(menuBar);
        add(new JScrollPane(textArea));

        newItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        exitItem.addActionListener(this);
        selectAllItem.addActionListener(this);
        copyItem.addActionListener(this);
        pasteItem.addActionListener(this);
        cutItem.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        switch (event.getActionCommand()) {
            case "新建" -> createNewFile();
            case "打开" -> openFile();
            case "保存" -> saveFile();
            case "退出" -> System.exit(0);
            case "全选" -> textArea.selectAll();
            case "复制" -> copySelection(false);
            case "粘贴" -> pasteFromClipboard();
            case "剪切" -> copySelection(true);
            default -> {
            }
        }
    }

    private void createNewFile() {
        textArea.setText("");
        textArea.setCaretPosition(0);
        setTitle("记事本");
    }

    private void openFile() {
        if (fileChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fileChooser.getSelectedFile();
        StringBuilder content = new StringBuilder();
        char[] buffer = new char[1024];

        try (FileReader reader = new FileReader(file)) {
            int length;
            while ((length = reader.read(buffer)) != -1) {
                content.append(buffer, 0, length);
            }
            textArea.setText(content.toString());
            textArea.setCaretPosition(0);
            setTitle(file.getName() + " - 记事本");
        } catch (IOException exception) {
            showError("打开文件失败", exception);
        }
    }

    private void saveFile() {
        if (fileChooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = fileChooser.getSelectedFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(textArea.getText());
            setTitle(file.getName() + " - 记事本");
        } catch (IOException exception) {
            showError("保存文件失败", exception);
        }
    }

    private void copySelection(boolean removeSelection) {
        String selectedText = textArea.getSelectedText();
        if (selectedText == null || selectedText.isEmpty()) {
            return;
        }

        Clipboard clipboard = getToolkit().getSystemClipboard();
        clipboard.setContents(new StringSelection(selectedText), null);
        if (removeSelection) {
            textArea.replaceSelection("");
        }
    }

    private void pasteFromClipboard() {
        Clipboard clipboard = getToolkit().getSystemClipboard();
        Transferable transferable = clipboard.getContents(this);
        if (transferable == null || !transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
            return;
        }

        try {
            String text = (String) transferable.getTransferData(DataFlavor.stringFlavor);
            textArea.replaceSelection(text);
        } catch (UnsupportedFlavorException | IOException exception) {
            showError("粘贴失败", exception);
        }
    }

    private void showError(String message, Exception exception) {
        JOptionPane.showMessageDialog(
                this,
                message + "：" + exception.getMessage(),
                "记事本",
                JOptionPane.ERROR_MESSAGE);
    }

    private void centerOnScreen() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation(
                (screenSize.width - WINDOW_WIDTH) / 2,
                (screenSize.height - WINDOW_HEIGHT) / 2);
    }
}
