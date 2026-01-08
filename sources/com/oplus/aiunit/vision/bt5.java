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
import java.util.ArrayList;

/* compiled from: DownloadInfoDao_Impl.java */
/* loaded from: classes9.dex */
public final class bt5 implements at5 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f2511a;
    public final a b;
    public final b c;
    public final c d;

    /* compiled from: DownloadInfoDao_Impl.java */
    /* loaded from: classes9.dex */
    public class a extends EntityInsertionAdapter<ct5> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
        @Override // androidx.room.EntityInsertionAdapter
        public final void bind(SupportSQLiteStatement supportSQLiteStatement, ct5 ct5) {
            ct5 ct52 = ct5;
            supportSQLiteStatement.bindLong(1, (long) ct52.f2979a);
            String str = ct52.b;
            if (str == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, str);
            }
            supportSQLiteStatement.bindLong(3, ct52.c);
            supportSQLiteStatement.bindLong(4, ct52.d);
            supportSQLiteStatement.bindLong(5, ct52.e);
            supportSQLiteStatement.bindLong(6, ct52.f);
            supportSQLiteStatement.bindLong(7, ct52.g ? 1 : 0);
        }

        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "INSERT OR ABORT INTO `tb_download_info` (`_id`,`filePath`,`partIndex`,`startPos`,`endPos`,`downloadSize`,`mFinish`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }
    }

    /* compiled from: DownloadInfoDao_Impl.java */
    /* loaded from: classes9.dex */
    public class b extends EntityDeletionOrUpdateAdapter<ct5> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
        @Override // androidx.room.EntityDeletionOrUpdateAdapter
        public final void bind(SupportSQLiteStatement supportSQLiteStatement, ct5 ct5) {
            ct5 ct52 = ct5;
            supportSQLiteStatement.bindLong(1, (long) ct52.f2979a);
            String str = ct52.b;
            if (str == null) {
                supportSQLiteStatement.bindNull(2);
            } else {
                supportSQLiteStatement.bindString(2, str);
            }
            supportSQLiteStatement.bindLong(3, ct52.c);
            supportSQLiteStatement.bindLong(4, ct52.d);
            supportSQLiteStatement.bindLong(5, ct52.e);
            supportSQLiteStatement.bindLong(6, ct52.f);
            supportSQLiteStatement.bindLong(7, ct52.g ? 1 : 0);
            supportSQLiteStatement.bindLong(8, (long) ct52.f2979a);
        }

        @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "UPDATE OR ABORT `tb_download_info` SET `_id` = ?,`filePath` = ?,`partIndex` = ?,`startPos` = ?,`endPos` = ?,`downloadSize` = ?,`mFinish` = ? WHERE `_id` = ?";
        }
    }

    /* compiled from: DownloadInfoDao_Impl.java */
    /* loaded from: classes9.dex */
    public class c extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String createQuery() {
            return "DELETE FROM tb_download_info WHERE filePath = ?";
        }
    }

    public bt5(RoomDatabase roomDatabase) {
        this.f2511a = roomDatabase;
        this.b = new a(roomDatabase);
        this.c = new b(roomDatabase);
        this.d = new c(roomDatabase);
    }

    @Override // com.oplus.aiunit.vision.at5
    public final long a(ct5 ct5) {
        RoomDatabase roomDatabase = this.f2511a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            long insertAndReturnId = this.b.insertAndReturnId(ct5);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.at5
    public final void b(ct5 ct5) {
        RoomDatabase roomDatabase = this.f2511a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            this.c.handle(ct5);
            roomDatabase.setTransactionSuccessful();
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.at5
    public final void c(String str) {
        RoomDatabase roomDatabase = this.f2511a;
        roomDatabase.assertNotSuspendingTransaction();
        c cVar = this.d;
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

    @Override // com.oplus.aiunit.vision.at5
    public final ArrayList d(String str) {
        String str2;
        boolean z;
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire("SELECT * FROM tb_download_info WHERE filePath = ?", 1);
        if (str == null) {
            acquire.bindNull(1);
        } else {
            acquire.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.f2511a;
        roomDatabase.assertNotSuspendingTransaction();
        Cursor query = DBUtil.query(roomDatabase, acquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(query, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(query, "filePath");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(query, "partIndex");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(query, "startPos");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(query, "endPos");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(query, "downloadSize");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(query, "mFinish");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                ct5 ct5 = new ct5();
                ct5.f2979a = query.getInt(columnIndexOrThrow);
                if (query.isNull(columnIndexOrThrow2)) {
                    str2 = null;
                } else {
                    str2 = query.getString(columnIndexOrThrow2);
                }
                ct5.b = str2;
                ct5.c = query.getLong(columnIndexOrThrow3);
                ct5.d = query.getLong(columnIndexOrThrow4);
                ct5.e = query.getLong(columnIndexOrThrow5);
                ct5.f = query.getLong(columnIndexOrThrow6);
                if (query.getInt(columnIndexOrThrow7) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                ct5.g = z;
                arrayList.add(ct5);
            }
            return arrayList;
        } finally {
            query.close();
            acquire.release();
        }
    }
}
