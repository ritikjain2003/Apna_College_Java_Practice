import java.util.*;

public class NoMoreSymbols {
    static Set<String> validDigits = Set.of(
            "zero", "one", "two", "three", "four",
            "five", "six", "seven", "eight", "nine"
    );
    static Set<String> operations = Set.of("add", "sub", "mul", "rem", "pow");
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] tokens = line.split("\\s+");
        for (String token : tokens) {
            if (operations.contains(token)) continue;
            if (!isValidNumberWord(token)) {
                System.out.println("expression evaluation stopped invalid words present");
                return;
            }
        }
        List<String> processed = new ArrayList<>();
        for (String token : tokens) {
            if (operations.contains(token)) {
                processed.add(token);
            } else {
                processed.add(String.valueOf(parseWordNumber(token)));
            }
        }
        try {
            Result res = evaluate(processed, 0);
            if (res.nextIndex != processed.size()) {
                System.out.println("expression is not complete or invalid");
            } else {
                System.out.println(res.value);
            }
        } catch (Exception e) {
            System.out.println("expression is not complete or invalid");
        }
    }
    private static int parseWordNumber(String word) {
        String[] parts = word.split("c");
        StringBuilder num = new StringBuilder();
        for (String p : parts) {
            num.append(String.valueOf(wordToDigit(p)));
        }
        return Integer.parseInt(num.toString());
    }
    private static int wordToDigit(String word) {
        switch (word) {
            case "zero": return 0;
            case "one": return 1;
            case "two": return 2;
            case "three": return 3;
            case "four": return 4;
            case "five": return 5;
            case "six": return 6;
            case "seven": return 7;
            case "eight": return 8;
            case "nine": return 9;
            default: return -1;
        }
    }
    private static boolean isValidNumberWord(String word) {
        String[] parts = word.split("c");
        for (String p : parts) {
            if (!validDigits.contains(p)) return false;
        }
        return true;
    }
    static class Result {
        int value;
        int nextIndex;
        Result(int val, int idx) {
            value = val;
            nextIndex = idx;
        }
    }
    private static Result evaluate(List<String> tokens, int index) {
        if (index >= tokens.size()) throw new RuntimeException();
        String token = tokens.get(index);
        if (operations.contains(token)) {
            Result left = evaluate(tokens, index + 1);
            Result right = evaluate(tokens, left.nextIndex);
            int result = compute(token, left.value, right.value);
            return new Result(result, right.nextIndex);
        } else {

            return new Result(Integer.parseInt(token), index + 1);
        }
    }
    private static int compute(String op, int a, int b) {
        switch (op) {
            case "add": return a + b;
            case "sub": return a - b;
            case "mul": return a * b;
            case "rem": return b == 0 ? 0 : a % b;
            case "pow": return (int) Math.pow(a, b);
            default: throw new IllegalArgumentException();
        }
    }
}
