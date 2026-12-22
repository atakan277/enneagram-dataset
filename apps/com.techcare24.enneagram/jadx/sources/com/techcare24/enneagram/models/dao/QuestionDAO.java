package com.techcare24.enneagram.models.dao;

import androidx.lifecycle.LiveData;
import com.techcare24.enneagram.models.classes.Question;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface QuestionDAO {
    void clearTable();

    void delete(Question questions);

    LiveData<List<Question>> getQuestionList();

    LiveData<List<Question>> getQuestionListByCode(int code, int count);

    void insert(Question... questions);

    void update(Question... questions);
}
