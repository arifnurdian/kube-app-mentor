package imcs.kubementor.module.agenda.ui.main;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;

import java.util.List;

import imcs.kubementor.app.model.Agenda;

public class PageViewModel extends ViewModel {


    private MutableLiveData<List<Agenda>> list = new MutableLiveData<>();

    private LiveData<List<Agenda>> mData = Transformations.map(list, new Function<List<Agenda>,List<Agenda>>() {
        @Override
        public List<Agenda> apply(List<Agenda> input) {
            return input;
        }
    });


    public void setData(List<Agenda> data) {
        list.setValue(data);
    }


    public LiveData<List<Agenda>> getData() {
        return mData;
    }
}