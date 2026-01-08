package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import java.util.ArrayList;

/* compiled from: CloudTransferRecordEntityDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class xv3 implements sv3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f12283a;
    public final tv3 b;
    public final uv3 c;
    public final vv3 d;
    public final wv3 e;

    public xv3(CloudDataBase cloudDataBase) {
        this.f12283a = cloudDataBase;
        this.b = new tv3(cloudDataBase);
        this.c = new uv3(cloudDataBase);
        this.d = new vv3(cloudDataBase);
        this.e = new wv3(cloudDataBase);
    }

    @Override // com.oplus.aiunit.vision.sv3
    public final int a() {
        RoomDatabase roomDatabase = this.f12283a;
        roomDatabase.assertNotSuspendingTransaction();
        wv3 wv3 = this.e;
        SupportSQLiteStatement acquire = wv3.acquire();
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            wv3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.sv3
    public final int b(int i, int i2, long j, String str) {
        RoomDatabase roomDatabase = this.f12283a;
        roomDatabase.assertNotSuspendingTransaction();
        uv3 uv3 = this.c;
        SupportSQLiteStatement acquire = uv3.acquire();
        acquire.bindLong(1, j);
        acquire.bindLong(2, (long) i);
        acquire.bindLong(3, (long) i2);
        if (str == null) {
            acquire.bindNull(4);
        } else {
            acquire.bindString(4, str);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            uv3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.sv3
    public final void c(rv3 rv3) {
        RoomDatabase roomDatabase = this.f12283a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.b.insert((tv3) rv3);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.sv3
    public final ArrayList d(String str) {
        String str2;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudTransferRecordEntity WHERE _key=? ", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f12283a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_key");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "transfer_type");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "file_size");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "data");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "success_count");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "fail_count");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                if (query.isNull(columnIndexOrThrow)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow);
                }
                arrayList.add(new rv3(str2, query.getLong(columnIndexOrThrow3), query.getLong(columnIndexOrThrow4), query.getInt(columnIndexOrThrow2), query.getInt(columnIndexOrThrow5), query.getInt(columnIndexOrThrow6)));
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return arrayList;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.sv3
    public final int e(long j) {
        RoomDatabase roomDatabase = this.f12283a;
        roomDatabase.assertNotSuspendingTransaction();
        vv3 vv3 = this.d;
        SupportSQLiteStatement acquire = vv3.acquire();
        acquire.bindLong(1, j);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            vv3.release(acquire);
        }
    }
}
