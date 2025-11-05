package imcs.kubementor.app.config;

/**
 * Created by Arif Nurdiansah on 4/11/2019.
 */

public class AppConfig {
    // Database configs
    public static String DATABASE_NAME = "db_kube";
    public static int DATABASE_VERSION = 1;
    public static String APP_KEY = "rYE5VPZt2LHlBVFGjFJN6RLwN2o4dfJpyATE8qYrYE5VPZt2LHldfdfdBVFGjFJNVrYE5VPZt2LHlBVFGjFJNkLlbxYg3UOUg1xrYE5VPZt2LHlBVFGjFJNrYE5VPZtfdfsd2LHlBVFGrYE5VPZt2LHlBVFGjFJNmbtZsIRrYE5VPZt2LHlBVFGjFJNAFdY";

    //public static String SERVER_URL = "http://119.235.16.116:84/";
    public static String SERVER_URL = "https://kube.sumedangkab.go.id";
    public static String SERVER_ALIAS = "kube.sumedangkab.go.id";
    public static boolean SSL_ENABLED = true;

    public static String APP_CLIENT = "KUBE_MENTOR";

    public static String URL_TEST_API = SERVER_URL + "/api/test/test";


    // Auth
    public static String URL_LOGIN = SERVER_URL + "/api/v1/user/login";
    public static String URL_LOGOUT = SERVER_URL + "/api/v1/user/logout";
    public static String URL_REGISTER = SERVER_URL + "/api/v1/user/register";
    public static String URL_SOCIAL_LOGIN = SERVER_URL + "/api/v1/user/social_login";

    // User
    public static String URL_SET_PASSWORD = SERVER_URL + "/api/v1/user/set-password";
    public static String URL_CHANGE_PASSWORD = SERVER_URL + "/api/v1/user/change-password";
    public static String URL_UPDATE_PROFILE = SERVER_URL + "/api/v1/user/update-profile";

    public static String URL_FORGET_PWD = SERVER_URL + "/password/reset";

    public static String URL_REFRESH_TOKEN = SERVER_URL + "/api/v1/user/refresh-token";
    public static String URL_GET_NOTIFICATION = SERVER_URL + "/api/v1/user/get-notification";
    public static String URL_GET_PENGUMUMAN= SERVER_URL + "/api/v1/user/get-pengumuman";

    // dashboard
    public static String URL_DASHBOARD = SERVER_URL + "/api/v1/general/dashboard";

    // konsultasi
    public static String URL_KONSULTASI_DETAIL= SERVER_URL + "/api/v1/konsultasi/detail";
    public static String URL_KONSULTASI_KIRIM= SERVER_URL + "/api/v1/konsultasi/kirim";
    public static String URL_KONSULTASI_LIST= SERVER_URL + "/api/v1/konsultasi/list";

    // bantuan
    public static String URL_BANTUAN_DETAIL= SERVER_URL + "/api/v1/bantuan/detail";
    public static String URL_BANTUAN_LIST= SERVER_URL + "/api/v1/bantuan/list";

    // agenda
    public static String URL_AGENDA_DETAIL= SERVER_URL + "/api/v1/agenda/detail";
    public static String URL_AGENDA_LIST= SERVER_URL + "/api/v1/agenda/list";

    // post
    public static String URL_POST_DETAIL= SERVER_URL + "/api/v1/post/detail";
    public static String URL_POST_LIST= SERVER_URL + "/api/v1/post/list";
    public static String URL_POST_ADD= SERVER_URL + "/api/v1/post/add";
    public static String URL_POST_EDIT= SERVER_URL + "/api/v1/post/edit";
    public static String URL_POST_DELETE= SERVER_URL + "/api/v1/post/delete";
    public static String URL_POST_CATEGORY= SERVER_URL + "/api/v1/post/category";

    // laporan
    public static String URL_LAPORAN_DETAIL= SERVER_URL + "/api/v1/laporan/detail";
    public static String URL_LAPORAN_LIST= SERVER_URL + "/api/v1/laporan/list";
    public static String URL_LAPORAN_ADD= SERVER_URL + "/api/v1/laporan/add";

    // transaksi
    public static String URL_TRANSAKSI_SUMMARY= SERVER_URL + "/api/v1/transaksi/summary";
    public static String URL_TRANSAKSI_LIST= SERVER_URL + "/api/v1/transaksi/list";
    public static String URL_TRANSAKSI_AKUN= SERVER_URL + "/api/v1/transaksi/akun";
    public static String URL_TRANSAKSI_ADD= SERVER_URL + "/api/v1/transaksi/add";
    public static String URL_TRANSAKSI_EDIT= SERVER_URL + "/api/v1/transaksi/edit";
    public static String URL_TRANSAKSI_DELETE= SERVER_URL + "/api/v1/transaksi/delete";

    // produk
    public static String URL_PRODUK_LIST= SERVER_URL + "/api/v1/produk/list";
    public static String URL_PRODUK_KATEGORI= SERVER_URL + "/api/v1/produk/kategori";
    public static String URL_PRODUK_ADD= SERVER_URL + "/api/v1/produk/add";
    public static String URL_PRODUK_EDIT= SERVER_URL + "/api/v1/produk/edit";
    public static String URL_PRODUK_DELETE= SERVER_URL + "/api/v1/produk/delete";

    // kelompok
    public static String URL_KELOMPOK_DETAIL= SERVER_URL + "/api/v1/kelompok/detail";
    public static String URL_KELOMPOK_LIST= SERVER_URL + "/api/v1/kelompok/list";
    public static String URL_KELOMPOK_KATEGORI= SERVER_URL + "/api/v1/kelompok/kategori";


    // chek for update
    public static String URL_CHECK_FOR_UPDATE= SERVER_URL + "/api/v1/app/check-for-update";

    // global topic to receive app wide push notifications
    public static final String TOPIC_GLOBAL = "global";

    // broadcast receiver intent filters
    public static final String REGISTRATION_COMPLETE = "registrationComplete";
    public static final String PUSH_NOTIFICATION = "pushNotification";

    // id to handle the notification in the notification tray
    public static final int NOTIFICATION_ID = 50;
    public static final int NOTIFICATION_ID_BIG_IMAGE = 51;

    public static final String SHARED_PREF = "ah_firebase";

    public static final String ENCRYPT_KEY = "813F5328887559DE";
    public static final String ENCRYPT_IV = "442DEC661DAB7C47";


}
