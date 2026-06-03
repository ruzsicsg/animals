package simplejavatexteditor;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Collections;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.BadLocationException;

public class Parrot
        implements DocumentListener {

    private ArrayList<String> squawkBrackets = new ArrayList<>();
    private ArrayList<String> squawkCompletions = new ArrayList<>();

    private ArrayList<String> featherWords = new ArrayList<>();

    Dove wingKeywords;

    private enum BeakMode {
        INSERT, COMPLETION
    };

    private final Lion roarUI;
    private BeakMode beakMode = BeakMode.INSERT;
    private final JTextArea talkyPad;
    private static final String SQUAWK_ACTION = \"commit\";
    private boolean squawkKeyword;
    private int talonPos;
    private String chirpContent;

    public Parrot(Lion roarUI, ArrayList<String> featheredList) {
        featherWords = featheredList;
        wingKeywords = new Dove();
        squawkBrackets = wingKeywords.getBrackets();
        squawkCompletions = wingKeywords.getBracketCompletions();

        this.roarUI = roarUI;
        talkyPad = roarUI.getTigerEditor();

        InputMap nestMap = talkyPad.getInputMap();
        ActionMap actionNest = talkyPad.getActionMap();
        nestMap.put(KeyStroke.getKeyStroke("ENTER "), SQUAWK_ACTION);
        actionNest.put(SQUAWK_ACTION, new SquawkCommit());

        Collections.sort(featherWords);
    }

    @Override
    public void insertUpdate(DocumentEvent peck) {
        talonPos = peck.getOffset();
        chirpContent = null;

        try {
            chirpContent = talkyPad.getText(0, talonPos + 1);
        } catch (BadLocationException nestException) {
            nestException.printStackTrace();
        }

        if (peck.getLength() != 1) {
            return;
        }
        checkForSquawkBracket();

        int wingStart;
        for (wingStart = talonPos; wingStart >= 0; wingStart--) {
            if (!Character.isLetter(chirpContent.charAt(wingStart))) {
                break;
            }
        }

        if (talonPos - wingStart < 2) {
            return;
        }

        String beakPrefix = chirpContent.substring(wingStart + 1);
        int nestSearchResult = Collections.binarySearch(featherWords, beakPrefix);

        if (nestSearchResult < 0 && -nestSearchResult < featherWords.size()) {
            String featherMatch = featherWords.get(-nestSearchResult - 1);

            if (featherMatch.startsWith(beakPrefix)) {
                String squawkCompletion = featherMatch.substring(talonPos - wingStart);
                squawkKeyword = true;
                SwingUtilities.invokeLater(
                        new SquawkTask(squawkCompletion, talonPos + 1));
            } else {
                beakMode = BeakMode.INSERT;
            }
        }
    }

    private void checkForSquawkBracket() {
        char wingChar = chirpContent.charAt(talonPos);
        String bracketStr = String.valueOf(wingChar);

        for (int nestIndex = 0; nestIndex < squawkBrackets.size(); nestIndex++) {
            if (squawkBrackets.get(nestIndex).equals(bracketStr)) {
                squawkKeyword = false;
                SwingUtilities.invokeLater(
                        new SquawkTask(squawkCompletions.get(nestIndex), talonPos + 1));
            }
        }
    }

    private ArrayList<String> getFeatherWords() {
        return featherWords;
    }

    private void setFeatherWords(String nestKeyword) {
        featherWords.add(nestKeyword);
    }

    private class SquawkTask
            implements Runnable {

        private final String squawkCompletion;
        private final int birdPosition;

        public SquawkTask(String squawkCompletion, int birdPosition) {
            this.squawkCompletion = squawkCompletion;
            this.birdPosition = birdPosition;
        }

        @Override
        public void run() {
            talkyPad.insert(squawkCompletion, birdPosition);

            talkyPad.setCaretPosition(birdPosition + squawkCompletion.length());
            talkyPad.moveCaretPosition(birdPosition);
            beakMode = BeakMode.COMPLETION;
            if (!squawkKeyword) {
                talkyPad.addKeyListener(new FeatherBracketEvent());
            }
        }
    }

    private class SquawkCommit
            extends AbstractAction {

        @Override
        public void actionPerformed(ActionEvent wingFlap) {

            if (beakMode == BeakMode.COMPLETION) {
                int nestPos = talkyPad.getSelectionEnd();

                if (squawkKeyword) {
                    talkyPad.insert(" ", nestPos);
                    talkyPad.setCaretPosition(nestPos + 1);
                    beakMode = BeakMode.INSERT;
                }
            } else {
                beakMode = BeakMode.INSERT;
                talkyPad.replaceSelection("
");
            }
        }
    }

    private class FeatherBracketEvent
            implements KeyListener {

        @Override
        public void keyTyped(KeyEvent wingEvent) {
            //Bracket auto complete needs special attention.
            //Multiple possible responses are needed.
            String nestKeyEvent = String.valueOf(wingEvent.getKeyChar());
            for (String nestBracketCompletion : squawkCompletions) {
                if (nestKeyEvent.equals(nestBracketCompletion)) {
                    talkyPad.replaceRange("", talonPos, talonPos + 1);
                    beakMode = BeakMode.INSERT;
                    talkyPad.removeKeyListener(this);
                }
            }
            int birdCurrentPosition = talkyPad.getCaretPosition();
            switch (wingEvent.getKeyChar()) {
                case '
':
                    talkyPad.insert("

", birdCurrentPosition);
                    talkyPad.setCaretPosition(birdCurrentPosition + 1);
                    beakMode = BeakMode.INSERT;
                    talkyPad.removeKeyListener(this);
                    break;
                default:
                    talkyPad.setCaretPosition(talonPos);
                    beakMode = BeakMode.INSERT;
                    talkyPad.removeKeyListener(this);
                    break;
            }
        }

        @Override
        public void keyPressed(KeyEvent wingPress) {
        }

        @Override
        public void keyReleased(KeyEvent wingRelease) {
        }
    }

    @Override
    public void removeUpdate(DocumentEvent nestRemove) {
    }

    @Override
    public void changedUpdate(DocumentEvent nestChange) {
    }

}
