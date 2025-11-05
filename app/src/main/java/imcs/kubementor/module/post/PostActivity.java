package imcs.kubementor.module.post;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.error.VolleyError;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.AppConfig;
import imcs.kubementor.app.model.Post;
import imcs.kubementor.module.post.adapter.PostAdapter;
import imcs.kubementor.service.WebService;
import imcs.kubementor.service.WebServiceCallback;

public class PostActivity extends AppCompatActivity implements PostAdapter.PostAdapterCallback {

    RecyclerView rvPost;
    List<Post> list;
    PostAdapter postAdapter;
    LinearLayout NoData;

    SearchView searchView;

    final int REQ_SORT = 101;
    final int REQ_ADD = 102;
    final int REQ_DETAIL = 103;
    String sort;

    Boolean is_loading, load_more=false;
    int page_num;

    SwipeRefreshLayout swipeRefreshLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rvPost = findViewById(R.id.rvPost);
        NoData = findViewById(R.id.no_data);

        sort = "DESC";
        reload();

        rvPost.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                LinearLayoutManager layoutManager = (LinearLayoutManager)recyclerView.getLayoutManager();
                if(is_loading==false && load_more==true)
                {
                    Log.d("_debug","post:"+layoutManager.findLastCompletelyVisibleItemPosition());
                    Log.d("_debug","size:"+list.size());
                    if(layoutManager!=null && layoutManager.findLastCompletelyVisibleItemPosition() == list.size() - 1)
                    {

                        page_num++;
                        loadData();

                    }
                }
            }
        });

        FloatingActionButton btnAdd = findViewById(R.id.btnAdd);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PostActivity.this, PostAddActivity.class);
                startActivityForResult(intent,REQ_ADD);
            }
        });

        swipeRefreshLayout = findViewById(R.id.refresh);
        swipeRefreshLayout.setColorSchemeColors(getResources().getColor(R.color.colorPrimary));
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                reload();
                swipeRefreshLayout.setRefreshing(false);
            }
        });
    }

    private void reload()
    {
        page_num = 1;

        list = new ArrayList<>();
        postAdapter = new PostAdapter(PostActivity.this,list);
        rvPost.setLayoutManager(new GridLayoutManager(PostActivity.this,1));
        rvPost.setAdapter(postAdapter);

        loadData();
    }

    private void loadData() {


        is_loading = true;

        //final ProgressDialog progressDialog = new ProgressDialog();
        //progressDialog.show(getSupportFragmentManager(),"");

        final Map<String,String> params = new HashMap<String, String>();
        params.put("sort",sort);
        params.put("page_num",String.valueOf(page_num));


        WebServiceCallback webServiceCallback = new WebServiceCallback() {
            @Override
            public void success(String response) {
                //progressDialog.dismiss();
                //Log.d("_debug","response: "+response);
                is_loading = false;
                try {
                    JSONObject jsonObject = new JSONObject(response);

                    Boolean error = jsonObject.getBoolean("error");
                    if(!error){
                        load_more = jsonObject.getBoolean("load_more");
                        JSONArray data= jsonObject.getJSONArray("data");
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject row = data.getJSONObject(i);
                            list.add(new Post(
                                    row.getString("post_id"),
                                    row.getString("title"),
                                    row.getString("post_date"),
                                    row.getString("content"),
                                    row.getString("author_picture"),
                                    row.getString("full_name"),
                                    row.getString("post_picture"),
                                    row.getString("link_post"),
                                    row.getString("category_name"),
                                    row.getString("picture"),
                                    row.getString("post_status")
                            ));
                        }


                        postAdapter.notifyDataSetChanged();



                        if(postAdapter.getItemCount()>0)
                        {
                            NoData.setVisibility(View.GONE);
                        }
                        else {
                            NoData.setVisibility(View.VISIBLE);
                        }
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
                //progressDialog.dismiss();
                is_loading = false;
                Log.d("_debug","Error:"+error.toString());

            }

            @Override
            public void tryAgain() {
                is_loading= false;
                //progressDialog.dismiss();

            }

            @Override
            public void onCancel() {
                is_loading= false;
                //progressDialog.dismiss();
            }
        };

        WebService webService = new WebService(this, webServiceCallback, AppConfig.URL_POST_LIST, Request.Method.POST,params);
        webService.sendRequest();


    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onPostItemClick(Post post) {
        Intent detail = new Intent(PostActivity.this, PostDetailActivity.class);
        detail.putExtra("picture",post.getPicture());
        detail.putExtra("title",post.getTitle());
        detail.putExtra("icon",post.getIcon_url());
        detail.putExtra("tanggal",post.getPost_date());
        detail.putExtra("author",post.getAuthor());
        detail.putExtra("content",post.getContent());
        detail.putExtra("url",post.getUrl());
        detail.putExtra("kategori",post.getCategory());
        detail.putExtra("old_picture",post.getFile_picture());
        detail.putExtra("post_status",post.getPost_status());
        detail.putExtra("post_id",post.getId());
        startActivityForResult(detail,REQ_DETAIL);
    }

    @Override
    public void onSharePost(Post post) {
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
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.post_menu,menu);
        try {
            SearchManager searchManager = (SearchManager) getSystemService(Context.SEARCH_SERVICE);
            searchView = (SearchView) menu.findItem(R.id.action_search).getActionView();
            searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
            searchView.setMaxWidth(Integer.MAX_VALUE);
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    postAdapter.search(query);
                    if (postAdapter.getItemCount() > 0) {
                        NoData.setVisibility(View.GONE);
                    } else {
                        NoData.setVisibility(View.VISIBLE);
                    }
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String query) {
                    postAdapter.search(query);
                    if (postAdapter.getItemCount() > 0) {
                        NoData.setVisibility(View.GONE);
                    } else {
                        NoData.setVisibility(View.VISIBLE);
                    }
                    return true;
                }
            });
        }
        catch (Exception e)
        {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if(id==R.id.action_sort)
        {
            Intent sort = new Intent(PostActivity.this, SortActivity.class);
            startActivityForResult(sort,REQ_SORT);
        }

        return super.onOptionsItemSelected(item);
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode==REQ_SORT && resultCode==RESULT_OK)
        {
            sort = data.getStringExtra("sort");
            reload();
        }
        if((requestCode==REQ_ADD || requestCode==REQ_DETAIL) && resultCode==RESULT_OK)
        {
            reload();
        }

    }
}
