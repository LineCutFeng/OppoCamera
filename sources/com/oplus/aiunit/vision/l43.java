package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.gallery.videoeditorpage.resource.room.bean.CaptionStyleItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CaptionStylesDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface l43 {
    @Query("DELETE FROM caption_styles WHERE style_id IN (:styleIds)")
    @Transaction
    int a(ArrayList arrayList);

    @Insert(onConflict = 1)
    @Transaction
    List<Long> b(List<CaptionStyleItem> list);

    @Query("SELECT * FROM caption_styles ORDER BY order_num ASC")
    ArrayList c();

    @Insert(onConflict = 1)
    long d(CaptionStyleItem captionStyleItem);

    @Query("SELECT * FROM caption_styles WHERE style_id = :styleId")
    CaptionStyleItem e(String str);
}
