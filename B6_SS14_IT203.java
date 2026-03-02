import java.util.*;

public class B6_SS14_IT203 {
    public static void main(String[] args) {

        List<Patient6> list = Arrays.asList(
                new Patient6("Lan", 25, "Tim mạch"),
                new Patient6("Hùng", 40, "Nội tiết"),
                new Patient6("Mai", 30, "Tim mạch")
        );

        Map<String, List<Patient6>> map = new HashMap<>();

        for (Patient6 p : list) {
            map.putIfAbsent(p.department, new ArrayList<>());
            map.get(p.department).add(p);
        }

        for (String khoa : map.keySet()) {
            System.out.println("Khoa " + khoa + " -> " + map.get(khoa));
        }

        String khoaDong = "";
        int max = 0;

        for (Map.Entry<String, List<Patient6>> entry : map.entrySet()) {
            if (entry.getValue().size() > max) {
                max = entry.getValue().size();
                khoaDong = entry.getKey();
            }
        }

        System.out.println("Khoa " + khoaDong + " đang đông nhất (" + max + " bệnh nhân)");
    }
}
