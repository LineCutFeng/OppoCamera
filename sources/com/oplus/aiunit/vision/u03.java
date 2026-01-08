package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionFontItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CaptionFontsDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface u03 {
    @Query("DELETE FROM caption_fonts WHERE font_id IN (:fontIds)")
    @Transaction
    int a(ArrayList arrayList);

    @Insert(onConflict = 1)
    @Transaction
    List<Long> b(List<CaptionFontItem> list);

    @Query("SELECT * FROM caption_fonts WHERE font_id = :fontId")
    CaptionFontItem c(String str);

    @Query("SELECT * FROM caption_fonts ORDER BY order_num ASC")
    ArrayList d();

    @Insert(onConflict = 1)
    long e(CaptionFontItem captionFontItem);
}
