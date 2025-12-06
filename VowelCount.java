public class VowelCount {
    public static void main(String[] args) {
        // Use command-line arguments as the input string if provided,
        // otherwise use a sample string.
        String input;
        if (args.length > 0) {
            input = String.join(" ", args);
        } else {
            input = "Hello, this is a sample string to count vowels.";
        }

        int vowels = 0;
        String lower = input.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowels++;
            }
        }

        System.out.println("Input string: " + input);
        System.out.println("Number of vowels: " + vowels);
    }
}
