package com.techcare24.enneagram.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.techcare24.enneagram.models.MainRepository;
import com.techcare24.enneagram.models.classes.Advice;
import com.techcare24.enneagram.models.classes.Wisdom;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivityViewModel extends ViewModel {
    private MainRepository mainRepository = new MainRepository();

    public LiveData<Wisdom> getTodayWisdomById(int id) {
        return this.mainRepository.getTodayWisdomById(id);
    }

    public LiveData<Advice> getTodayAdvice(int id) {
        return this.mainRepository.getTodayAdvice(id);
    }
}
