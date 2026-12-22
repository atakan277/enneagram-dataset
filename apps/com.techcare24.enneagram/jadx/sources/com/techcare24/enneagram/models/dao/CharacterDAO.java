package com.techcare24.enneagram.models.dao;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.Character;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface CharacterDAO {
    void clearTable();

    void delete(Character character);

    LiveData<Character> getCharacterById(Long id);

    LiveData<List<Character>> getCharactersList();

    void insert(Character... characters);

    void update(Character... characters);
}
