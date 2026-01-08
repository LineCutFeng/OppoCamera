package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: StickerItemDao.kt */
@Dao
/* loaded from: classes10.dex */
public interface y9l extends yy1<StickerItem> {
    @Query("SELECT * FROM sticker_item WHERE category_id == :categoryId")
    ArrayList a();

    @Query("SELECT COUNT(*) FROM sticker_item WHERE category_id = :categoryId")
    int d();

    @Query("DELETE FROM sticker_item WHERE id IN (:idList)")
    void h(List<Integer> list);

    @Query("UPDATE sticker_item SET request_time = 0 WHERE id in (:idList)")
    int j(List<Integer> list);

    @Query("SELECT * FROM sticker_item WHERE request_time != 0 ORDER BY request_time DESC")
    ArrayList k();

    @Query("SELECT * FROM sticker_item WHERE request_time != 0 ORDER BY request_time DESC")
    Flow<List<StickerItem>> o();

    @Query("DELETE FROM sticker_item WHERE id == :stickerId")
    void p(int i);

    @Query("SELECT name,category_id FROM sticker_item WHERE id IN (:idList)")
    ArrayList q(List list);

    @Query("UPDATE sticker_item SET request_time = 0 WHERE id == :stickerId")
    int r(int i);
}
