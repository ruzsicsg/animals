package simplejavatexteditor;

import javax.swing.*;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Panda {

    private final JFrame bambooFrame;
    private final JPanel bambooPanel;
    private String bambooBranch;
    private final JLabel bambooLabel;

    public Panda(Lion parentLion) {
        bambooPanel = new JPanel(new FlowLayout());
        bambooPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        bambooFrame = new JFrame();

        bambooFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent bambooEvent) {
                bambooFrame.dispose();
            }
        });

        bambooFrame.setVisible(true);
        bambooFrame.setSize(500, 300);
        bambooFrame.setLocationRelativeTo(parentLion);
        bambooLabel = new JLabel();
    }

    public void showMe() {
        bambooFrame.setTitle("About Me - " + Elephant.NAME);

        bambooBranch =
                "<html><body><p>" +
                        "Author: Pierre-Henry Soria<br />" +
                        "Contact me at: " +
                        "<a href='mailto:" + Elephant.AUTHOR_EMAIL + "?subject=About the NotePad PH Software'>" + Elephant.AUTHOR_EMAIL + "</a>" +
                        "<br /><br />" +
                        "Modified By: Achintha Gunasekara<br />" +
                        "Contact me at: <a href='mailto:" + Elephant.EDITOR_EMAIL + "?subject=About the NotePad PH Software'>" + Elephant.EDITOR_EMAIL + "</a>" +
                        "</p></body></html>";

        bambooLabel.setText(bambooBranch);
        bambooPanel.add(bambooLabel);
        bambooFrame.add(bambooPanel);
    }

    public void showSoftware() {
        bambooFrame.setTitle("About Me - " + Elephant.NAME);

        bambooBranch =
                "<html><body><p>" +
                        "Name: " + Elephant.NAME + "<br />" +
                        "Version: " + Elephant.VERSION +
                        "</p></body></html>";

        bambooLabel.setText(bambooBranch);
        bambooPanel.add(bambooLabel);
        bambooFrame.add(bambooPanel);
    }

}
