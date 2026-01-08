package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import java.util.List;

/* compiled from: TextTranslateDao_Impl.java */
/* loaded from: classes11.dex */
public final class byl implements yxl {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f2591a;
    public final zxl b;
    public final ayl c;

    public byl(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        this.f2591a = videoEditorSourceDatabase;
        this.b = new zxl(videoEditorSourceDatabase);
        this.c = new ayl(videoEditorSourceDatabase);
    }

    @Override // com.oplus.aiunit.vision.yxl
    public final int a(String str) {
        RoomDatabase roomDatabase = this.f2591a;
        roomDatabase.assertNotSuspendingTransaction();
        ayl ayl = this.c;
        SupportSQLiteStatement acquire = ayl.acquire();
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
            ayl.release(acquire);
        }
    }

    @Override // com.oplus.aiunit.vision.yxl
    public final List<Long> b(List<TextTranslateItem> list) {
        RoomDatabase roomDatabase = this.f2591a;
        roomDatabase.assertNotSuspendingTransaction();
        roomDatabase.beginTransaction();
        try {
            List<Long> insertAndReturnIdsList = this.b.insertAndReturnIdsList(list);
            roomDatabase.setTransactionSuccessful();
            return insertAndReturnIdsList;
        } finally {
            roomDatabase.endTransaction();
        }
    }

    @Override // com.oplus.aiunit.vision.yxl
    public final Cursor query(SupportSQLiteQuery supportSQLiteQuery) {
        return this.f2591a.query(supportSQLiteQuery);
    }
}
