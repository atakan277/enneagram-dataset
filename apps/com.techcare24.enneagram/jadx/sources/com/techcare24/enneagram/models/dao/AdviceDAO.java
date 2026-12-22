package com.techcare24.enneagram.models.dao;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.Advice;

/* JADX INFO: loaded from: classes2.dex */
public interface AdviceDAO {
    void clearTable();

    void delete(Advice advice);

    LiveData<Advice> getTodayAdvice(int id);

    void insert(Advice... advice);

    void update(Advice... advice);
}
