package com.example.a07barralateral.ui.airplane;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class AirplaneModeViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public AirplaneModeViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is Airplane Mode fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}
