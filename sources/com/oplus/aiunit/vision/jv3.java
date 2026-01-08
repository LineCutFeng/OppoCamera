package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.track.CloudTrackEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudTrackDao_Impl.java */
/* loaded from: classes6.dex */
public final class jv3 implements gv3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f6061a;
    public final hv3 b;
    public final iv3 c;

    public jv3(CloudPublicBase cloudPublicBase) {
        this.f6061a = cloudPublicBase;
        this.b = new hv3(cloudPublicBase);
        this.c = new iv3(cloudPublicBase);
    }

    @Override // com.oplus.aiunit.vision.gv3
    public final int a() {
        int i = 0;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select count(track_id) from CloudTrackEntity", 0);
        RoomDatabase roomDatabase = this.f6061a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            if (query.moveToFirst()) {
                i = query.getInt(0);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return i;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.gv3
    public final int b(List<CloudTrackEntity> list) {
        RoomDatabase roomDatabase = this.f6061a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            int handleMultiple = this.c.handleMultiple(list) + 0;
            roomDatabase.setTransactionSuccessful();
            return handleMultiple;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.gv3
    public final long c(CloudTrackEntity cloudTrackEntity) {
        RoomDatabase roomDatabase = this.f6061a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(cloudTrackEntity);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.gv3
    public final ArrayList d(int i, int i2) {
        String str;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("select * from CloudTrackEntity where track_type =? limit ?", 2);
        acquire.bindLong(1, (long) i);
        acquire.bindLong(2, (long) i2);
        RoomDatabase roomDatabase = this.f6061a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "track_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "track_content");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "track_type");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                CloudTrackEntity cloudTrackEntity = new CloudTrackEntity();
                cloudTrackEntity.setTrackId(query.getLong(columnIndexOrThrow));
                if (query.isNull(columnIndexOrThrow2)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow2);
                }
                cloudTrackEntity.setTrackContent(str);
                cloudTrackEntity.setTrackType(query.getInt(columnIndexOrThrow3));
                arrayList.add(cloudTrackEntity);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return arrayList;
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
