package imcs.kubementor.module.transaction.ui.main;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.whiteelephant.monthpicker.MonthPickerDialog;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Transaksi;
import imcs.kubementor.module.transaction.TransactionAdd;
import imcs.kubementor.module.transaction.adapter.TransaksiAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

import static com.github.mikephil.charting.utils.ColorTemplate.rgb;


/**
 * A placeholder fragment containing a simple view.
 */
public class PlaceholderFragment extends Fragment  {

    private static final String ARG_SECTION_NUMBER = "section_number";

    private PageViewModel pageViewModel;
    private int index;


    ListView lvTransaksi;
    TransaksiAdapter adapter;

    LinearLayout NoData, Data, btnFilter;
    PieChart pieChart;
    BarChart barChart;



    String pieText;

    ArrayList<PieEntry> pieList;
    ArrayList<BarEntry> pengeluaranList;
    ArrayList<BarEntry> pemasukanList;
    String[] months;

    TrxReceiver trxReceiver;

    TextView TotalTrx, txtFilter;

    int filter_month_pemasukan = 0;
    int filter_year_pemasukan = 0;
    int filter_month_pengeluaran = 0;
    int filter_year_pengeluaran = 0;




    public static PlaceholderFragment newInstance(int index) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ARG_SECTION_NUMBER, index);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onResume() {
        super.onResume();
        trxReceiver = new TrxReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(trxReceiver,
                new IntentFilter("TRX_REFRESH"));
    }

    @Override
    public void onPause() {
        super.onPause();
        //LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(trxReceiver);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        pageViewModel = ViewModelProviders.of(this).get(PageViewModel.class);
        index = 1;
        if (getArguments() != null) {
            index = getArguments().getInt(ARG_SECTION_NUMBER);
        }
        pageViewModel.setIndex(index);
    }


    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {





        final View root;
        if(index==1) {
            root = inflater.inflate(R.layout.transaction_rekapitulasi, container, false);
            pieChart = root.findViewById(R.id.pie_chart);
            barChart = root.findViewById(R.id.bar_chart);
            loadSummary();
        }
        else if(index==2){


            root = inflater.inflate(R.layout.transaction_pemasukan, container, false);
            lvTransaksi = root.findViewById(R.id.lvPemasukan);
            NoData = root.findViewById(R.id.no_data);
            Data = root.findViewById(R.id.data);
            TotalTrx = root.findViewById(R.id.total_pemasukan);
            loadTrx("pemasukan");

        }
        else{

            root = inflater.inflate(R.layout.transaction_pengeluaran, container, false);
            lvTransaksi = root.findViewById(R.id.lvPengeluaran);
            NoData = root.findViewById(R.id.no_data);
            Data = root.findViewById(R.id.data);
            TotalTrx = root.findViewById(R.id.total_pengeluaran);
            loadTrx("pengeluaran");
        }

        if(index==2 || index==3){




            /*
            pageViewModel.getData().observe(getViewLifecycleOwner(), new Observer<List<Transaksi>>() {
                @Override
                public void onChanged(@Nullable List<Transaksi> data) {
                    try {
                        adapter = new TransaksiAdapter(getContext(), data);
                        lvTransaksi.setAdapter(adapter);

                        if(adapter.getCount()>0){
                            NoData.setVisibility(View.GONE);
                            Data.setVisibility(View.VISIBLE);

                        }
                        else{
                            NoData.setVisibility(View.VISIBLE);
                            Data.setVisibility(View.GONE);
                        }
                    }
                    catch (Exception e){
                        Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                    }

                }
            });


             */

            View.OnClickListener addTrx = new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    TransactionAdd transactionAdd = new TransactionAdd();
                    Bundle bundle = new Bundle();
                    String jenis_transaksi = "";
                    if(index==2){
                        jenis_transaksi = "pemasukan";
                    }
                    if(index==3){
                        jenis_transaksi = "pengeluaran";
                    }

                    bundle.putString("jenis_transaksi",jenis_transaksi);

                    transactionAdd.setArguments(bundle);
                    transactionAdd.show(getChildFragmentManager(),"");

                }
            };

            Button btnAddTrx = root.findViewById(R.id.btnAddTrx);
            btnAddTrx.setOnClickListener(addTrx);
            Button btnAddTrx2 = root.findViewById(R.id.btnAddTrx2);
            btnAddTrx2.setOnClickListener(addTrx);

            btnFilter = root.findViewById(R.id.btnFilter);
            txtFilter = root.findViewById(R.id.txt_filter);

            final Calendar calendar = Calendar.getInstance();

            calendar.set(Calendar.YEAR,calendar.get(Calendar.YEAR));
            calendar.set(Calendar.MONTH,calendar.get(Calendar.MONTH));
            calendar.set(Calendar.DAY_OF_MONTH,1);

            final SimpleDateFormat sf = new SimpleDateFormat("MMM yyyy");
            txtFilter.setText(sf.format(calendar.getTime()));

            btnFilter.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {


                    MonthPickerDialog.Builder builder = new MonthPickerDialog.Builder(getContext(), new MonthPickerDialog.OnDateSetListener() {
                        @Override
                        public void onDateSet(int selectedMonth, int selectedYear) {
                            Calendar selected = Calendar.getInstance();

                            selected.set(Calendar.YEAR,selectedYear);
                            selected.set(Calendar.MONTH,selectedMonth);
                            selected.set(Calendar.DAY_OF_MONTH,1);


                            txtFilter.setText(sf.format(selected.getTime()));

                            selectedMonth = selectedMonth + 1;
                            if(index==2){
                                filter_month_pemasukan = selectedMonth;
                                filter_year_pemasukan = selectedYear;
                                loadTrx("pemasukan");
                            }
                            if(index==3){
                                filter_month_pengeluaran= selectedMonth;
                                filter_year_pengeluaran = selectedYear;
                                loadTrx("pengeluaran");
                            }



                        }
                    }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH));

                    builder.setMinYear(2019)
                            .setActivatedYear(calendar.get(Calendar.YEAR))
                            .setTitle("Pilih bulan")
                            //.showMonthOnly()
                            .build()
                            .show();
                }
            });


        }

        return root;
    }

    private void loadCart()
    {


        PieDataSet pieDataSet = new PieDataSet(pieList,"");

        int[] COLORS = {
                rgb("#00B1A5"), rgb("#81CB62")
        };
        pieDataSet.setColors(COLORS);
        pieDataSet.setValueTextColor(Color.WHITE);
        pieDataSet.setValueTextSize(14f);
        //pieDataSet.setDrawValues(false);

        PieData pieData = new PieData(pieDataSet);

        pieChart.setData(pieData);
        pieChart.invalidate();
        pieChart.getDescription().setEnabled(false);

        pieChart.setDrawEntryLabels(false);



        pieChart.setCenterText(pieText);

        pieChart.animate();






        BarDataSet dataSetPengeluaran = new BarDataSet(pengeluaranList,"Pengeluaran");
        dataSetPengeluaran.setColor(getContext().getResources().getColor(R.color.green));

        BarDataSet dataSetPemasukan= new BarDataSet(pemasukanList,"Pemasukan");
        dataSetPemasukan.setColor(getContext().getResources().getColor(R.color.colorPrimary));

        BarData barData = new BarData(dataSetPemasukan,dataSetPengeluaran);

        barChart.setData(barData);
        barChart.getDescription().setEnabled(false);



        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setCenterAxisLabels(true);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);



        xAxis.setGranularity(1);
        xAxis.setGranularityEnabled(true);

        barChart.setDragEnabled(true);
        barChart.setVisibleXRangeMaximum(3);

        float barSpace = 0.1f;
        float groupSpace = 0.5f;

        barData.setBarWidth(0.15f);
        barChart.getXAxis().setAxisMinimum(0);

        barChart.groupBars(0,groupSpace,barSpace);
        barChart.invalidate();

        barChart.getAxisLeft().setDrawGridLines(false);
        barChart.getXAxis().setDrawGridLines(false);

        barChart.getAxisRight().setDrawLabels(false);
        barChart.getAxisLeft().setDrawLabels(false);
    }

    private void loadSummary() {

        //final ProgressDialog progressDialog = new ProgressDialog();
        //progressDialog.show(getChildFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                //progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){

                        JSONObject data = jsonObject.getJSONObject("data");

                        int p_pemasukan =  Integer.parseInt(data.getString("p_pemasukan"));
                        int p_pengeluaran = Integer.parseInt(data.getString("p_pengeluaran"));

                        pieList= new ArrayList<>();
                        pieList.add(new PieEntry(p_pemasukan,"Pemasukan"));
                        pieList.add(new PieEntry(p_pengeluaran,"Pengeluaran"));

                        pieText = "Total : Rp. "+data.getString("nf_total");

                        JSONObject monthly = jsonObject.getJSONObject("monthly");

                        JSONArray dt_pemasukan = monthly.getJSONArray("pemasukan");
                        JSONArray dt_pengeluaran= monthly.getJSONArray("pengeluaran");
                        JSONArray dt_label = monthly.getJSONArray("label");

                        pengeluaranList = new ArrayList<>();
                        pemasukanList = new ArrayList<>();
                        months = new String[dt_label.length()];
                        for(int y=0;y < dt_label.length(); y++)
                        {
                            pemasukanList.add(new BarEntry((y+1),dt_pemasukan.getInt(y)));
                            pengeluaranList.add(new BarEntry((y+1),dt_pengeluaran.getInt(y)));
                            months[y] = dt_label.getString(y);
                        }



                        loadCart();
                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                    }



                }
                catch (JSONException e)
                {
                    Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void error(VolleyError error) {
                //progressDialog.dismiss();
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {
                //progressDialog.dismiss();

            }

            @Override
            public void onCancel() {
                //progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(getContext(), webServiceCallback, AppConfig.URL_TRANSAKSI_SUMMARY, Request.Method.POST,params);
        webService.sendRequest();


    }

    private void loadTrx(final String jenis) {

        final ArrayList<Transaksi> trx = new ArrayList<>();


        //final ProgressDialog progressDialog = new ProgressDialog();
        //progressDialog.show(getChildFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("jenis",jenis);
        if(jenis.equals("pemasukan")){
            params.put("month",String.valueOf(filter_month_pemasukan));
            params.put("year",String.valueOf(filter_year_pemasukan));
        }
        if(jenis.equals("pengeluaran")){
            params.put("month",String.valueOf(filter_month_pengeluaran));
            params.put("year",String.valueOf(filter_year_pengeluaran));
        }



        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {

                //progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){

                        JSONObject total = jsonObject.getJSONObject("total");
                        String  total_trx= "";
                        if(jenis.equals("pemasukan")){
                            total_trx = total.getString("nf_pemasukan");
                        }
                        else {
                            total_trx = total.getString("nf_pengeluaran");
                        }
                        TotalTrx.setText(total_trx);

                        JSONArray data= jsonObject.getJSONArray("data");
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            Transaksi transaksi= new Transaksi(
                                    row.getString("id_jurnal"),
                                    jenis,
                                    row.getString("keterangan"),
                                    row.getString("nominal_trx"),
                                    row.getString("tanggal_trx"),
                                    row.getString("link_lampiran"),
                                    row.getString("nama_akun")
                            );

                            trx.add(transaksi);
                        }

                        adapter = new TransaksiAdapter(getContext(), trx);
                        lvTransaksi.setAdapter(adapter);

                        if(adapter.getCount()>0){
                            NoData.setVisibility(View.GONE);
                            Data.setVisibility(View.VISIBLE);

                        }
                        else{
                            NoData.setVisibility(View.VISIBLE);
                            Data.setVisibility(View.GONE);
                        }

                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
                    }



                }
                catch (JSONException e)
                {
                    Toast.makeText(getContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void error(VolleyError error) {

                //progressDialog.dismiss();
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {

                //progressDialog.dismiss();

            }

            @Override
            public void onCancel() {

                //progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(getContext(), webServiceCallback, AppConfig.URL_TRANSAKSI_LIST, Request.Method.POST,params);
        webService.sendRequest();


    }


    private class TrxReceiver extends BroadcastReceiver{

        @Override
        public void onReceive(Context context, Intent intent) {

            if(index==2){
                loadTrx("pemasukan");
            }
            if(index==3){
                loadTrx("pengeluaran");
            }
            Log.d("_debug","index:"+index);

        }
    }


}