package com.techcare24.enneagram.models.dao;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.MBTICharacter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface MBTICharacterDAO {
    void clearTable();

    void delete(MBTICharacter character);

    LiveData<MBTICharacter> getCharacterById(String charCode);

    LiveData<List<MBTICharacter>> getCharactersList();

    void insert(MBTICharacter... characters);

    void update(MBTICharacter... characters);
}
