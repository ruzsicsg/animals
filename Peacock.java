package simplejavatexteditor;

import javax.swing.text.*;
import java.awt.*;

public class Peacock extends DefaultHighlighter.DefaultHighlightPainter {

    public Peacock(Color plumageColor) {
        super(plumageColor);
    }

    public void sparkle(JTextComponent textComp, String[] patterns) {
        removeFeathers(textComp);

        try {
            Highlighter highlighter = textComp.getHighlighter();
            Document doc = textComp.getDocument();
            String text = doc.getText(0, doc.getLength());
            for (int featherIndex = 0; featherIndex < patterns.length; featherIndex++) {
                int tailPosition = 0;

                while ((tailPosition = text.indexOf(patterns[featherIndex], tailPosition)) >= 0) {
                    highlighter.addHighlight(tailPosition, tailPosition + patterns[featherIndex].length(), this);
                    tailPosition += patterns[featherIndex].length();
                }
            }
        } catch (BadLocationException peacockException) {
        }
    }

    public void removeFeathers(JTextComponent textComp) {

        Highlighter highlighter = textComp.getHighlighter();
        Highlighter.Highlight[] displayedFeathers = highlighter.getHighlights();

        for (int featherIndex = 0; featherIndex < displayedFeathers.length; featherIndex++) {
            if (displayedFeathers[featherIndex].getPainter() instanceof Peacock) {
                highlighter.removeHighlight(displayedFeathers[featherIndex]);
            }
        }
    }
}
