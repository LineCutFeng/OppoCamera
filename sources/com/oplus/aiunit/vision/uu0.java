package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AndesPrivateDao_Impl.java */
/* loaded from: classes7.dex */
public final class uu0 implements ou0 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f10981a;
    public final pu0 b;
    public final su0 c;

    public uu0(AndesRoomDatabase andesRoomDatabase) {
        this.f10981a = andesRoomDatabase;
        this.b = new pu0(andesRoomDatabase);
        new qu0(andesRoomDatabase);
        new ru0(andesRoomDatabase);
        this.c = new su0(andesRoomDatabase);
        new tu0(andesRoomDatabase);
    }

    @Override // com.oplus.aiunit.vision.ou0
    public final void b(List<j4i> list) {
        RoomDatabase roomDatabase = this.f10981a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.ou0
    public final void c(String str, String str2, String str3) {
        RoomDatabase roomDatabase = this.f10981a;
        roomDatabase.assertNotSuspendingTransaction();
        su0 su0 = this.c;
        SupportSQLiteStatement acquire = su0.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        if (str2 == null) {
            acquire.bindNull(2);
        } else {
            acquire.bindString(2, str2);
        }
        if (str3 == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str3);
        }
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            su0.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.ou0
    public final ArrayList getAll() {
        Integer num;
        String str;
        String str2;
        String str3;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM andes_private_entry", 0);
        RoomDatabase roomDatabase = this.f10981a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "type");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "value");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "literal");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                if (query.isNull(columnIndexOrThrow)) {
                    num = null;
                } else {
                    num = Integer.valueOf(query.getInt(columnIndexOrThrow));
                }
                if (query.isNull(columnIndexOrThrow2)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow2);
                }
                if (query.isNull(columnIndexOrThrow3)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow3);
                }
                if (query.isNull(columnIndexOrThrow4)) {
                    str3 = null;
                } else {
                    str3 = query.getString(columnIndexOrThrow4);
                }
                arrayList.add(new j4i(num, str, str2, str3));
            }
            return arrayList;
        } finally {
            query.close();
            acquire.release();
        }
    }
}
