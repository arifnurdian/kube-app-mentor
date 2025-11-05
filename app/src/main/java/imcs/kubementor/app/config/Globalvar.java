package imcs.kubementor.app.config;

import java.util.HashMap;
import java.util.Map;

public class Globalvar {





    public static Map<String,String> SortingPost()
    {
        Map<String,String> sort = new HashMap<>();
        sort.put("DESC","Artikel terbaru");
        sort.put("ASC","Artikel terlama");
        return sort;
    }
    public static Map<String,String> SortingKonsultasi()
    {
        Map<String,String> sort = new HashMap<>();
        sort.put("DESC","Konsultasi terbaru");
        sort.put("ASC","Konsultasi terlama");
        return sort;
    }


}
