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
import com.onesignal.OneSignalDbContract;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.techcare24.enneagram.models.classes.Wisdom;
import com.techcare24.enneagram.utils.Keys;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class WisdomDAO_Impl implements WisdomDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Wisdom> __deletionAdapterOfWisdom;
    private final EntityInsertionAdapter<Wisdom> __insertionAdapterOfWisdom;
    private final SharedSQLiteStatement __preparedStmtOfClearTable;
    private final EntityDeletionOrUpdateAdapter<Wisdom> __updateAdapterOfWisdom;

    public WisdomDAO_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfWisdom = new EntityInsertionAdapter<Wisdom>(__db) { // from class: com.techcare24.enneagram.models.dao.WisdomDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `Wisdom` (`id`,`title`) VALUES (?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, Wisdom value) {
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
            }
        };
        this.__deletionAdapterOfWisdom = new EntityDeletionOrUpdateAdapter<Wisdom>(__db) { // from class: com.techcare24.enneagram.models.dao.WisdomDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `Wisdom` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Wisdom value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
            }
        };
        this.__updateAdapterOfWisdom = new EntityDeletionOrUpdateAdapter<Wisdom>(__db) { // from class: com.techcare24.enneagram.models.dao.WisdomDAO_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `Wisdom` SET `id` = ?,`title` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Wisdom value) {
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
                if (value.getId() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindLong(3, value.getId().longValue());
                }
            }
        };
        this.__preparedStmtOfClearTable = new SharedSQLiteStatement(__db) { // from class: com.techcare24.enneagram.models.dao.WisdomDAO_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Wisdom";
            }
        };
    }

    @Override // com.techcare24.enneagram.models.dao.WisdomDAO
    public void insert(final Wisdom... wisdom) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfWisdom.insert(wisdom);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.WisdomDAO
    public void delete(final Wisdom wisdom) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfWisdom.handle(wisdom);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.WisdomDAO
    public void update(final Wisdom... wisdom) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfWisdom.handleMultiple(wisdom);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.WisdomDAO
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

    @Override // com.techcare24.enneagram.models.dao.WisdomDAO
    public LiveData<Wisdom> getWisdomById(final int id) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Wisdom where `id` = ?", 1);
        roomSQLiteQueryAcquire.bindLong(1, id);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{Keys.WISDOM}, false, new Callable<Wisdom>() { // from class: com.techcare24.enneagram.models.dao.WisdomDAO_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Wisdom call() throws Exception {
                Wisdom wisdom = null;
                String string = null;
                Cursor cursorQuery = DBUtil.query(WisdomDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE);
                    if (cursorQuery.moveToFirst()) {
                        Wisdom wisdom2 = new Wisdom();
                        wisdom2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                            string = cursorQuery.getString(columnIndexOrThrow2);
                        }
                        wisdom2.setTitle(string);
                        wisdom = wisdom2;
                    }
                    return wisdom;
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
