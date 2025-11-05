package imcs.kubementor.module.post;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.bumptech.glide.Glide;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class PostDetailActivity extends AppCompatActivity {

    TextView Title, Author, Tanggal, Content;
    ImageView Picture, Icon, btnShare;

    final int REQ_EDIT = 1002;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_detail_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Title = findViewById(R.id.post_title);
        Author = findViewById(R.id.post_author);
        Tanggal = findViewById(R.id.post_date);
        Content = findViewById(R.id.post_content);
        Picture = findViewById(R.id.post_picture);
        Icon = findViewById(R.id.post_icon);
        btnShare = findViewById(R.id.btnShare);

        Title.setText(getIntent().getStringExtra("title"));
        Author.setText(getIntent().getStringExtra("author"));
        Tanggal.setText(getIntent().getStringExtra("tanggal"));
        Content.setText("");

        String picture = getIntent().getStringExtra("picture");
        String icon = getIntent().getStringExtra("icon");
        String content = getIntent().getStringExtra("content");

        if(!picture.equals(""))
        {
            Glide.with(this).load(picture).centerCrop().into(Picture);
        }

        if(!icon.equals(""))
        {
            Glide.with(this).load(icon).centerCrop().into(Icon);
        }

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.N){
            Content.setText(Html.fromHtml(content,Html.FROM_HTML_MODE_COMPACT));
        }
        else{
            Content.setText(Html.fromHtml(content));
        }

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String url = getIntent().getStringExtra("url");
                String msg = getIntent().getStringExtra("title") + " \n \n"+ url;
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_TEXT,msg);
                intent.setType("text/plain");

                Intent share = Intent.createChooser(intent,null);
                startActivity(share);
            }
        });

    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.post_detail_menu,menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.action_edit)
        {
            Intent edit = new Intent(PostDetailActivity.this, PostEditActivity.class);
            edit.putExtra("post_id",getIntent().getStringExtra("post_id"));
            edit.putExtra("title",getIntent().getStringExtra("title"));
            edit.putExtra("tanggal",getIntent().getStringExtra("tanggal"));
            edit.putExtra("content",getIntent().getStringExtra("content"));
            edit.putExtra("picture",getIntent().getStringExtra("picture"));
            edit.putExtra("old_picture",getIntent().getStringExtra("old_picture"));
            edit.putExtra("kategori",getIntent().getStringExtra("kategori"));
            edit.putExtra("post_status",getIntent().getStringExtra("post_status"));

            startActivityForResult(edit,REQ_EDIT);

        }
        if(id==R.id.action_delete)
        {
            final AlertDialog alertDialog = new AlertDialog.Builder(this)
                    .setTitle("Hapus transaksi")
                    .setMessage("Apakah anda yakin akan menghapus transaksi ?")
                    .setPositiveButton("Ya, Hapus", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            delete();
                        }
                    })
                    .setNegativeButton("Batal", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    })
                    .create();
            alertDialog.show();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode==RESULT_OK && requestCode == REQ_EDIT)
        {
            setResult(RESULT_OK);
            finish();
        }
    }

    private void delete() {


        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("post_id",getIntent().getStringExtra("post_id"));

        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    String message = jsonObject.getString("message");
                    Toast.makeText(PostDetailActivity.this, message, Toast.LENGTH_SHORT).show();
                    if(!error){
                        setResult(RESULT_OK);
                        finish();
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_POST_DELETE, Request.Method.POST,params);
        webService.sendRequest();
    }
}
