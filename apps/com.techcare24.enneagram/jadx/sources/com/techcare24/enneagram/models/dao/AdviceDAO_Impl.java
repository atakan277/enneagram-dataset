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
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.techcare24.enneagram.models.classes.Advice;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class AdviceDAO_Impl implements AdviceDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Advice> __deletionAdapterOfAdvice;
    private final EntityInsertionAdapter<Advice> __insertionAdapterOfAdvice;
    private final SharedSQLiteStatement __preparedStmtOfClearTable;
    private final EntityDeletionOrUpdateAdapter<Advice> __updateAdapterOfAdvice;

    public AdviceDAO_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfAdvice = new EntityInsertionAdapter<Advice>(__db) { // from class: com.techcare24.enneagram.models.dao.AdviceDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `Advice` (`id`,`title`,`content`) VALUES (?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, Advice value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
                if (value.getTitle() == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.getTitle());
                }
                if (value.getContent() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getContent());
                }
            }
        };
        this.__deletionAdapterOfAdvice = new EntityDeletionOrUpdateAdapter<Advice>(__db) { // from class: com.techcare24.enneagram.models.dao.AdviceDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `Advice` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Advice value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
            }
        };
        this.__updateAdapterOfAdvice = new EntityDeletionOrUpdateAdapter<Advice>(__db) { // from class: com.techcare24.enneagram.models.dao.AdviceDAO_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `Advice` SET `id` = ?,`title` = ?,`content` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Advice value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
                if (value.getTitle() == null) {
                    stmt.bindNull(2);
                } else {
                    stmt.bindString(2, value.getTitle());
                }
                if (value.getContent() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getContent());
                }
                if (value.getId() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindLong(4, value.getId().longValue());
                }
            }
        };
        this.__preparedStmtOfClearTable = new SharedSQLiteStatement(__db) { // from class: com.techcare24.enneagram.models.dao.AdviceDAO_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Advice";
            }
        };
    }

    @Override // com.techcare24.enneagram.models.dao.AdviceDAO
    public void insert(final Advice... advice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAdvice.insert(advice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.AdviceDAO
    public void delete(final Advice advice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfAdvice.handle(advice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.AdviceDAO
    public void update(final Advice... advice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfAdvice.handleMultiple(advice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.AdviceDAO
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

    @Override // com.techcare24.enneagram.models.dao.AdviceDAO
    public LiveData<Advice> getTodayAdvice(final int id) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Advice where `id` = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, id);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Advice"}, false, new Callable<Advice>() { // from class: com.techcare24.enneagram.models.dao.AdviceDAO_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Advice call() throws Exception {
                Advice advice = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(AdviceDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE);
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, FirebaseAnalytics.Param.CONTENT);
                    if (cursorQuery.moveToFirst()) {
                        Advice advice2 = new Advice();
                        advice2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        advice2.setTitle(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                        if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                            string = cursorQuery.getString(columnIndexOrThrow3);
                        }
                        advice2.setContent(string);
                        advice = advice2;
                    }
                    return advice;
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
