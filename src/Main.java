import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> timestamp = Arrays.asList(102, 104, 100, 103, 101);

        List<Integer> replyTo = Arrays.asList(-1, 0, -1, 2, 2);

        List<String> messageText = Arrays.asList(
                "NewProjectUpdate",
                "GreatProgress",
                "MeetingAt3pm",
                "CanYouReschedule",
                "SoundsGood"
        );

        Map<Integer, TreeSet<Integer>> mpp = new HashMap<>();
        TreeSet<Integer> parents = new TreeSet<>((a, b) -> timestamp.get(a) - timestamp.get(b));
        for(int i = 0; i < 5; i++) {
            if(replyTo.get(i) == -1) {
                parents.add(i);
            } else {
                int p = replyTo.get(i);
                mpp.computeIfAbsent(p, k -> new TreeSet<>((a, b) -> timestamp.get(a) - timestamp.get(b))).add(i);
            }
        }
        List<List<String>> result = new ArrayList<>();
        for(int p : parents) {
            List<String> thread = new ArrayList<>();
            thread.add(messageText.get(p));
            for(int i : mpp.get(p)) {
                thread.add(messageText.get(i));
            }

            result.add(thread);
        }

        System.out.println(result);
    }
}
