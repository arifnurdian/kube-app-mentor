package imcs.kubementor.module.konsultasi;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import imcs.kubementor.R;
import imcs.kubementor.app.config.Globalvar;
import imcs.kubementor.app.model.Sorting;
import imcs.kubementor.module.konsultasi.adapter.SortingAdapter;

public class SortActivity extends AppCompatActivity implements SortingAdapter.SortingAdapterCallback {

    SortingAdapter sortingAdapter;
    ListView lvSorting;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.konsultasi_sort_activity);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Urutkan");

        lvSorting = findViewById(R.id.lvSorting);

        loadData();
    }

    private void loadData() {
        List<Sorting> sortingList = new ArrayList<>();

        Map<String,String> sorting_cof = Globalvar.SortingKonsultasi();
        for(String sort : sorting_cof.keySet())
        {
            String sort_desc = sorting_cof.get(sort);
            Sorting sorting = new Sorting(sort,sort_desc);
            sortingList.add(sorting);
        }

        sortingAdapter = new SortingAdapter(this,sortingList);
        try {
            lvSorting.setAdapter(sortingAdapter);
        }
        catch (Exception e)
        {
            Log.d("_debug",e.getMessage());
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return super.onSupportNavigateUp();
    }

    @Override
    public void onSelectSort(Sorting sorting) {
        Intent data = new Intent();
        data.putExtra("sort",sorting.getSort());
        setResult(RESULT_OK,data);
        finish();
    }
}
