package com.oplus.gallery.questionnaire.data.local;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.oplus.gallery.questionnaire.data.entity.IgnoredRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class IgnoredServiceDao_Impl implements IgnoredServiceDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<IgnoredRecord> __insertionAdapterOfIgnoredRecord;

    public IgnoredServiceDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfIgnoredRecord = new EntityInsertionAdapter<IgnoredRecord>(roomDatabase) { // from class: com.oplus.gallery.questionnaire.data.local.IgnoredServiceDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `ignoredRecord` (`serviceId`,`timestamp`) VALUES (?,?)";
            }

            public void bind(SupportSQLiteStatement supportSQLiteStatement, IgnoredRecord ignoredRecord) {
                supportSQLiteStatement.bindLong(1, (long) ignoredRecord.getServiceId());
                supportSQLiteStatement.bindLong(2, ignoredRecord.getTimestamp());
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.oplus.gallery.questionnaire.data.local.IgnoredServiceDao
    public List<IgnoredRecord> getIgnoredServiceByServiceId(int i) {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM ignoredRecord WHERE serviceId == ?", 1);
        acquire.bindLong(1, (long) i);
        this.__db.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "serviceId");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, AddressInfo.COLUMN_TIMESTAMP);
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(new IgnoredRecord(query.getInt(columnIndexOrThrow), query.getLong(columnIndexOrThrow2)));
            }
            return arrayList;
        } finally {
            query.close();
            acquire.release();
        }
    }

    @Override // com.oplus.gallery.questionnaire.data.local.IgnoredServiceDao
    public long insertIgnoredService(IgnoredRecord ignoredRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long insertAndReturnId = this.__insertionAdapterOfIgnoredRecord.insertAndReturnId(ignoredRecord);
            this.__db.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }
}
