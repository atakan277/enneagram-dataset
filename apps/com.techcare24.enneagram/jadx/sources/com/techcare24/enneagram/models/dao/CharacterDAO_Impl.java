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
import com.techcare24.enneagram.models.classes.Character;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class CharacterDAO_Impl implements CharacterDAO {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Character> __deletionAdapterOfCharacter;
    private final EntityInsertionAdapter<Character> __insertionAdapterOfCharacter;
    private final SharedSQLiteStatement __preparedStmtOfClearTable;
    private final EntityDeletionOrUpdateAdapter<Character> __updateAdapterOfCharacter;

    public CharacterDAO_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfCharacter = new EntityInsertionAdapter<Character>(__db) { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `Character` (`id`,`order`,`charName`,`shortDescription`,`description`,`strengths`,`weaknesses`,`thinking`,`feeling`,`behavior`,`mbtiType`,`atWork`,`advice`,`imageUrl`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement stmt, Character value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
                stmt.bindLong(2, value.getOrder());
                if (value.getCharName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getCharName());
                }
                if (value.getShortDescription() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getShortDescription());
                }
                if (value.getDescription() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getDescription());
                }
                if (value.getStrengths() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getStrengths());
                }
                if (value.getWeaknesses() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getWeaknesses());
                }
                if (value.getThinking() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getThinking());
                }
                if (value.getFeeling() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getFeeling());
                }
                if (value.getBehavior() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getBehavior());
                }
                if (value.getMbtiType() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getMbtiType());
                }
                if (value.getAtWork() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getAtWork());
                }
                if (value.getAdvice() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getAdvice());
                }
                if (value.getImageUrl() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getImageUrl());
                }
            }
        };
        this.__deletionAdapterOfCharacter = new EntityDeletionOrUpdateAdapter<Character>(__db) { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `Character` WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Character value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
            }
        };
        this.__updateAdapterOfCharacter = new EntityDeletionOrUpdateAdapter<Character>(__db) { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `Character` SET `id` = ?,`order` = ?,`charName` = ?,`shortDescription` = ?,`description` = ?,`strengths` = ?,`weaknesses` = ?,`thinking` = ?,`feeling` = ?,`behavior` = ?,`mbtiType` = ?,`atWork` = ?,`advice` = ?,`imageUrl` = ? WHERE `id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Character value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
                stmt.bindLong(2, value.getOrder());
                if (value.getCharName() == null) {
                    stmt.bindNull(3);
                } else {
                    stmt.bindString(3, value.getCharName());
                }
                if (value.getShortDescription() == null) {
                    stmt.bindNull(4);
                } else {
                    stmt.bindString(4, value.getShortDescription());
                }
                if (value.getDescription() == null) {
                    stmt.bindNull(5);
                } else {
                    stmt.bindString(5, value.getDescription());
                }
                if (value.getStrengths() == null) {
                    stmt.bindNull(6);
                } else {
                    stmt.bindString(6, value.getStrengths());
                }
                if (value.getWeaknesses() == null) {
                    stmt.bindNull(7);
                } else {
                    stmt.bindString(7, value.getWeaknesses());
                }
                if (value.getThinking() == null) {
                    stmt.bindNull(8);
                } else {
                    stmt.bindString(8, value.getThinking());
                }
                if (value.getFeeling() == null) {
                    stmt.bindNull(9);
                } else {
                    stmt.bindString(9, value.getFeeling());
                }
                if (value.getBehavior() == null) {
                    stmt.bindNull(10);
                } else {
                    stmt.bindString(10, value.getBehavior());
                }
                if (value.getMbtiType() == null) {
                    stmt.bindNull(11);
                } else {
                    stmt.bindString(11, value.getMbtiType());
                }
                if (value.getAtWork() == null) {
                    stmt.bindNull(12);
                } else {
                    stmt.bindString(12, value.getAtWork());
                }
                if (value.getAdvice() == null) {
                    stmt.bindNull(13);
                } else {
                    stmt.bindString(13, value.getAdvice());
                }
                if (value.getImageUrl() == null) {
                    stmt.bindNull(14);
                } else {
                    stmt.bindString(14, value.getImageUrl());
                }
                if (value.getId() == null) {
                    stmt.bindNull(15);
                } else {
                    stmt.bindLong(15, value.getId().longValue());
                }
            }
        };
        this.__preparedStmtOfClearTable = new SharedSQLiteStatement(__db) { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM Character";
            }
        };
    }

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
    public void insert(final Character... characters) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfCharacter.insert(characters);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
    public void delete(final Character character) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfCharacter.handle(character);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
    public void update(final Character... characters) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfCharacter.handleMultiple(characters);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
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

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
    public LiveData<List<Character>> getCharactersList() {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Character order by `order`", 0);
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Character"}, false, new Callable<List<Character>>() { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.5
            @Override // java.util.concurrent.Callable
            public List<Character> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(CharacterDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charName");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "shortDescription");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "strengths");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "weaknesses");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "thinking");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feeling");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "behavior");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mbtiType");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "atWork");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advice");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrl");
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        Character character = new Character();
                        character.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        character.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        character.setCharName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        character.setShortDescription(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        character.setDescription(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        character.setStrengths(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        character.setWeaknesses(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        character.setThinking(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        character.setFeeling(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                        character.setBehavior(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                        character.setMbtiType(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                        character.setAtWork(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                        character.setAdvice(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                        int i = columnIndexOrThrow14;
                        character.setImageUrl(cursorQuery.isNull(i) ? null : cursorQuery.getString(i));
                        arrayList.add(character);
                        columnIndexOrThrow14 = i;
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

    @Override // com.techcare24.enneagram.models.dao.CharacterDAO
    public LiveData<Character> getCharacterById(final Long id) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("Select * from Character where id = ? ", 1);
        if (id == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindLong(1, id.longValue());
        }
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"Character"}, false, new Callable<Character>() { // from class: com.techcare24.enneagram.models.dao.CharacterDAO_Impl.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Character call() throws Exception {
                Character character;
                Cursor cursorQuery = DBUtil.query(CharacterDAO_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, OSOutcomeConstants.OUTCOME_ID);
                    int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "order");
                    int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "charName");
                    int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "shortDescription");
                    int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
                    int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "strengths");
                    int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "weaknesses");
                    int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "thinking");
                    int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "feeling");
                    int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "behavior");
                    int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "mbtiType");
                    int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "atWork");
                    int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "advice");
                    int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "imageUrl");
                    if (cursorQuery.moveToFirst()) {
                        Character character2 = new Character();
                        character2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                        character2.setOrder(cursorQuery.getInt(columnIndexOrThrow2));
                        character2.setCharName(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                        character2.setShortDescription(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                        character2.setDescription(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                        character2.setStrengths(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                        character2.setWeaknesses(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                        character2.setThinking(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                        character2.setFeeling(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                        character2.setBehavior(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                        character2.setMbtiType(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                        character2.setAtWork(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                        character2.setAdvice(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                        character2.setImageUrl(cursorQuery.isNull(columnIndexOrThrow14) ? null : cursorQuery.getString(columnIndexOrThrow14));
                        character = character2;
                    } else {
                        character = null;
                    }
                    return character;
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
