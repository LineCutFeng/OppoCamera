package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudKeyValueDao_CloudPublicBase_Impl.java */
/* loaded from: classes6.dex */
public final class vk3 implements gk3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f11303a;
    public final rk3 b;
    public final tk3 c;

    public vk3(CloudDataBase cloudDataBase) {
        this.f11303a = cloudDataBase;
        this.b = new rk3(cloudDataBase);
        new sk3(cloudDataBase);
        this.c = new tk3(cloudDataBase);
        new uk3(cloudDataBase);
    }

    @Override // com.oplus.aiunit.vision.gk3
    public final String a(String str) {
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select cloudvalue from CloudKeyValue where cloudkey=?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f11303a;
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
        RoomDatabase roomDatabase = this.f11303a;
        roomDatabase.assertNotSuspendingTransaction();
        tk3 tk3 = this.c;
        SupportSQLiteStatement acquire = tk3.acquire();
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
            tk3.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.gk3
    public final long c(fk3 fk3) {
        RoomDatabase roomDatabase = this.f11303a;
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
