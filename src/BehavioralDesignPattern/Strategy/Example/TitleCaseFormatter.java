package BehavioralDesignPattern.Strategy.Example;

public class TitleCaseFormatter implements TextFormatter {
	
	
    public String format(String text) {
        String[] words = text.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i > 0) sb.append(" ");
            sb.append(Character.toUpperCase(words[i].charAt(0)));
            sb.append(words[i].substring(1).toLowerCase());
        }
        return sb.toString();
    }
}

