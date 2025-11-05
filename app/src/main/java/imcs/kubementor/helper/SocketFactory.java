package imcs.kubementor.helper;

/**
 * Created by Arif Nurdiansah on 5/22/2019.
 */

import android.content.Context;
import android.util.Log;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

public class SocketFactory {
    public Context context;
    public SocketFactory(Context c) {
        this.context = c;
    }

    public SSLSocketFactory getSocketFactory()
    {
        CertificateFactory cf = null;
        try{
            cf = CertificateFactory.getInstance("X.509");
            InputStream caInput = context.getResources().openRawResource(R.raw.sumedangkab);
            //InputStream caInput = context.getResources().openRawResource(R.raw.mouzaindonesia_dev);
            Certificate ca;
            try{
                ca = cf.generateCertificate(caInput);
                Log.e("CERT", "ca=" + ((X509Certificate) ca).getSubjectDN());
            }
            finally {
                caInput.close();
            }
            /// note : keytool -import -alias mouzaindonesia_dev -file mouzaindonesia_dev.crt -keystore  mouza_dev.keystore -storepass Mouzaindones1a

            //InputStream key = context.getResources().openRawResource(R.raw.mouza_dev);
            //String pass = "Mouzaindones1a";

            String keyStoreType = KeyStore.getDefaultType();
            KeyStore keyStore = KeyStore.getInstance(keyStoreType);
            keyStore.load(null,null);
            //keyStore.load(key,pass.toCharArray());
            keyStore.setCertificateEntry("ca",ca);

            String tmfAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
            TrustManagerFactory tmf = TrustManagerFactory.getInstance(tmfAlgorithm);
            tmf.init(keyStore);

            HostnameVerifier hostnameVerifier = new HostnameVerifier() {
                @Override
                public boolean verify(String hostname, SSLSession sslSession) {
                    Log.d("_debug",hostname);
                    return hostname.compareTo(AppConfig.SERVER_ALIAS)==0;
                }
            };

            HttpsURLConnection.setDefaultHostnameVerifier(hostnameVerifier);
            SSLContext sslContext = null;
            sslContext = SSLContext.getInstance("TLS");

            sslContext.init(null, tmf.getTrustManagers(),null);
            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());

            SSLSocketFactory sf = sslContext.getSocketFactory();

            return sf;
        }
        catch (CertificateException e){
            e.printStackTrace();
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (KeyStoreException e) {
            e.printStackTrace();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (KeyManagementException e) {
            e.printStackTrace();
        }
        return null;
    }
}
