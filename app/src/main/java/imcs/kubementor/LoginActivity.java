package imcs.kubementor;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.ProgressDialog;
import imcs.kubementor.helper.SessionManager;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class LoginActivity extends AppCompatActivity {

    TextInputEditText Username, Password;

    Button btnLogin;

    String token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);
        btnLogin = findViewById(R.id.btnLogin);


        Username = findViewById(R.id.tUsername);
        Password = findViewById(R.id.tPassword);

        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(valid())
                {
                    login();
                }

            }
        });

        FirebaseInstanceId.getInstance().getInstanceId().addOnSuccessListener(LoginActivity.this, new OnSuccessListener<InstanceIdResult>() {
            @Override
            public void onSuccess(InstanceIdResult instanceIdResult) {
                String newToken = instanceIdResult.getToken();
                token = newToken;

                Log.d("_debug",token);
            }
        });
    }

    private void login() {

        final ProgressDialog progressDialog = new ProgressDialog();
        progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("username",Username.getText().toString());
        params.put("password",Password.getText().toString());
        params.put("app_token",token);
        params.put("app_client",AppConfig.APP_CLIENT);


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                try {
                    JSONObject jsonObject = new JSONObject(response);


                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        SessionManager sm = new SessionManager(getApplicationContext());
                        JSONObject data = jsonObject.getJSONObject("data");
                        String user_id = data.getString("user_id");
                        String api_key =  data.getString("api_key");
                        sm.setLogin(true,user_id,api_key);
                        Intent intent = new Intent(LoginActivity.this,MainActivity.class);
                        startActivity(intent);
                        finish();
                    }
                    else
                    {
                        String message = jsonObject.getString("message");
                        AlertDialog alertDialog = new AlertDialog.Builder(LoginActivity.this)
                                .setTitle("Opps")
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


        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_LOGIN, Request.Method.POST,params);
        webService.sendRequest();
    }

    private boolean valid() {
        if(Username.getText().toString().equals("") || Password.getText().toString().equals(""))
        {
            AlertDialog alertDialog = new AlertDialog.Builder(LoginActivity.this)
                    .setTitle("Opps")
                    .setMessage("Username dan password diperlukan.")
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
}
