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
import com.techcare24.enneagram.models.classes.MBTICharacter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class MBTICharacterDAO_Impl implements MBTICharacterDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<MBTICharacter> __deletionAdapterOfMBTICharacter;
    private final EntityInsertionAdapter<MBTICharacter> __insertionAdapterOfMBTICharacter;
    private final SharedSQLiteStatement __preparedStmtOfClearTable;
    private final EntityDeletionOrUpdateAdapter<MBTICharacter> __updateAdapterOfMBTICharacter;

    public MBTICharacterDAO_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMBTICharacter = new EntityInsertionAdapter<MBTICharacter>(__db) { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `MBTICharacter` (`charCode`,`order`,`charName`,`description`,`overview`,`relationship`,`parent`,`friend`,`strengths`,`weaknesses`,`atWork`,`bestJobs`,`inventors`,`beStronger  `,`expectedProblems`,`advices`,`imageUrl`,`partner`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, MBTICharacter value) {
                if (value.getCharCode() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getCharCode());
                }
                stmt.bindLong(2, value.getOrder());
                if (value.getCharName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getCharName());
                }
                if (value.getDescription() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getDescription());
                }
                if (value.getOverview() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getOverview());
                }
                if (value.getRelationship() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getRelationship());
                }
                if (value.getParent() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getParent());
                }
                if (value.getFriend() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getFriend());
                }
                if (value.getStrengths() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getStrengths());
                }
                if (value.getWeaknesses() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getWeaknesses());
                }
                if (value.getAtWork() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getAtWork());
                }
                if (value.getBestJobs() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getBestJobs());
                }
                if (value.getInventors() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getInventors());
                }
                if (value.getBeStronger() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getBeStronger());
                }
                if (value.getExpectedProblems() == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.getExpectedProblems());
                }
                if (value.getAdvices() == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.getAdvices());
                }
                if (value.getImageUrl() == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.getImageUrl());
                }
                if (value.getPartner() == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.getPartner());
                }
            }
        };
        this.__deletionAdapterOfMBTICharacter = new EntityDeletionOrUpdateAdapter<MBTICharacter>(__db) { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `MBTICharacter` WHERE `charCode` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, MBTICharacter value) {
                if (value.getCharCode() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getCharCode());
                }
            }
        };
        this.__updateAdapterOfMBTICharacter = new EntityDeletionOrUpdateAdapter<MBTICharacter>(__db) { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `MBTICharacter` SET `charCode` = ?,`order` = ?,`charName` = ?,`description` = ?,`overview` = ?,`relationship` = ?,`parent` = ?,`friend` = ?,`strengths` = ?,`weaknesses` = ?,`atWork` = ?,`bestJobs` = ?,`inventors` = ?,`beStronger  ` = ?,`expectedProblems` = ?,`advices` = ?,`imageUrl` = ?,`partner` = ? WHERE `charCode` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, MBTICharacter value) {
                if (value.getCharCode() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindString(1, value.getCharCode());
                }
                stmt.bindLong(2, value.getOrder());
                if (value.getCharName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getCharName());
                }
                if (value.getDescription() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getDescription());
                }
                if (value.getOverview() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getOverview());
                }
                if (value.getRelationship() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getRelationship());
                }
                if (value.getParent() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getParent());
                }
                if (value.getFriend() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getFriend());
                }
                if (value.getStrengths() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getStrengths());
                }
                if (value.getWeaknesses() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getWeaknesses());
                }
                if (value.getAtWork() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getAtWork());
                }
                if (value.getBestJobs() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getBestJobs());
                }
                if (value.getInventors() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getInventors());
                }
                if (value.getBeStronger() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getBeStronger());
                }
                if (value.getExpectedProblems() == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindString(15, value.getExpectedProblems());
                }
                if (value.getAdvices() == null) {
                    stmt.bindNull(16);
                } else {
                    stmt.bindString(16, value.getAdvices());
                }
                if (value.getImageUrl() == null) {
                    stmt.bindNull(17);
                } else {
                    stmt.bindString(17, value.getImageUrl());
                }
                if (value.getPartner() == null) {
                    stmt.bindNull(18);
                } else {
                    stmt.bindString(18, value.getPartner());
                }
                if (value.getCharCode() == null) {
                    stmt.bindNull(19);
                } else {
                    stmt.bindString(19, value.getCharCode());
                }
            }
        };
        this.__preparedStmtOfClearTable = new SharedSQLiteStatement(__db) { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM MBTICharacter";
            }
        };
    }

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
    public void insert(final MBTICharacter... characters) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfMBTICharacter.insert(characters);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
    public void delete(final MBTICharacter character) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfMBTICharacter.handle(character);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
    public void update(final MBTICharacter... characters) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfMBTICharacter.handleMultiple(characters);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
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

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
    public LiveData<List<MBTICharacter>> getCharactersList() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from MBTICharacter order by `order`", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"MBTICharacter"}, false, new Callable<List<MBTICharacter>>() { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.5
            @Override // java.util.concurrent.Callable
            public List<MBTICharacter> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(MBTICharacterDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charCode");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charName");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "overview");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relationship");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "parent");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "friend");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "strengths");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "weaknesses");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "atWork");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bestJobs");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "inventors");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "beStronger  ");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expectedProblems");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advices");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrl");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "partner");
                    int i = columnIndexOrThrow14;
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        MBTICharacter mBTICharacter = new MBTICharacter();
                        mBTICharacter.setCharCode(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                        mBTICharacter.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        mBTICharacter.setCharName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        mBTICharacter.setDescription(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        mBTICharacter.setOverview(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        mBTICharacter.setRelationship(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        mBTICharacter.setParent(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        mBTICharacter.setFriend(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        mBTICharacter.setStrengths(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                        mBTICharacter.setWeaknesses(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                        mBTICharacter.setAtWork(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                        mBTICharacter.setBestJobs(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                        mBTICharacter.setInventors(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                        int i2 = i;
                        mBTICharacter.setBeStronger(cursorQuery.isNull(i2) ? null : cursorQuery.getString(i2));
                        int i3 = columnIndexOrThrow15;
                        mBTICharacter.setExpectedProblems(cursorQuery.isNull(i3) ? null : cursorQuery.getString(i3));
                        columnIndexOrThrow16 = columnIndexOrThrow16;
                        mBTICharacter.setAdvices(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                        columnIndexOrThrow17 = columnIndexOrThrow17;
                        mBTICharacter.setImageUrl(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                        columnIndexOrThrow18 = columnIndexOrThrow18;
                        mBTICharacter.setPartner(cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18));
                        arrayList.add(mBTICharacter);
                        columnIndexOrThrow15 = i3;
                        i = i2;
                        columnIndexOrThrow = columnIndexOrThrow;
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

    @Override // com.techcare24.enneagram.models.dao.MBTICharacterDAO
    public LiveData<MBTICharacter> getCharacterById(final String charCode) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from MBTICharacter where charCode = ? ", 1);
        if (charCode == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, charCode);
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"MBTICharacter"}, false, new Callable<MBTICharacter>() { // from class: com.techcare24.enneagram.models.dao.MBTICharacterDAO_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MBTICharacter call() throws Exception {
                MBTICharacter mBTICharacter;
                Cursor cursorQuery = DBUtil.query(MBTICharacterDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charCode");
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charName");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "overview");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relationship");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "parent");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "friend");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "strengths");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "weaknesses");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "atWork");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bestJobs");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "inventors");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "beStronger  ");
                    int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expectedProblems");
                    int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advices");
                    int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrl");
                    int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "partner");
                    if (cursorQuery.moveToFirst()) {
                        MBTICharacter mBTICharacter2 = new MBTICharacter();
                        mBTICharacter2.setCharCode(cursorQuery.isNull(columnIndexOrThrow) ? null : cursorQuery.getString(columnIndexOrThrow));
                        mBTICharacter2.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        mBTICharacter2.setCharName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        mBTICharacter2.setDescription(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        mBTICharacter2.setOverview(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        mBTICharacter2.setRelationship(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        mBTICharacter2.setParent(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        mBTICharacter2.setFriend(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        mBTICharacter2.setStrengths(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                        mBTICharacter2.setWeaknesses(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                        mBTICharacter2.setAtWork(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                        mBTICharacter2.setBestJobs(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                        mBTICharacter2.setInventors(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                        mBTICharacter2.setBeStronger(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14));
                        mBTICharacter2.setExpectedProblems(cursorQuery.isNull(columnIndexOrThrow15) ? null : cursorQuery.getString(columnIndexOrThrow15));
                        mBTICharacter2.setAdvices(cursorQuery.isNull(columnIndexOrThrow16) ? null : cursorQuery.getString(columnIndexOrThrow16));
                        mBTICharacter2.setImageUrl(cursorQuery.isNull(columnIndexOrThrow17) ? null : cursorQuery.getString(columnIndexOrThrow17));
                        mBTICharacter2.setPartner(cursorQuery.isNull(columnIndexOrThrow18) ? null : cursorQuery.getString(columnIndexOrThrow18));
                        mBTICharacter = mBTICharacter2;
                    } else {
                        mBTICharacter = null;
                    }
                    return mBTICharacter;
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
