package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudKeyValueDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class lk3 implements gk3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f6809a;
    public final hk3 b;
    public final jk3 c;

    public lk3(CloudDataBase cloudDataBase) {
        this.f6809a = cloudDataBase;
        this.b = new hk3(cloudDataBase);
        new ik3(cloudDataBase);
        this.c = new jk3(cloudDataBase);
        new kk3(cloudDataBase);
    }

    @Override // com.oplus.aiunit.vision.gk3
    public final String a(String str) {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select cloudvalue from CloudKeyValue where cloudkey=?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f6809a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        String str2 = null;
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            if (query.moveToFirst() && !query.isNull(0)) {
                str2 = query.getString(0);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return str2;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.gk3
    public final int b(String str) {
        RoomDatabase roomDatabase = this.f6809a;
        roomDatabase.assertNotSuspendingTransaction();
        jk3 jk3 = this.c;
        SupportSQLiteStatement acquire = jk3.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            jk3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.gk3
    public final long c(fk3 fk3) {
        RoomDatabase roomDatabase = this.f6809a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(fk3);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
