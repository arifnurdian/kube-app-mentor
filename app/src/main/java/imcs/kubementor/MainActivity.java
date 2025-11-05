package imcs.kubementor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.luseen.spacenavigation.SpaceItem;
import com.luseen.spacenavigation.SpaceNavigationView;
import com.luseen.spacenavigation.SpaceOnClickListener;
import com.luseen.spacenavigation.SpaceOnLongClickListener;

import imcs.kubementor.R;
import imcs.kubementor.app.model.Agenda;
import imcs.kubementor.app.model.Post;
import imcs.kubementor.app.model.Produk;
import imcs.kubementor.app.model.Summary;
import imcs.kubementor.helper.SessionManager;
import imcs.kubementor.module.agenda.AgendaDetailActivity;
import imcs.kubementor.module.home.HomeFragment;
import imcs.kubementor.module.home.adapter.AgendaAdapter;
import imcs.kubementor.module.home.adapter.PostAdapter;
import imcs.kubementor.module.home.adapter.ProdukAdapter;
import imcs.kubementor.module.home.adapter.SummaryAdapter;
import imcs.kubementor.module.notification.NotificationActivity;
import imcs.kubementor.module.post.PostDetailActivity;
import imcs.kubementor.module.produk.ProdukActivity;
import imcs.kubementor.module.produk.ProdukDetailActivity;
import imcs.kubementor.module.profile.ProfileActivity;
import imcs.kubementor.module.profile.SettingActivity;
import imcs.kubementor.module.transaction.TransactionActivity;


public class MainActivity extends AppCompatActivity implements PostAdapter.PostAdapterCallback,
        AgendaAdapter.AgendaAdapterCallback, ProdukAdapter.ProdukAdapterCallback, SummaryAdapter.SummaryAdapterCallback {

    SpaceNavigationView spaceNavigationView;
    SessionManager sessionManager;
    String content;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sessionManager = new SessionManager(getApplicationContext());
        if(!sessionManager.isLogin())
        {
            Intent login = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(login);
            finish();
        }

        setContentView(R.layout.main_activity);

        displayView(99,"");
        content = "home";

        spaceNavigationView = (SpaceNavigationView)findViewById(R.id.space);
        spaceNavigationView.initWithSaveInstanceState(savedInstanceState);
        spaceNavigationView.addSpaceItem(new SpaceItem("", R.drawable.ic_profile));
        //spaceNavigationView.addSpaceItem(new SpaceItem("", R.drawable.ic_trx));
        //spaceNavigationView.addSpaceItem(new SpaceItem("", R.drawable.ic_cs));
        spaceNavigationView.addSpaceItem(new SpaceItem("", R.drawable.ic_notif));

        spaceNavigationView.setActiveCentreButtonIconColor(getApplicationContext().getResources().getColor(R.color.white));
        spaceNavigationView.setInActiveCentreButtonIconColor(getApplicationContext().getResources().getColor(R.color.white));

        //spaceNavigationView.setActiveSpaceItemColor(getApplicationContext().getResources().getColor(R.color.gray));

        spaceNavigationView.setSpaceOnClickListener(new SpaceOnClickListener() {
            @Override
            public void onCentreButtonClick() {
                //Toast.makeText(MainActivity.this,"onCentreButtonClick", Toast.LENGTH_SHORT).show();
                displayView(99,"");
                //spaceNavigationView.setActiveSpaceItemColor(getApplicationContext().getResources().getColor(R.color.gray));
            }

            @Override
            public void onItemClick(int itemIndex, String itemName) {
                //Toast.makeText(MainActivity.this, itemIndex + " " + itemName, Toast.LENGTH_SHORT).show();
                displayView(itemIndex,"");
                //spaceNavigationView.setActiveSpaceItemColor(getApplicationContext().getResources().getColor(R.color.colorPrimary));
            }

            @Override
            public void onItemReselected(int itemIndex, String itemName) {
                //Toast.makeText(MainActivity.this, itemIndex + " " + itemName, Toast.LENGTH_SHORT).show();
                displayView(itemIndex,"");
            }
        });


        spaceNavigationView.setSpaceOnLongClickListener(new SpaceOnLongClickListener() {
            @Override
            public void onCentreButtonLongClick() {
                //Toast.makeText(MainActivity.this,"onCentreButtonLongClick", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onItemLongClick(int itemIndex, String itemName) {
                //Toast.makeText(MainActivity.this, itemIndex + " " + itemName, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        spaceNavigationView.onSaveInstanceState(outState);
    }


    private void displayView(int pos,String param) {
        Fragment fragment = null;
        Bundle bundle = new Bundle();

        String selected = "";

        switch (pos)
        {
            case  99 :
                fragment = new HomeFragment();
                selected = "home";
                fragment.setArguments(bundle);
                break;

            case  0 :
                //fragment = new ProfileFragment();
                //selected = "profile";
                //fragment.setArguments(bundle);
                Intent setting = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(setting);
                break;

            case  1 :
                //fragment = new NotificationFragment();
                //selected="notification";
                //fragment.setArguments(bundle);
                Intent notif = new Intent(MainActivity.this, NotificationActivity.class);
                startActivity(notif);
                break;



        }

        if(fragment!=null && selected!=content)
        {
            content = selected;
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            try {
                ft.replace(R.id.content, fragment);
                ft.commit();
            }
            catch (Exception e)
            {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void onPostItemClick(Post post) {
        Intent detail = new Intent(MainActivity.this, PostDetailActivity.class);
        detail.putExtra("picture",post.getPicture());
        detail.putExtra("title",post.getTitle());
        detail.putExtra("icon",post.getIcon_url());
        detail.putExtra("tanggal",post.getPost_date());
        detail.putExtra("author",post.getAuthor());
        detail.putExtra("content",post.getContent());
        detail.putExtra("url",post.getUrl());

        startActivity(detail);
    }

    @Override
    public void onPostItemShare(Post post) {
        String url = post.getUrl();
        String msg = post.getTitle() + " \n \n"+ url;
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_SEND);
        intent.putExtra(Intent.EXTRA_TEXT,msg);
        intent.setType("text/plain");

        Intent share = Intent.createChooser(intent,null);
        startActivity(share);
    }

    @Override
    public void onAgendaItemClick(Agenda agenda) {

        Intent detail = new Intent(MainActivity.this, AgendaDetailActivity.class);
        detail.putExtra("nama",agenda.getName());
        detail.putExtra("banner",agenda.getBanner());
        detail.putExtra("logo",agenda.getLogo_penyelenggara());
        detail.putExtra("penyelenggara",agenda.getPenyelenggara());
        detail.putExtra("tanggal",agenda.getTanggal());
        detail.putExtra("deskripsi",agenda.getDescription());
        detail.putExtra("alamat",agenda.getAlamat());
        detail.putExtra("status",agenda.getStatus());
        detail.putExtra("lat",agenda.getLat());
        detail.putExtra("lng",agenda.getLng());
        detail.putExtra("url",agenda.getUrl());

        startActivity(detail);
    }

    @Override
    public void onBackPressed() {
        if(content.equals("home")) {
            super.onBackPressed();
        }
        else{
            displayView(99,"");
        }
    }

    @Override
    public void onProdukItemClick(Produk produk) {
        Intent intent = new Intent(MainActivity.this, ProdukDetailActivity.class);
        intent.putExtra("id_produk",produk.getId_produk());
        intent.putExtra("nama_produk",produk.getNama_produk());
        intent.putExtra("deskripsi",produk.getDeskripsi());
        intent.putExtra("harga",produk.getHarga());
        intent.putExtra("stock",produk.getStock());
        intent.putExtra("kategori",produk.getKategori());
        intent.putExtra("whatsapp",produk.getWhatsapp());
        intent.putExtra("shopee",produk.getShopee());
        intent.putExtra("bukalapak",produk.getBukalapak());
        intent.putExtra("tokopedia",produk.getTokopedia());
        intent.putExtra("url",produk.getUrl());
        intent.putStringArrayListExtra("foto_produk",produk.getFoto_produk());
        intent.putStringArrayListExtra("file_foto",produk.getFile_foto());
        startActivity(intent);
    }

    @Override
    public void onSummaryClick(Summary summary) {
        if(summary.getType().equals("produk")){
            Intent intent = new Intent(MainActivity.this, ProdukActivity.class);
            startActivity(intent);
        }
        else{
            Intent intent = new Intent(MainActivity.this, TransactionActivity.class);
            startActivity(intent);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(!sessionManager.isLogin())
        {
            Intent login = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(login);
            finish();
        }
    }
}
