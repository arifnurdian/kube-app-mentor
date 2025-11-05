package imcs.kubementor.helper;
import android.content.Context;
import android.content.SharedPreferences;

/**
 * Created by Arif Nurdiansah on 4/11/2019.
 */

public class SessionManager {
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    Context context;

    int PRIVATE_MODE = 0;
    private final String PREF_NAME = "KUBE";
    private final String KEY_IS_LOGIN = "isLogin";
    public final String KEY_USER_ID = "user_id";
    public final String API_KEY = "api_key";


    public SessionManager(Context ctx)
    {
        this.context = ctx;
        sharedPreferences = context.getSharedPreferences(PREF_NAME,PRIVATE_MODE);
        editor = sharedPreferences.edit();
    }


    public void setLogin(boolean islogin, String user_id, String api_key)
    {
        editor.putBoolean(KEY_IS_LOGIN,islogin);
        editor.putString(KEY_USER_ID,user_id);
        editor.putString(API_KEY, api_key);

        editor.commit();
    }
    public boolean isLogin()
    {
        return sharedPreferences.getBoolean(KEY_IS_LOGIN,false);
    }
    public String getUserID()
    {
        return sharedPreferences.getString(KEY_USER_ID,"");
    }
    public String getApiKey()
    {
        return sharedPreferences.getString(API_KEY,"");
    }

    public void logout()
    {
        editor.clear().commit();

    }


}
