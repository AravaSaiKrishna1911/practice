import java.util.*;

public class SongPlayCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Map<String, Integer> songCount = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String[] parts = sc.nextLine().split(" ");
            String song = parts[1];
            int count = Integer.parseInt(parts[2]);
            songCount.put(song, songCount.getOrDefault(song, 0) + count);
        }

        List<Map.Entry<String, Integer>> songList = new ArrayList<>(songCount.entrySet());

        songList.sort((a, b) -> {
            if (!b.getValue().equals(a.getValue())) {
                return b.getValue() - a.getValue();
            } else {
                return a.getKey().compareTo(b.getKey());
            }
        });

        for (Map.Entry<String, Integer> entry : songList) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }
} 