import java.util.ArrayList;
import java.util.HashSet;//yg pertama muncul
import java.util.List;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.TreeSet;//sesuai abjad
import java.util.HashMap;
import java.util.Map;
public class Mahasiswa {
    public static void main(String[] args) {

        List<String> dataList = new ArrayList<>();
        dataList.add("joko");
        dataList.add("budi");
        dataList.add("Rina");

        System.out.println("Data List :" + dataList);

        //Set
        Set<String> dataSet = new HashSet<>();
        dataSet.add("joko");
        dataSet.add("budi");
        dataSet.add("Rina");
        dataSet.add("joko");
        dataSet.add("budi");
        dataSet.add("Rina");

        System.out.println("Data Set :" + dataSet);

        Set<String> dataSet1 = new LinkedHashSet<>();
        dataSet1.add("joko");
        dataSet1.add("budi");
        dataSet1.add("Rina");
        dataSet1.add("miya");

        System.out.println("Data Set1 :" + dataSet1);

        Set<String> dataSet2 = new TreeSet<>();
        dataSet2.add("joko");
        dataSet2.add("Budi");
        dataSet2.add("Rina");
        dataSet2.add("Agus");

        System.out.println("Data Set2 :" + dataSet2);

       Map<String,Integer> StokBuah = new HashMap<>();
       StokBuah.put("apel ", 50);
       StokBuah.put("Mangga", 150);

        System.out.println("stok apel:" + StokBuah.get("apel"));
        System.out.println("stok Mangga:" + StokBuah.get("Mangga"));


    }

}
