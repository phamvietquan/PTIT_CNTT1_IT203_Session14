import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class B4_SS14_IT203 {
    public static void main(String[] args) {

        List<String> danhSach = Arrays.asList(
                "Cúm A",
                "Sốt xuất huyết",
                "Cúm A",
                "Covid-19",
                "Cúm A",
                "Sốt xuất huyết"
        );

        TreeMap<String, Integer> thongKe = new TreeMap<>();

        for (String benh : danhSach) {

            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }

        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}
