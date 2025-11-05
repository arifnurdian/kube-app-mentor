package imcs.kubementor.module.profile;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class SettingActivity extends AppCompatActivity {

    EditText PasswordBaru, PasswordLama, KonfirmasiPassword;

    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile_setting_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        PasswordBaru = findViewById(R.id.password_baru);
        PasswordLama = findViewById(R.id.password_lama);
        KonfirmasiPassword = findViewById(R.id.konfirmasi_password);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(valid()){
                    change_pwd();
                }
            }
        });



    }

    private void change_pwd() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("current_password",PasswordLama.getText().toString());
        params.put("password",PasswordBaru.getText().toString());
        params.put("password_confirmation",KonfirmasiPassword.getText().toString());



        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    String message = "";

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        message = "Password berhasil diubah";
                        PasswordBaru.setText("");
                        PasswordLama.setText("");
                        KonfirmasiPassword.setText("");
                    }
                    else
                    {
                        message = jsonObject.getString("message");

                    }

                    AlertDialog alertDialog = new AlertDialog.Builder(SettingActivity.this)
                            .setTitle("Info")
                            .setMessage(message)
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            })
                            .create();
                    alertDialog.show();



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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_CHANGE_PASSWORD, Request.Method.POST,params);
        webService.sendRequest();
    }

    private boolean valid() {
        if(PasswordLama.getText().toString().equals("") || PasswordBaru.getText().toString().equals("") || KonfirmasiPassword.getText().toString().equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(SettingActivity.this)
                    .setTitle("Opps")
                    .setMessage("Data belum lengkap")
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    })
                    .create();
            alertDialog.show();
            return false;
        }
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }
}
