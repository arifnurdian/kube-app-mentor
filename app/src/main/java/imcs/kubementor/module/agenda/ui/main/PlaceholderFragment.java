package imcs.kubementor.module.agenda.ui.main;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.agenda.adapter.AgendaAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;


/**
 * A placeholder fragment containing a simple view.
 */
public class PlaceholderFragment extends Fragment {

    private static final String ARG_SECTION_NUMBER = "section_number";

    private PageViewModel pageViewModel;

    List<Agenda> dataAll, dataSegera, dataSelesai;

    AgendaAdapter adapter;
    RecyclerView rvAgenda;
    LinearLayout NoData;

    public static PlaceholderFragment newInstance(int index) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(ARG_SECTION_NUMBER, index);
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loadData();


        pageViewModel = ViewModelProviders.of(this).get(PageViewModel.class);



    }

    private void loadData() {

        dataAll = new ArrayList<>();
        dataSegera = new ArrayList<>();
        dataSelesai = new ArrayList<>();


        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getChildFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        JSONArray data= jsonObject.getJSONArray("data");
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            Agenda agenda = new Agenda(
                                    row.getString("id_agenda"),
                                    row.getString("nama_agenda"),
                                    row.getString("deskripsi"),
                                    row.getString("poster_agenda"),
                                    row.getString("tanggal_mulai"),
                                    row.getString("status_agenda"),
                                    row.getString("penyelenggara"),
                                    row.getString("link_logo_penyelenggara"),
                                    row.getString("alamat"),
                                    row.getString("latitude"),
                                    row.getString("longitude"),
                                    row.getString("link_agenda")
                            );

                            if(agenda.getStatus().equals("Selesai")){
                                dataSelesai.add(agenda);
                            }
                            else{
                                dataSegera.add((agenda));
                            }

                            dataAll.add(agenda);

                            int index = 1;
                            if (getArguments() != null) {
                                index = getArguments().getInt(ARG_SECTION_NUMBER);
                            }

                            if(index==1){
                                pageViewModel.setData(dataAll);
                            }
                            else if(index==2){
                                pageViewModel.setData(dataSegera);
                            }
                            else if(index==3){
                                pageViewModel.setData(dataSelesai);
                            }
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
                progressDialog.dismiss();
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {
                progressDialog.dismiss();

            }

            @Override
            public void onCancel() {
                progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(getContext(), webServiceCallback, AppConfig.URL_AGENDA_LIST, Request.Method.POST,params);
        webService.sendRequest();



        /*

        List<Agenda> data = new ArrayList<>();

        if(i==1){
            data = dataAll;
        }
        else if(i==2){
            data = dataSegera;
        }
        else{
            data = dataSelesai;
        }

        adapter = new AgendaAdapter(getContext(),data);
        rvAgenda.setLayoutManager(new GridLayoutManager(getContext(),1));
        rvAgenda.setAdapter(adapter);

         */


    }

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.agenda_fragment, container, false);

        rvAgenda = root.findViewById(R.id.rvAgenda);
        NoData = root.findViewById(R.id.no_data);

        final EditText Search = root.findViewById(R.id.search);
        Search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                adapter.search(String.valueOf(charSequence));
                if(adapter.getItemCount()>0){
                    NoData.setVisibility(View.GONE);
                }
                else{
                    NoData.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });



        pageViewModel.getData().observe(getViewLifecycleOwner(), new Observer<List<Agenda>>() {
            @Override
            public void onChanged(@Nullable List<Agenda> data) {
                adapter = new AgendaAdapter(getContext(),data);
                rvAgenda.setLayoutManager(new GridLayoutManager(getContext(),1));
                rvAgenda.setAdapter(adapter);

                String search = Search.getText().toString();

                if(!search.equals("")){
                    adapter.search(search);
                }
                if(adapter.getItemCount()>0){
                    NoData.setVisibility(View.GONE);
                }
                else{
                    NoData.setVisibility(View.VISIBLE);
                }
            }
        });










        return root;
    }


}