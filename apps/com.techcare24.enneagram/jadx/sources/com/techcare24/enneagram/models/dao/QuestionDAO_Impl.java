package com.techcare24.enneagram.models.dao;

import android.database.Cursor;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.techcare24.enneagram.models.classes.Question;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class QuestionDAO_Impl implements QuestionDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Question> __deletionAdapterOfQuestion;
    private final EntityInsertionAdapter<Question> __insertionAdapterOfQuestion;
    private final SharedSQLiteStatement __preparedStmtOfClearTable;
    private final EntityDeletionOrUpdateAdapter<Question> __updateAdapterOfQuestion;

    public QuestionDAO_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfQuestion = new EntityInsertionAdapter<Question>(__db) { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `Question` (`id`,`order`,`questionText`,`code`,`isActive`) VALUES (?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Question question) {
                if (question.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, question.getId().longValue());
                }
                supportSQLiteStatement.bindLong(2, question.getOrder());
                if (question.getQuestionText() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, question.getQuestionText());
                }
                supportSQLiteStatement.bindLong(4, question.getCode());
                supportSQLiteStatement.bindLong(5, question.isActive() ? 1L : 0L);
            }
        };
        this.__deletionAdapterOfQuestion = new EntityDeletionOrUpdateAdapter<Question>(__db) { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `Question` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Question value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
            }
        };
        this.__updateAdapterOfQuestion = new EntityDeletionOrUpdateAdapter<Question>(__db) { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `Question` SET `id` = ?,`order` = ?,`questionText` = ?,`code` = ?,`isActive` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Question question) {
                if (question.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, question.getId().longValue());
                }
                supportSQLiteStatement.bindLong(2, question.getOrder());
                if (question.getQuestionText() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, question.getQuestionText());
                }
                supportSQLiteStatement.bindLong(4, question.getCode());
                supportSQLiteStatement.bindLong(5, question.isActive() ? 1L : 0L);
                if (question.getId() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindLong(6, question.getId().longValue());
                }
            }
        };
        this.__preparedStmtOfClearTable = new SharedSQLiteStatement(__db) { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Question";
            }
        };
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public void insert(final Question... questions) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfQuestion.insert(questions);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public void delete(final Question questions) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfQuestion.handle(questions);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public void update(final Question... questions) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfQuestion.handleMultiple(questions);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public void clearTable() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfClearTable.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfClearTable.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public LiveData<List<Question>> getQuestionList() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Question WHERE `id` = 1 and isActive = 1 order by `order`", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Question"}, false, new Callable<List<Question>>() { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.5
            @Override // java.util.concurrent.Callable
            public List<Question> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(QuestionDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionText");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isActive");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Question question = new Question();
                        question.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        question.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        question.setQuestionText(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        question.setCode(cursorQuery.getInt(columnIndexOrThrow4));
                        question.setActive(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                        arrayList.add(question);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    @Override // com.techcare24.enneagram.models.dao.QuestionDAO
    public LiveData<List<Question>> getQuestionListByCode(final int code, final int count) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Question WHERE `code` = ? and isActive = 1 LIMIT ?", 2);
        roomSQLiteQueryAcquire.bindLong(1, code);
        roomSQLiteQueryAcquire.bindLong(2, count);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Question"}, false, new Callable<List<Question>>() { // from class: com.techcare24.enneagram.models.dao.QuestionDAO_Impl.6
            @Override // java.util.concurrent.Callable
            public List<Question> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(QuestionDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "questionText");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "code");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "isActive");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Question question = new Question();
                        question.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        question.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        question.setQuestionText(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        question.setCode(cursorQuery.getInt(columnIndexOrThrow4));
                        question.setActive(cursorQuery.getInt(columnIndexOrThrow5) != 0);
                        arrayList.add(question);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                }
            }

            protected void finalize() {
                roomSQLiteQueryAcquire.release();
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
