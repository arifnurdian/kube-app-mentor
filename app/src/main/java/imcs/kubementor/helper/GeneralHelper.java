package imcs.kubementor.helper;

import android.content.Context;

import imcs.kubementor.R;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


/**
 * Created by nurdian on 10/23/2017.
 */

public class GeneralHelper {
    private Context context;
    public GeneralHelper()
    {

    }

    public GeneralHelper(Context context){
        this.context = context;
    }

    public String getHumanDate(Date date, String default_display){
        String displayDate = default_display;
        Calendar yesterday = Calendar.getInstance();
        yesterday.setTime(new Date());
        yesterday.add(Calendar.DATE,-1);

        Calendar today = Calendar.getInstance();
        today.setTime(new Date());

        Calendar tomorrow = Calendar.getInstance();
        tomorrow.setTime(new Date());
        tomorrow.add(Calendar.DATE,1);

        Calendar selectedDate = Calendar.getInstance();
        selectedDate.setTime(date);

        DateFormat dateFormat = DateFormat.getDateInstance();

        String yesterdayDate = dateFormat.format(yesterday.getTimeInMillis());
        String todayDate = dateFormat.format(today.getTimeInMillis());
        String tomorrowDate = dateFormat.format(tomorrow.getTimeInMillis());
        String selected = dateFormat.format(selectedDate.getTimeInMillis());


        if(selected.equals(todayDate)){
            displayDate = context.getResources().getString(R.string.today);
        }
        if(selected.equals(yesterdayDate)){
            displayDate = context.getResources().getString(R.string.yesterday);
        }
        if(selected.equals(tomorrowDate)){
            displayDate = context.getResources().getString(R.string.tomorrow);
        }
        return displayDate;
    }

    public String convertDate(String tanggal)
    {
        if(tanggal!="null") {
            String[] arrRegDate = tanggal.split("-");
            int YEAR = Integer.parseInt(arrRegDate[0]);
            int MONTH = Integer.parseInt(arrRegDate[1]);
            int DAY = Integer.parseInt(arrRegDate[2]);
            Calendar calendar = Calendar.getInstance();
            calendar.set(YEAR, (MONTH - 1), DAY);

            //DateFormat df = DateFormat.getDateInstance();
            //tanggal = df.format(calendar.getTimeInMillis());

            SimpleDateFormat sf = new SimpleDateFormat("dd MMMM yyyy");
            tanggal = sf.format(calendar.getTime());

            tanggal = getHumanDate(calendar.getTime(), tanggal);
        }
        return tanggal;
    }


}
