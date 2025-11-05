package imcs.kubementor.module.transaction.ui.main;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import java.util.List;

import imcs.kubementor.app.model.Transaksi;

public class PageViewModel extends ViewModel {

    private MutableLiveData<Integer> mIndex = new MutableLiveData<>();
    public void setIndex(int index) {
        mIndex.setValue(index);
    }

    private MutableLiveData<List<Transaksi>> list = new MutableLiveData<>();
    private LiveData<List<Transaksi>> mData = Transformations.map(list, new Function<List<Transaksi>,List<Transaksi>>() {
        @Override
        public List<Transaksi> apply(List<Transaksi> input) {
            return input;
        }
    });

    public void setData(List<Transaksi> data) {
        list.setValue(data);
    }


    public LiveData<List<Transaksi>> getData() {
        return mData;
    }

}