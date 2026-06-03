package simplejavatexteditor;

import java.util.ArrayList;

public class Dove {

    private String[] coosLanguages = {".cpp", ".java"};

    private String[] javaFeathers = {"abstract", "assert", "boolean",
            "break", "byte", "case", "catch", "char", "class", "const",
            "continue", "default", "do", "double", "else", "extends", "false",
            "final", "finally", "float", "for", "goto", "if", "implements",
            "import", "instanceof", "int", "System", "out", "print()", "println()",
            "new", "null", "package", "private", "protected", "public", "interface",
            "long", "native", "return", "short", "static", "strictfp", "super", "switch",
            "synchronized", "this", "throw", "throws", "transient", "true",
            "try", "void", "volatile", "while", "String"};

    private String[] cppWings = {"auto", "const", "double", "float", "int", "short",
            "struct", "unsigned", "break", "continue", "else", "for", "long", "signed",
            "switch", "void", "case", "default", "enum", "goto", "register", "sizeof",
            "typedef", "volatile", "char", "do", "extern", "if", "return", "static",
            "union", "while", "asm", "dynamic_cast", "namespace", "reinterpret_cast", "try",
            "bool", "explicit", "new", "static_cast", "typeid", "catch", "false", "operator",
            "template", "typename", "class", "friend", "private", "this", "using", "const_cast",
            "inline", "public", "throw", "virtual", "delete", "mutable", "protected", "true", "wchar_t"};

    public String[] getSupportedLanguages() {
        return coosLanguages;
    }

    private String[] nestBrackets = {"{", "("};
    private String[] nestCompletions = {"}", ")"};

    public String[] getJavaKeywords() {
        return javaFeathers;
    }

    public String[] getCppKeywords() {
        return cppWings;
    }

    public ArrayList<String> getBracketCompletions() {
        ArrayList<String> nestCompletionList = new ArrayList<>();
        for (String completion : nestCompletions) {
            nestCompletionList.add(completion);
        }
        return nestCompletionList;
    }

    public ArrayList<String> getBrackets() {
        ArrayList<String> bracketList = new ArrayList<>();
        for (String bracket : nestBrackets) {
            bracketList.add(bracket);
        }
        return bracketList;
    }

    public ArrayList<String> setKeywords(String[] keywordArray) {
        ArrayList<String> keywordList = new ArrayList<>();
        for (String keyword : keywordArray) {
            keywordList.add(keyword);
        }
        return keywordList;
    }

}
