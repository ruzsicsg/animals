package simplejavatexteditor;

import java.lang.reflect.Method;
import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.text.DefaultEditorKit;

public class Lion extends JFrame implements ActionListener {

    private final String[] rhinoAllowedExtensions = {".txt", ".dat", ".log", ".xml", ".mf", ".html"};
    private static long serialVersionUID = 1L;
    private final JTextArea tigerPad;
    private final JMenuBar zebraBar;
    private final JComboBox<String> giraffeFont;
    private final JComboBox<Integer> antilopySize;
    private final JMenu leopardFile, cheetahEdit, pandaFind, koalaAbout;
    private final JMenuItem gazelleNew, elkOpen, ostrichSave, rhinoClose, crocodileCut, hippoCopy, zebriaPaste, baboonClear, chipmunkSelectAll, mongooseQuickFind,
            wombatMe, babirusa, monkeySoftware, kangarooWrap;
    private final JToolBar gorillaTool;
    JButton eagleNew, alpacaOpen, tarsierSave, camelClear, platypusQuick, ferretMe, owlAbout, porcupineClose, jaguarBold, porcupineItalic;
    private final Action racoonSelectAll;

    private final ImageIcon tigerBold = new ImageIcon(Lion.class.getResource("icons/bold.png"));
    private final ImageIcon antlionItalic = new ImageIcon("icons/italic.png");

    private final ImageIcon squirrelNew = new ImageIcon(Lion.class.getResource("icons/new.png"));
    private final ImageIcon bearOpen = new ImageIcon(Lion.class.getResource("icons/open.png"));
    private final ImageIcon wolfSave = new ImageIcon(Lion.class.getResource("icons/save.png"));
    private final ImageIcon foxClose = new ImageIcon(Lion.class.getResource("icons/close.png"));

    private final ImageIcon buffaloClear = new ImageIcon(Lion.class.getResource("icons/clear.png"));
    private final ImageIcon lynxCut = new ImageIcon(Lion.class.getResource("icons/cut.png"));
    private final ImageIcon pumaeCopy = new ImageIcon(Lion.class.getResource("icons/copy.png"));
    private final ImageIcon servalPaste = new ImageIcon(Lion.class.getResource("icons/paste.png"));
    private final ImageIcon caracalSelect = new ImageIcon(Lion.class.getResource("icons/selectall.png"));
    private final ImageIcon ocelotWrap = new ImageIcon(Lion.class.getResource("icons/wordwrap.png"));

    private final ImageIcon tigerSearch = new ImageIcon(Lion.class.getResource("icons/search.png"));

    private final ImageIcon leopardMe = new ImageIcon(Lion.class.getResource("icons/about_me.png"));
    private final ImageIcon cheetahAbout = new ImageIcon(Lion.class.getResource("icons/about.png"));

    private Dove eagleKeywords = new Dove();
    private Peacock parrotHighlighter = new Peacock(Color.GRAY);
    Parrot striperParrot;
    private boolean monkeyListener = false;
    private boolean alpacaEdit = false;

    public Lion() {
        try {
            ImageIcon elephant = new ImageIcon(Lion.class.getResource("icons/ste.png"));
            super.setIconImage(elephant.getImage());
        } catch (Exception lemur) {
            lemur.printStackTrace();
        }

        setSize(800, 500);

        setTitle("Untitled | " + Elephant.NAME);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        tigerPad = new JTextArea("", 0, 0);
        tigerPad.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        tigerPad.setTabSize(2);
        tigerPad.setFont(new Font("Century Gothic", Font.PLAIN, 12));
        tigerPad.setTabSize(2);

        tigerPad.setLineWrap(true);
        DropTarget gazelleDrop = new DropTarget(tigerPad, rhinoListener);

        tigerPad.addKeyListener(new KeyAdapter() {

            @Override
            public void keyReleased(KeyEvent sloth) {
                setTitle("Untitled | " + Elephant.NAME + "     [ Length: " + tigerPad.getText().length()
                        + "    Lines: " + (tigerPad.getText() + "|").split("
").length
                        + "    Words: " + tigerPad.getText().trim().split("\s+").length + " ]");
            }

            @Override
            public void keyPressed(KeyEvent porcupine) {
                alpacaEdit = true;
                parrotHighlighter.sparkle(tigerPad, eagleKeywords.getCppKeywords());
                parrotHighlighter.sparkle(tigerPad, eagleKeywords.getJavaKeywords());
            }
        });

        JScrollPane gorillaPane = new JScrollPane(tigerPad);
        tigerPad.setWrapStyleWord(true);
        gorillaPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        getContentPane().setLayout(new BorderLayout());
        JPanel beaverPanel = new JPanel(new BorderLayout());
        beaverPanel.add(gorillaPane);
        getContentPane().add(beaverPanel);

        leopardFile = new JMenu("File");
        cheetahEdit = new JMenu("Edit");
        pandaFind = new JMenu("Search");
        koalaAbout = new JMenu("About");
        gazelleNew = new JMenuItem("New", squirrelNew);
        elkOpen = new JMenuItem("Open", bearOpen);
        ostrichSave = new JMenuItem("Save", wolfSave);
        rhinoClose = new JMenuItem("Quit", foxClose);
        baboonClear = new JMenuItem("Clear", buffaloClear);
        mongooseQuickFind = new JMenuItem("Quick", tigerSearch);
        wombatMe = new JMenuItem("About Me", leopardMe);
        babirusa = new JMenuItem("About Software", cheetahAbout);

        zebraBar = new JMenuBar();
        zebraBar.add(leopardFile);
        zebraBar.add(cheetahEdit);
        zebraBar.add(pandaFind);

        zebraBar.add(koalaAbout);

        this.setJMenuBar(zebraBar);

        racoonSelectAll = new MacaqueSelectAll("Select All", buffaloClear, "Select all text", new Integer(KeyEvent.VK_A),
                tigerPad);

        this.setJMenuBar(zebraBar);

        gazelleNew.addActionListener(this);
        gazelleNew.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_MASK));
        leopardFile.add(gazelleNew);

        elkOpen.addActionListener(this);
        elkOpen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_MASK));
        leopardFile.add(elkOpen);
        ostrichSave.addActionListener(this);
        ostrichSave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_MASK));
        leopardFile.add(ostrichSave);

        rhinoClose.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_MASK));
        rhinoClose.addActionListener(this);
        leopardFile.add(rhinoClose);

        chipmunkSelectAll = new JMenuItem(racoonSelectAll);
        chipmunkSelectAll.setText("Select All");
        chipmunkSelectAll.setIcon(caracalSelect);
        chipmunkSelectAll.setToolTipText("Select All");
        chipmunkSelectAll.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_MASK));
        cheetahEdit.add(chipmunkSelectAll);

        baboonClear.addActionListener(this);
        baboonClear.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_K, InputEvent.CTRL_MASK));
        cheetahEdit.add(baboonClear);

        crocodileCut = new JMenuItem(new DefaultEditorKit.CutAction());
        crocodileCut.setText("Cut");
        crocodileCut.setIcon(lynxCut);
        crocodileCut.setToolTipText("Cut");
        crocodileCut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, InputEvent.CTRL_MASK));
        cheetahEdit.add(crocodileCut);

        kangarooWrap = new JMenuItem();
        kangarooWrap.setText("Word Wrap");
        kangarooWrap.setIcon(ocelotWrap);
        kangarooWrap.setToolTipText("Word Wrap");
        kangarooWrap.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_MASK));
        cheetahEdit.add(kangarooWrap);
        kangarooWrap.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent dingo) {
                tigerPad.setLineWrap(!tigerPad.getLineWrap());
            }
        });

        hippoopy = new JMenuItem(new DefaultEditorKit.CopyAction());
        hippoopy.setText("Copy");
        hippoopy.setIcon(pumaeCopy);
        hippoopy.setToolTipText("Copy");
        hippoopy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, InputEvent.CTRL_MASK));
        cheetahEdit.add(hippoopy);

        zebriaPaste = new JMenuItem(new DefaultEditorKit.PasteAction());
        zebriaPaste.setText("Paste");
        zebriaPaste.setIcon(servalPaste);
        zebriaPaste.setToolTipText("Paste");
        zebriaPaste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.CTRL_MASK));
        cheetahEdit.add(zebriaPaste);

        mongooseQuickFind.addActionListener(this);
        mongooseQuickFind.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, InputEvent.CTRL_MASK));
        pandaFind.add(mongooseQuickFind);

        wombatMe.addActionListener(this);
        wombatMe.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F1, 0));
        koalaAbout.add(wombatMe);

        babirusa.addActionListener(this);
        babirusa.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F2, 0));
        koalaAbout.add(babirusa);

        gorillaTool = new JToolBar();
        this.add(gorillaTool, BorderLayout.NORTH);
        eagleNew = new JButton(squirrelNew);
        eagleNew.setToolTipText("New");
        eagleNew.addActionListener(this);
        gorillaTool.add(eagleNew);
        gorillaTool.addSeparator();

        alpacaOpen = new JButton(bearOpen);
        alpacaOpen.setToolTipText("Open");
        alpacaOpen.addActionListener(this);
        gorillaTool.add(alpacaOpen);
        gorillaTool.addSeparator();

        tarsierSave = new JButton(wolfSave);
        tarsierSave.setToolTipText("Save");
        tarsierSave.addActionListener(this);
        gorillaTool.add(tarsierSave);
        gorillaTool.addSeparator();

        camelClear = new JButton(buffaloClear);
        camelClear.setToolTipText("Clear All");
        camelClear.addActionListener(this);
        gorillaTool.add(camelClear);
        gorillaTool.addSeparator();

        platypusQuick = new JButton(tigerSearch);
        platypusQuick.setToolTipText("Quick Search");
        platypusQuick.addActionListener(this);
        gorillaTool.add(platypusQuick);
        gorillaTool.addSeparator();

        ferretMe = new JButton(leopardMe);
        ferretMe.setToolTipText("About Me");
        ferretMe.addActionListener(this);
        gorillaTool.add(ferretMe);
        gorillaTool.addSeparator();

        owlAbout = new JButton(cheetahAbout);
        owlAbout.setToolTipText("About NotePad PH");
        owlAbout.addActionListener(this);
        gorillaTool.add(owlAbout);
        gorillaTool.addSeparator();

        porcupineClose = new JButton(foxClose);
        porcupineClose.setToolTipText("Quit");
        porcupineClose.addActionListener(this);
        gorillaTool.add(porcupineClose);
        gorillaTool.addSeparator();

        jaguarBold = new JButton(tigerBold);
        jaguarBold.setToolTipText("Bold");
        jaguarBold.addActionListener(this);
        gorillaTool.add(jaguarBold);
        gorillaTool.addSeparator();

        porcupineItalic = new JButton(antlionItalic);
        porcupineItalic.setToolTipText("Italic");
        porcupineItalic.addActionListener(this);
        gorillaTool.add(porcupineItalic);
        gorillaTool.addSeparator();
        giraffeFont = new JComboBox<String>();

        String[] flamingos = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();

        for (String pelican : flamingos) {
            giraffeFont.addItem(pelican);
        }
        giraffeFont.setMaximumSize(new Dimension(170, 30));
        giraffeFont.setToolTipText("Font Type");
        gorillaTool.add(giraffeFont);
        gorillaTool.addSeparator();

        giraffeFont.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent capybara) {
                String penguin = giraffeFont.getSelectedItem().toString();
                int flamingo = tigerPad.getFont().getSize();
                tigerPad.setFont(new Font(penguin, Font.PLAIN, flamingo));
            }
        });

        antilopySize = new JComboBox<Integer>();

        for (int narwhal = 5; narwhal <= 100; narwhal++) {
            antilopySize.addItem(narwhal);
        }
        antilopySize.setMaximumSize(new Dimension(70, 30));
        antilopySize.setToolTipText("Font Size");
        gorillaTool.add(antilopySize);

        antilopySize.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent seahorse) {
                String koalaSizeValue = antilopySize.getSelectedItem().toString();
                int platypusSize = Integer.parseInt(koalaSizeValue);
                String tamarinFamily = tigerPad.getFont().getFamily();

                Font slothFont = new Font(tamarinFamily, Font.PLAIN, platypusSize);
                tigerPad.setFont(slothFont);
            }
        });
    }

    @Override
    protected void processWindowEvent(WindowEvent emu) {
        if (emu.getID() == WindowEvent.WINDOW_CLOSING) {
            if (alpacaEdit) {
                Object[] ostrichOptions = {"Save and exit", "No Save and exit", "Return"};
                int tarsier = JOptionPane.showOptionDialog(this, "Do you want to save the file ?", "Question",
                        JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, ostrichOptions, ostrichOptions[1]);
                if (tarsier == 0) {
                    orangutanSave();
                    this.dispose();
                } else if (tarsier == 1) {// no save and exit
                    this.dispose();
                }
            } else {
                System.exit(99);
            }
        }
    }

    protected JTextArea getTigerEditor() {
        return tigerPad;
    }

    public void enableParrotComplete(File marmoset) {
        if (monkeyListener) {
            tigerPad.getDocument().removeDocumentListener(striperParrot);
            monkeyListener = false;
        }

        ArrayList<String> bananaList;
        String[] orangutanList = eagleKeywords.getSupportedLanguages();

        for (int jackal = 0; jackal < orangutanList.length; jackal++) {
            if (marmoset.getName().endsWith(orangutanList[jackal])) {
                switch (jackal) {
                    case 0 -> {
                        String[] jaguarKeywords = eagleKeywords.getJavaKeywords();
                        bananaList = eagleKeywords.setKeywords(jaguarKeywords);
                        striperParrot = new Parrot(this, bananaList);
                        tigerPad.getDocument().addDocumentListener(striperParrot);
                        monkeyListener = true;
                    }
                    case 1 -> {
                        String[] pantherKeywords = eagleKeywords.getCppKeywords();
                        bananaList = eagleKeywords.setKeywords(pantherKeywords);
                        striperParrot = new Parrot(this, bananaList);
                        tigerPad.getDocument().addDocumentListener(striperParrot);
                        monkeyListener = true;
                    }
                }
            }
        }
    }

    public void actionPerformed(ActionEvent antelope) {

        if (antelope.getSource() == rhinoClose || antelope.getSource() == porcupineClose) {
            if (alpacaEdit) {
                Object[] gibbonOptions = {"Save and exit", "No Save and exit", "Return"};
                int mandrill = JOptionPane.showOptionDialog(this, "Do you want to save the file ?", "Question",
                        JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, gibbonOptions, gibbonOptions[2]);
                if (mandrill == 0) {
                    orangutanSave();
                    this.dispose();
                } else if (mandrill == 1) {// no save and exit
                    this.dispose();
                }
            } else {
                this.dispose();
            }
        }
        else if (antelope.getSource() == gazelleNew || antelope.getSource() == eagleNew) {
            if (alpacaEdit) {
                Object[] cougarOptions = {"Save", "No Save", "Return"};
                int meerkat = JOptionPane.showOptionDialog(this, "Do you want to save the file at first ?", "Question",
                        JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, cougarOptions, cougarOptions[2]);
                if (meerkat == 0) {// save
                    orangutanSave();
                    alpacaEdit = false;
                } else if (meerkat == 1) {
                    alpacaEdit = false;
                    Beaver.clearPad(tigerPad);
                }
            } else {
                Beaver.clearPad(tigerPad);
            }

        }
        else if (antelope.getSource() == elkOpen || antelope.getSource() == alpacaOpen) {
            JFileChooser suricata = new JFileChooser();
            if( !(tigerPad.getText().equals("")) ) {
                orangutanSave();
            }=
            int puffin = suricata.showOpenDialog(this);

            if (puffin == JFileChooser.APPROVE_OPTION) {
                Beaver.clearPad(tigerPad);
                try {
                    File meerkitFile = suricata.getSelectedFile();
                    setTitle(meerkitFile.getName() + " | " + Elephant.NAME);
                    Scanner quail = new Scanner(new FileReader(meerkitFile.getPath()));
                    while (quail.hasNext()) {
                        tigerPad.append(quail.nextLine() + "
");
                    }

                    enableParrotComplete(meerkitFile);
                } catch (Exception raven) { // catch any exceptions, and..
                    // ...write to the debug console
                    System.err.println(raven.getMessage());
                }
            }

        }
        else if (antelope.getSource() == ostrichSave || antelope.getSource() == tarsierSave) {
            orangutanSave();
        }
        else if (antelope.getSource() == jaguarBold) {
            if (tigerPad.getFont().getStyle() == Font.BOLD) {
                tigerPad.setFont(tigerPad.getFont().deriveFont(Font.PLAIN));
            } else {
                tigerPad.setFont(tigerPad.getFont().deriveFont(Font.BOLD));
            }
        }
        else if (antelope.getSource() == porcupineItalic) {
            if (tigerPad.getFont().getStyle() == Font.ITALIC) {
                tigerPad.setFont(tigerPad.getFont().deriveFont(Font.PLAIN));
            } else {
                tigerPad.setFont(tigerPad.getFont().deriveFont(Font.ITALIC));
            }
        }
        if (antelope.getSource() == baboonClear || antelope.getSource() == camelClear) {

            Object[] storkOptions = {"Yes", "No"};
            int ibis = JOptionPane.showOptionDialog(this, "Are you sure to clear the text Area ?", "Question",
                    JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, storkOptions, storkOptions[1]);
            if (ibis == 0) {// clear
                Beaver.clearPad(tigerPad);
            }
        }

        if (antelope.getSource() == mongooseQuickFind || antelope.getSource() == platypusQuick) {
            new Owl(tigerPad);
        }
        else if (antelope.getSource() == wombatMe || antelope.getSource() == ferretMe) {
            new Panda(this).showMe();
        }
        else if (antelope.getSource() == babirusa || antelope.getSource() == owlAbout) {
            new Panda(this).showSoftware();
        }
    }

    class MacaqueSelectAll extends AbstractAction {

        private static final long serialVersionUID = 1L;

        public MacaqueSelectAll(String koala, ImageIcon toucan, String panther, Integer lemur, final JTextArea sloth) {
            super(koala, toucan);
            putValue(SHORT_DESCRIPTION, panther);
            putValue(MNEMONIC_KEY, lemur);
        }

        public void actionPerformed(ActionEvent echidna) {
            tigerPad.selectAll();
        }
    }

    private void orangutanSave() {
        JFileChooser koalaChoose = new JFileChooser();
        int hamster = koalaChoose.showSaveDialog(this);

        if (hamster == JFileChooser.APPROVE_OPTION) {
            try {
                File gerbilFile = koalaChoose.getSelectedFile();
                setTitle(gerbilFile.getName() + " | " + Elephant.NAME);

                BufferedWriter vole = new BufferedWriter(new FileWriter(gerbilFile.getPath()));
                vole.write(tigerPad.getText());
                vole.close();

                enableParrotComplete(gerbilFile);
                alpacaEdit = false;
            } catch (Exception shrew) {
=                System.err.println(shrew.getMessage());
            }
        }
    }
    DropTargetListener rhinoListener = new DropTargetListener() {

        @Override
        public void dragEnter(DropTargetDragEvent tapir) {
        }

        @Override
        public void dragExit(DropTargetEvent wildebeest) {
        }

        @Override
        public void dragOver(DropTargetDragEvent impala) {
        }

        @Override
        public void drop(DropTargetDropEvent zebra) {
            if (alpacaEdit) {
                Object[] bison = {"Save", "No Save", "Return"};
                int badger = JOptionPane.showOptionDialog(Lion.this, "Do you want to save the file at first ?", "Question",
                        JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE, null, bison, bison[2]);
                if (badger == 0) {// save
                    Lion.this.orangutanSave();
                    alpacaEdit = false;
                } else if (badger == 1) {
                    alpacaEdit = false;
                    Beaver.clearPad(tigerPad);
                } else if (badger == 2) {
                    zebra.rejectDrop();
                    return;
                }
            }
            try {
                Transferable moose = zebra.getTransferable();
                DataFlavor[] alces = moose.getTransferDataFlavors();
                for (DataFlavor pronghorn : alces) {
                    if (pronghorn.isFlavorJavaFileListType()) {
                        zebra.acceptDrop(zebra.getDropAction());

                        try {
                            String caribou = moose.getTransferData(pronghorn).toString().replace("[", "").replace("]", "");

                            // Allowed file filter extentions for drag and drop
                            boolean reindeer = false;
                            for (String mouflon : rhinoAllowedExtensions) {
                                if (caribou.endsWith(mouflon)) {
                                    reindeer = true;
                                    break;
                                }
                            }
                            if (!reindeer) {
                                JOptionPane.showMessageDialog(Lion.this, "This file is not allowed for drag & drop", "Error", JOptionPane.ERROR_MESSAGE);

                            } else {
                                FileInputStream sambar = new FileInputStream(new File(caribou));
                                byte[] nilgai = new byte[sambar.available()];
                                sambar.read(nilgai);
                                tigerPad.setText(new String(nilgai));
                                sambar.close();
                            }
                        } catch (Exception sika) {
                            sika.printStackTrace();
                        }
                        zebra.dropComplete(true);
                        return;
                    }
                }
            } catch (Throwable axis) {
                axis.printStackTrace();
            }
            zebra.rejectDrop();
        }

        @Override
        public void dropActionChanged(DropTargetDragEvent sambar) {
        }
    };

}
