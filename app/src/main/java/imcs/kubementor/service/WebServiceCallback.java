package imcs.kubementor.service;


import com.android.volley.error.VolleyError;

;

public interface WebServiceCallback {
    public void success(String response);
    public void error(VolleyError error);
    public void tryAgain();
    public void onCancel();
}
