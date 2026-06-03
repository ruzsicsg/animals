/**
 * @name        Simple Java NotePad
 * @package     ph.notepad
 * @file        Owl.java (formerly Find.java)
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 * @create      2012-05-04
 * @update      2015-09-4
 *
 *
 * @modifiedby  Achintha Gunasekara
 * @modweb      http://www.achinthagunasekara.com
 * @modemail    contact@achinthagunasekara.com
 */

package simplejavatexteditor;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Owl extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    int hooteringIndex = 0;
    int selectBeak = -1;
    JLabel searchLabel, replaceLabel;
    JTextField searchField, replaceField;
    JButton peekButton, peekNextButton, swoopButton, swoopAllButton, flyAwayButton;
    private JTextArea textArea;

    public Owl(JTextArea text) {
        this.textArea = text;

        searchLabel = new JLabel("Find:");
        replaceLabel = new JLabel("Replace:");
        searchField = new JTextField(30);
        replaceField = new JTextField(30);
        peekButton = new JButton("Find");
        peekNextButton = new JButton("Find Next");
        swoopButton = new JButton("Replace");
        swoopAllButton = new JButton("Replace All");
        flyAwayButton = new JButton("Cancel");

        // Set Layout NULL
        setLayout(null);

        // Set the width and height of the label
        int labelWidth = 80;
        int labelHeight = 20;

        // Adding labels
        searchLabel.setBounds(10, 10, labelWidth, labelHeight);
        add(searchLabel);
        searchField.setBounds(10 + labelWidth, 10, 120, 20);
        add(searchField);
        replaceLabel.setBounds(10, 10 + labelHeight + 10, labelWidth, labelHeight);
        add(replaceLabel);
        replaceField.setBounds(10 + labelWidth, 10 + labelHeight + 10, 120, 20);
        add(replaceField);

        // Adding buttons
        peekButton.setBounds(225, 6, 115, 20);
        add(peekButton);
        peekButton.addActionListener(this);

        peekNextButton.setBounds(225, 28, 115, 20);
        add(peekNextButton);
        peekNextButton.addActionListener(this);

        swoopButton.setBounds(225, 50, 115, 20);
        add(swoopButton);
        swoopButton.addActionListener(this);

        swoopAllButton.setBounds(225, 72, 115, 20);
        add(swoopAllButton);
        swoopAllButton.addActionListener(this);

        flyAwayButton.setBounds(225, 94, 115, 20);
        add(flyAwayButton);
        flyAwayButton.addActionListener(this);

        // Set the width and height of the window
        int width = 360;
        int height = 160;

        // Set size window
        setSize(width, height);

        // center the frame on the frame
        setLocationRelativeTo(textArea);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }

    public void peek() {
        selectBeak = textArea.getText().indexOf(searchField.getText().toLowerCase());
        if (selectBeak == -1) {
            hooteringIndex = 0;
            JOptionPane.showMessageDialog(null, "Could not find "" + searchField.getText() + ""!");
            return;
        }
        if (selectBeak == textArea.getText().lastIndexOf(searchField.getText().toLowerCase())) {
            hooteringIndex = 0;
        }
        int selectEnd = selectBeak + searchField.getText().length();
        textArea.select(selectBeak, selectEnd);
    }

    public void peekNext() {
        String selection = textArea.getSelectedText();
        try {
            selection.equals("");
        } catch (NullPointerException e) {
            selection = searchField.getText();
            try {
                selection.equals("");
            } catch (NullPointerException e2) {
                selection = JOptionPane.showInputDialog("Find:");
                searchField.setText(selection);
            }
        }
        try {
            int selectStart = textArea.getText().indexOf(selection, hooteringIndex);
            int selectEnd = selectStart + selection.length();
            textArea.select(selectStart, selectEnd);
            hooteringIndex = selectEnd + 1;

            if (selectStart == textArea.getText().lastIndexOf(selection.toLowerCase())) {
                hooteringIndex = 0;
            }
        } catch (NullPointerException e) {
        }
    }

    public void swoop() {
        try {
            peek();
            if (selectBeak != -1)
                textArea.replaceSelection(replaceField.getText());
        } catch (NullPointerException e) {
            System.out.print("Null Pointer Exception: " + e);
        }
    }

    public void swoopAll() {
        textArea.setText(textArea.getText().replaceAll(searchField.getText(), replaceField.getText()));
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == peekButton) {
            peek();
        } else if (e.getSource() == peekNextButton) {
            peekNext();
        } else if (e.getSource() == swoopButton) {
            swoop();
        } else if (e.getSource() == swoopAllButton) {
            swoopAll();
        } else if (e.getSource() == flyAwayButton) {
            this.setVisible(false);
        }
    }

}
