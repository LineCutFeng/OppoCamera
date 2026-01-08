package com.oplus.aiunit.vision;

import android.database.Cursor;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.RawQuery;
import androidx.room.Transaction;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TextTranslateItem;
import java.util.List;

/* compiled from: TextTranslateDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface yxl {
    @Query("DELETE FROM text_translate WHERE text_id = :id")
    int a(String str);

    @Insert(onConflict = 1)
    @Transaction
    List<Long> b(List<TextTranslateItem> list);

    @RawQuery
    Cursor query(SupportSQLiteQuery supportSQLiteQuery);
}
