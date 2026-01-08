package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.baidu.mapapi.SDKInitializer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
/* loaded from: classes6.dex */
public final class xq3 implements wq3 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f12225a;
    public final a b;
    public final b c;
    public final c d;
    public final d e;
    public final e f;
    public final f g;
    public final h h;
    public final i i;

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class a extends EntityInsertionAdapter<vq3> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
        @Override // androidx.room.EntityInsertionAdapter
        public final void bind(SupportSQLiteStatement supportSQLiteStatement, vq3 vq3) {
            vq3 vq32 = vq3;
            supportSQLiteStatement.bindLong(1, vq32.f11374a);
            supportSQLiteStatement.bindLong(2, vq32.b);
            supportSQLiteStatement.bindLong(3, (long) vq32.c);
            supportSQLiteStatement.bindLong(4, vq32.d);
            supportSQLiteStatement.bindLong(5, (long) vq32.e);
            supportSQLiteStatement.bindLong(6, (long) vq32.f);
            String str = vq32.g;
            if (str == null) {
                supportSQLiteStatement.bindNull(7);
            } else {
                supportSQLiteStatement.bindString(7, str);
            }
        }

        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "INSERT OR REPLACE INTO `CloudSliceFile` (`file_task_id`,`size`,`number`,`chunk_size`,`status`,`error_code`,`error_msg`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class b extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "update CloudSliceFile set status=?, error_code=?, error_msg=? where file_task_id=? AND number=?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class c extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "update CloudSliceFile set status=? where file_task_id=? AND number=?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class d extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "update CloudSliceFile set status=?, error_code=?, error_msg=? where file_task_id=? AND status =?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class e extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "update CloudSliceFile set status=?, error_code=?, error_msg=? where file_task_id=? AND (status =? or status =?)";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class f extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "update CloudSliceFile set status=?, error_code=?, error_msg=? where file_task_id=?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class g extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "delete from CloudSliceFile  where file_task_id=? AND number=?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class h extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "delete from CloudSliceFile  where file_task_id=?";
        }
    }

    /* compiled from: CloudSliceFileDao_CloudCkSpecialBase_Impl.java */
    /* loaded from: classes6.dex */
    public class i extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "DELETE FROM CloudSliceFile";
        }
    }

    public xq3(RoomDatabase roomDatabase) {
        this.f12225a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
        this.e = new d(roomDatabase);
        this.f = new e(roomDatabase);
        this.g = new f(roomDatabase);
        new g(roomDatabase);
        this.h = new h(roomDatabase);
        this.i = new i(roomDatabase);
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int a() {
        int i2 = 0;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM CloudSliceFile", 0);
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            if (query.moveToFirst()) {
                i2 = query.getInt(0);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return i2;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int b() {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        i iVar = this.i;
        SupportSQLiteStatement acquire = iVar.acquire();
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            iVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int d(long j) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        h hVar = this.h;
        SupportSQLiteStatement acquire = hVar.acquire();
        acquire.bindLong(1, j);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            hVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int e(int i2, long j) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        f fVar = this.g;
        SupportSQLiteStatement acquire = fVar.acquire();
        acquire.bindLong(1, (long) i2);
        acquire.bindLong(2, (long) 0);
        acquire.bindString(3, "");
        acquire.bindLong(4, j);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            fVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int f(int i2, long j, int i3) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        d dVar = this.e;
        SupportSQLiteStatement acquire = dVar.acquire();
        acquire.bindLong(1, (long) i2);
        acquire.bindLong(2, (long) 0);
        acquire.bindString(3, "");
        acquire.bindLong(4, j);
        acquire.bindLong(5, (long) i3);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            dVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final ArrayList g(long j) {
        String str;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM CloudSliceFile WHERE file_task_id=? ORDER BY number ASC", 1);
        acquire.bindLong(1, j);
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "file_task_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "size");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "number");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "chunk_size");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "status");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "error_msg");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                vq3 vq3 = new vq3(query.getInt(columnIndexOrThrow3), query.getLong(columnIndexOrThrow), query.getLong(columnIndexOrThrow2), query.getLong(columnIndexOrThrow4));
                vq3.e = query.getInt(columnIndexOrThrow5);
                vq3.f = query.getInt(columnIndexOrThrow6);
                if (query.isNull(columnIndexOrThrow7)) {
                    str = null;
                } else {
                    str = query.getString(columnIndexOrThrow7);
                }
                vq3.g = str;
                arrayList.add(vq3);
            }
            roomDatabase.setTransactionSuccessful();
            query.close();
            acquire.release();
            return arrayList;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int h(int i2, int i3, long j, int i4, String str) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        b bVar = this.c;
        SupportSQLiteStatement acquire = bVar.acquire();
        acquire.bindLong(1, (long) i2);
        acquire.bindLong(2, (long) i3);
        if (str == null) {
            acquire.bindNull(3);
        } else {
            acquire.bindString(3, str);
        }
        acquire.bindLong(4, j);
        acquire.bindLong(5, (long) i4);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            bVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int i(long j, int i2, int i3, int i4) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        e eVar = this.f;
        SupportSQLiteStatement acquire = eVar.acquire();
        acquire.bindLong(1, (long) i2);
        acquire.bindLong(2, (long) 0);
        acquire.bindString(3, "");
        acquire.bindLong(4, j);
        acquire.bindLong(5, (long) i3);
        acquire.bindLong(6, (long) i4);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            eVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final int j(int i2, int i3, long j) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        c cVar = this.d;
        SupportSQLiteStatement acquire = cVar.acquire();
        acquire.bindLong(1, (long) i2);
        acquire.bindLong(2, j);
        acquire.bindLong(3, (long) i3);
        roomDatabase.beginTransaction();
        try {
            int executeUpdateDelete = acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
            return executeUpdateDelete;
        } finally {
            roomDatabase.endTransaction();
            cVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.wq3
    public final void k(List<vq3> list) {
        RoomDatabase roomDatabase = this.f12225a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.b.insert((Iterable) list);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }
}
