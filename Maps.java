package OOPbonus;
import java.util.HashMap;
import java.util.Map;

/* Krijo nje Map<Integer, String> muajt dhe mbusheni me muajt e vitit. Printoni listen e muajve.
Modifikoni vleren e key = 3 dhe vendosni "Shtator", printoni serisht vlerat
 */

public class Maps {
    public static void main(String[] args) {
        Map<Integer, String> months = new HashMap<Integer, String>();
        months.put(1, "January");
        months.put(2, "February");
        months.put(3, "March");
        months.put(4, "April");
        months.put(5, "May");
        months.put(6, "June");
        months.put(7, "July");
        months.put(8, "August");
        months.put(9, "September");
        months.put(10, "October");
        months.put(11, "November");
        months.put(12, "December");

        System.out.println("Original list: ");
        for(Map.Entry m : months.entrySet()) {
            System.out.println(m.getKey() + " " + m.getValue());
        }

        months.put(3, "September");
        System.out.println("Edited list: ");
        for(Map.Entry m : months.entrySet()) {
            System.out.println(m.getKey() + " " + m.getValue());
        }
    }
}
