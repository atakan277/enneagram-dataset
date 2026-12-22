package com.techcare24.enneagram.models.dao;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.Wisdom;

/* JADX INFO: loaded from: classes2.dex */
public interface WisdomDAO {
    void clearTable();

    void delete(Wisdom wisdom);

    LiveData<Wisdom> getWisdomById(int id);

    void insert(Wisdom... wisdom);

    void update(Wisdom... wisdom);
}
