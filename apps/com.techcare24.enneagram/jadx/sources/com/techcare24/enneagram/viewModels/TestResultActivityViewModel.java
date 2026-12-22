package com.techcare24.enneagram.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.techcare24.enneagram.models.MainRepository;
import com.techcare24.enneagram.models.classes.Character;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TestResultActivityViewModel extends ViewModel {
    private MainRepository mainRepository = new MainRepository();

    public LiveData<List<Character>> getAllCharacters() {
        return this.mainRepository.getAllCharacter();
    }
}
