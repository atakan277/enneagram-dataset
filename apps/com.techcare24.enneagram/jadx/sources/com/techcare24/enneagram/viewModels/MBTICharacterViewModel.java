package com.techcare24.enneagram.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.techcare24.enneagram.models.MainRepository;
import com.techcare24.enneagram.models.classes.MBTICharacter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MBTICharacterViewModel extends ViewModel {
    private MainRepository mainRepository = new MainRepository();

    public LiveData<List<MBTICharacter>> getAllCharacters() {
        return this.mainRepository.getAllCharacters();
    }

    public LiveData<MBTICharacter> getCharacterByCode(String code) {
        return this.mainRepository.getMBTICharacterByCode(code);
    }
}
