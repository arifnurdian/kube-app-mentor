package imcs.kubementor.module.post;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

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
import imcs.kubementor.app.model.PostCategory;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.module.post.adapter.PostCategoryAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class PostCategoryActivity extends AppCompatActivity  implements PostCategoryAdapter.PostCategoryAdapterCallback {


    PostCategoryAdapter adapter;
    List<PostCategory> list;
    ListView listView;
    EditText tSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_category_activity);
        listView = findViewById(R.id.lvKategori);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Pilih Kategori");

        tSearch = findViewById(R.id.search);

        tSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                adapter.search(charSequence.toString());
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        loadData();
    }

    private void loadData() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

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
                        initData(data);
                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        Toast.makeText(getApplicationContext(), message, Toast.LENGTH_SHORT).show();
                    }



                }
                catch (JSONException e)
                {
                    Toast.makeText(getApplicationContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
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

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_POST_CATEGORY, Request.Method.GET,params);
        webService.sendRequest();

    }

    private void initData(JSONArray data) {

        try {
            ArrayList<PostCategory> list = new ArrayList<>();
            for (int i = 0; i < data.length(); i++) {
                JSONObject row = data.getJSONObject(i);

                PostCategory kategori= new PostCategory(
                        row.getString("category_id"),
                        row.getString("category_name")
                );
                list.add(kategori);
            }


            adapter = new PostCategoryAdapter(this,list);
            listView.setAdapter(adapter);

        }
        catch (JSONException e)
        {

        }


    }


    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }



    @Override
    public void onSelectedCategory(PostCategory kategori) {
        Intent data = new Intent();
        data.putExtra("category_id",kategori.getId());
        data.putExtra("category_name",kategori.getCategory());
        setResult(RESULT_OK,data);
        finish();
    }
}
