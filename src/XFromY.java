import java.util.*;

public class XFromY {
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd;
    }

    static void insert(TrieNode root, String word) {
        TrieNode node = root;
        for (char ch : word.toCharArray()) {
            if (node.children[ch - 'a'] == null)
                node.children[ch - 'a'] = new TrieNode();
            node = node.children[ch - 'a'];
        }
        node.isEnd = true;
    }

    static List<Integer> search(TrieNode root, String X, int start) {
        List<Integer> matchedLengths = new ArrayList<>();
        TrieNode node = root;
        for (int i = start; i < X.length(); i++) {
            char ch = X.charAt(i);
            if (node.children[ch - 'a'] == null)
                break;
            node = node.children[ch - 'a'];
            matchedLengths.add(i - start + 1);
        }
        return matchedLengths;
    }

    static class State {
        int pos;
        int substringsUsed;
        int fromY;
        int fromRevY;

        State(int pos, int substringsUsed, int fromY, int fromRevY) {
            this.pos = pos;
            this.substringsUsed = substringsUsed;
            this.fromY = fromY;
            this.fromRevY = fromRevY;
        }

        int cost(int S, int R) {
            return fromY * S + fromRevY * R;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String X = sc.nextLine();
        String Y = sc.nextLine();
        int S = sc.nextInt();
        int R = sc.nextInt();

        int n = X.length();
        TrieNode trieY = new TrieNode(), trieRevY = new TrieNode();
        String revY = new StringBuilder(Y).reverse().toString();

        for (int i = 0; i < Y.length(); i++) {
            insert(trieY, Y.substring(i));
            insert(trieRevY, revY.substring(i));
        }

        PriorityQueue<State> pq = new PriorityQueue<>(Comparator
                .comparingInt((State s) -> s.substringsUsed)
                .thenComparingInt(s -> s.cost(S, R)));

        Map<Integer, State> bestAt = new HashMap<>();
        pq.offer(new State(0, 0, 0, 0));

        while (!pq.isEmpty()) {
            State curr = pq.poll();
            if (bestAt.containsKey(curr.pos)) {
                State prev = bestAt.get(curr.pos);
                if (!isBetter(curr, prev, S, R)) continue;
            }
            bestAt.put(curr.pos, curr);

            if (curr.pos == n) {
                System.out.println(curr.cost(S, R));
                return;
            }

            for (int len : search(trieY, X, curr.pos)) {
                int end = curr.pos + len;
                pq.offer(new State(end, curr.substringsUsed + 1, curr.fromY + 1, curr.fromRevY));
            }
            for (int len : search(trieRevY, X, curr.pos)) {
                int end = curr.pos + len;
                pq.offer(new State(end, curr.substringsUsed + 1, curr.fromY, curr.fromRevY + 1));
            }
        }

        System.out.println("Impossible");
    }

    static boolean isBetter(State a, State b, int S, int R) {
        if (a.substringsUsed != b.substringsUsed)
            return a.substringsUsed < b.substringsUsed;
        return a.cost(S, R) < b.cost(S, R);
    }
}

