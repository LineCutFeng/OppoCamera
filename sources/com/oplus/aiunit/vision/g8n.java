package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.baidu.platform.comapi.map.MapBundleKey;

/* compiled from: UrlFileMapDao_Impl.java */
/* loaded from: classes9.dex */
public final class g8n implements f8n {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f4471a;
    public final a b;
    public final c c;

    /* compiled from: UrlFileMapDao_Impl.java */
    /* loaded from: classes9.dex */
    public class a extends EntityInsertionAdapter<h8n> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
        @Override // androidx.room.EntityInsertionAdapter
        public final void bind(SupportSQLiteStatement supportSQLiteStatement, h8n h8n) {
            h8n h8n2 = h8n;
            supportSQLiteStatement.bindLong(1, (long) h8n2.f4968a);
            String str = h8n2.b;
            if (str == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, str);
            }
            String str2 = h8n2.c;
            if (str2 == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, str2);
            }
            supportSQLiteStatement.bindLong(4, h8n2.d);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "INSERT OR ABORT INTO `tb_url_file_map` (`_id`,`url`,`filePath`,`mContentLength`) VALUES (nullif(?, 0),?,?,?)";
        }
    }

    /* compiled from: UrlFileMapDao_Impl.java */
    /* loaded from: classes9.dex */
    public class b extends EntityDeletionOrUpdateAdapter<h8n> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        public final void bind(SupportSQLiteStatement supportSQLiteStatement, h8n h8n) {
            h8n h8n2 = h8n;
            supportSQLiteStatement.bindLong(1, (long) h8n2.f4968a);
            String str = h8n2.b;
            if (str == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, str);
            }
            String str2 = h8n2.c;
            if (str2 == null) {
                supportSQLiteStatement.bindNull(3);
            } else {
                supportSQLiteStatement.bindString(3, str2);
            }
            supportSQLiteStatement.bindLong(4, h8n2.d);
            supportSQLiteStatement.bindLong(5, (long) h8n2.f4968a);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "UPDATE OR ABORT `tb_url_file_map` SET `_id` = ?,`url` = ?,`filePath` = ?,`mContentLength` = ? WHERE `_id` = ?";
        }
    }

    /* compiled from: UrlFileMapDao_Impl.java */
    /* loaded from: classes9.dex */
    public class c extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "DELETE FROM tb_url_file_map WHERE url = ?";
        }
    }

    public g8n(RoomDatabase roomDatabase) {
        this.f4471a = roomDatabase;
        this.b = new a(roomDatabase);
        new b(roomDatabase);
        this.c = new c(roomDatabase);
    }

    @Override // com.oplus.aiunit.vision.f8n
    public final long a(h8n h8n) {
        RoomDatabase roomDatabase = this.f4471a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(h8n);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.f8n
    public final void b(String str) {
        RoomDatabase roomDatabase = this.f4471a;
        roomDatabase.assertNotSuspendingTransaction();
        c cVar = this.c;
        SupportSQLiteStatement acquire = cVar.acquire();
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        roomDatabase.beginTransaction();
        try {
            acquire.executeUpdateDelete();
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
            cVar.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.f8n
    public final h8n c(String str) {
        String str2;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM tb_url_file_map WHERE url = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f4471a;
        roomDatabase.assertNotSuspendingTransaction();
        h8n h8n = null;
        String str3 = null;
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, MapBundleKey.MapObjKey.OBJ_URL);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "filePath");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "mContentLength");
            if (query.moveToFirst()) {
                h8n h8n2 = new h8n();
                h8n2.f4968a = query.getInt(columnIndexOrThrow);
                if (query.isNull(columnIndexOrThrow2)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow2);
                }
                h8n2.b = str2;
                if (!query.isNull(columnIndexOrThrow3)) {
                    str3 = query.getString(columnIndexOrThrow3);
                }
                h8n2.c = str3;
                h8n2.d = query.getLong(columnIndexOrThrow4);
                h8n = h8n2;
            }
            return h8n;
        } finally {
            query.close();
            acquire.release();
        }
    }
}
