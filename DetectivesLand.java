import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws Exception {
        List<String> inputByLine = new ArrayList<>();
        InputStreamReader isr = new InputStreamReader(System.in, "UTF-8");
        BufferedReader br = new BufferedReader(isr);
        String line = "";
        while ((line = br.readLine()) != null && !line.isEmpty()) {
            inputByLine.add(line.toString());
        }
        int L = Integer.parseInt(inputByLine.get(0));
        int N = Integer.parseInt(inputByLine.get(1));
        List<String> output = new ArrayList<>();
        for (int i = 2; i < 2 + N; i++) {
            String[] parts = inputByLine.get(i).split(" ");
            int W = Integer.parseInt(parts[0]);
            int H = Integer.parseInt(parts[1]);
            if (W < L || H < L) {
                output.add("New One");
            } else if (W == H) {
                output.add("Got it");
            } else {
                output.add("Sorry");
            }
        }
        for (String out : output) {
            System.out.println(out);
        }
        isr.close();
    }
} 