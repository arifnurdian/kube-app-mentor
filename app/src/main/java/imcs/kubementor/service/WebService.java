package imcs.kubementor.service;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.error.AuthFailureError;
import com.android.volley.error.NetworkError;
import com.android.volley.error.NoConnectionError;
import com.android.volley.error.ParseError;
import com.android.volley.error.ServerError;
import com.android.volley.error.TimeoutError;
import com.android.volley.error.VolleyError;
import com.android.volley.request.SimpleMultiPartRequest;
import com.android.volley.request.StringRequest;
import com.android.volley.toolbox.HurlStack;
import com.android.volley.toolbox.Volley;
import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.helper.SessionManager;
import imcs.kubementor.helper.SocketFactory;

import java.util.HashMap;
import java.util.Map;


public class WebService {
    String url;
    static String result;
    int method, maxRetry, retry;
    Map<String, String> params;


    Context context;


    WebServiceCallback callback=null;


    String file, file_path;

    SessionManager sessionManager;

    public WebService(Context context, WebServiceCallback callback, String url, int method, Map<String, String> params) {
        this.context = context;
        this.callback = callback;
        this.url = url;
        this.method = method;
        this.params = params;
        this.maxRetry = 3;
        this.retry = 0;

        result = "";

        this.file = this.file_path ="";

        sessionManager = new SessionManager(this.context);

    }


    public void sendRequest()
    {
        if(method== Request.Method.POST)
        {
            postRequest();
        }
        else
        {
            getRequest();
        }

    }

    private void postRequest()
    {
        StringRequest request = new StringRequest(method, url, SuccessListener(), ErrorListener() ){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("App-Key", AppConfig.APP_KEY);
                params.put("Api-Key", sessionManager.getApiKey());
                params.put("App-Client",AppConfig.APP_CLIENT);
                return params;
            }

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                return params;
            }

        };


        request.setShouldCache(false);

        RequestQueue queue = Volley.newRequestQueue(context);
        if(AppConfig.SSL_ENABLED) {
            SocketFactory socketFactory = new SocketFactory(context);
            queue = Volley.newRequestQueue(context, new HurlStack(null, socketFactory.getSocketFactory()));
        }
        try {
            queue.add(request);
        }
        catch (Exception e)
        {
            Log.d("_debug",e.getMessage());
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void postRequestMulti()
    {
        SimpleMultiPartRequest request = new SimpleMultiPartRequest(method, url, SuccessListener(), ErrorListener() ){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("App-Key", AppConfig.APP_KEY);
                params.put("Api-Key", sessionManager.getApiKey());
                return params;
            }

            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                return params;
            }

        };


/*
        if(params!=null)
        {
            Iterator iterator = params.entrySet().iterator();
            while (iterator.hasNext())
            {
                Map.Entry entry = (Map.Entry) iterator.next();
                String key = (String)entry.getKey();
                String value = (String)entry.getValue();
                request.addStringParam(key,value);
            }
        }


 */

        if(!this.file.equals("") && !this.file_path.equals(""))
        {
            request.addFile(file,file_path);
        }
        request.setShouldCache(false);

        RequestQueue queue = Volley.newRequestQueue(context);
        if(AppConfig.SSL_ENABLED) {
            SocketFactory socketFactory = new SocketFactory(context);
            queue = Volley.newRequestQueue(context, new HurlStack(null, socketFactory.getSocketFactory()));
        }
        try {
            queue.add(request);
        }
        catch (Exception e)
        {
            Log.d("_debug",e.getMessage());
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void getRequest()
    {
        StringRequest request = new StringRequest(method, url, SuccessListener(), ErrorListener() ){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> params = new HashMap<String, String>();
                params.put("App-Key", AppConfig.APP_KEY);
                params.put("Api-Key", sessionManager.getApiKey());
                params.put("App-Client",AppConfig.APP_CLIENT);
                return params;
            }



            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                return params;
            }


        };

        request.setShouldCache(false);

        RequestQueue queue = Volley.newRequestQueue(context);
        if(AppConfig.SSL_ENABLED) {
            SocketFactory socketFactory = new SocketFactory(context);
            queue = Volley.newRequestQueue(context, new HurlStack(null, socketFactory.getSocketFactory()));
        }
        try {
            queue.add(request);
        }
        catch (Exception e)
        {
            Log.d("_debug",e.getMessage());
            Toast.makeText(context, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }



    public void setFile(String name, String path)
    {
        this.file = name;
        this.file_path = path;
    }


    private Response.Listener<String> SuccessListener() {
        return new Response.Listener<String>() {
            @Override
            public void onResponse(String response) {
                if(callback!=null)
                    callback.success(response);
            }
        };
    }


    private Response.ErrorListener ErrorListener() {
        return new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                //Log.e("_VolleyError",String.valueOf(error.networkResponse.statusCode));
                if (error instanceof TimeoutError || error instanceof NoConnectionError) {
                    Toast.makeText(context, context.getResources().getString(R.string.time_out), Toast.LENGTH_SHORT).show();
                    callback.error(error);
                } else if (error instanceof AuthFailureError) {
                    Toast.makeText(context, "AuthFailureError", Toast.LENGTH_SHORT).show();
                    callback.error(error);
                } else if (error instanceof ServerError) {
                    Toast.makeText(context, "ServerError", Toast.LENGTH_SHORT).show();
                    callback.error(error);
                } else if (error instanceof NetworkError) {
                    Toast.makeText(context, context.getResources().getString(R.string.network_error), Toast.LENGTH_SHORT).show();
                    callback.error(error);

                } else if (error instanceof ParseError) {
                    Toast.makeText(context, "Error", Toast.LENGTH_SHORT).show();
                    callback.error(error);
                }
                else if(error.getMessage().isEmpty()){
                    Toast.makeText(context, "Empty response", Toast.LENGTH_SHORT).show();
                    callback.error(error);
                }
                else{
                    callback.tryAgain();
                    Log.d("_debug",error.getMessage());
                }
            }
        };
    }


}