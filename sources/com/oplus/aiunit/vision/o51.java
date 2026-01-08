package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* compiled from: AppendToAlbumTable.java */
/* loaded from: classes9.dex */
public final class o51 implements rw1, eyj {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f7892a = {"_data", TypedValues.AttributesType.S_TARGET};

    @Override // com.oplus.aiunit.vision.eyj
    public final String[] a() {
        return f7892a;
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.K("g_db.AppendToAlbumTable", cfi.a("downDatabase oldVersion: ", i, ", newVersion: ", i2), null);
    }

    @Override // com.oplus.aiunit.vision.eyj
    public final String c(ContentValues contentValues, String str) {
        str.getClass();
        if (str.equals(TypedValues.AttributesType.S_TARGET) || str.equals("_data")) {
            return que.b.a(contentValues.getAsString(str));
        }
        return contentValues.getAsString(str);
    }

    @Override // com.oplus.aiunit.vision.rw1
    public final void d(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        kg8.e("g_db.AppendToAlbumTable", cfi.a("updateDatabase oldVersion: ", i, ", newVersion: ", i2), null);
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS append_to_album (_id INTEGER PRIMARY KEY AUTOINCREMENT,_data TEXT UNIQUE,state INTEGER,target TEXT);");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS append_to_album__data_idx on append_to_album(_data)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS append_to_album_target_idx on append_to_album(target)");
        sQLiteDatabase.execSQL("DROP TRIGGER IF EXISTS  append_to_album_delete ");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  append_to_album_delete_sync_with_gallery_media  AFTER DELETE ON local_media BEGIN  DELETE FROM append_to_album WHERE _data = old._original_data; END");
        sQLiteDatabase.execSQL("CREATE TRIGGER IF NOT EXISTS  append_to_album_delete_when_recycle  AFTER UPDATE OF is_trashed ON local_media BEGIN  DELETE FROM append_to_album WHERE _data = old._data AND new.is_trashed = 1; END");
    }
}
