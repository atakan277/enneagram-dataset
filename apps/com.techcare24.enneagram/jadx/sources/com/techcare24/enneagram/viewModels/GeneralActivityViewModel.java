package com.techcare24.enneagram.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.techcare24.enneagram.models.MainRepository;
import com.techcare24.enneagram.models.classes.Ads;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GeneralActivityViewModel extends ViewModel {
    private LiveData<List<Ads>> ads;
    private MainRepository mainRepository = new MainRepository();

    public LiveData<List<Ads>> getAds() {
        LiveData<List<Ads>> ads = this.mainRepository.getAds();
        this.ads = ads;
        return ads;
    }
}
