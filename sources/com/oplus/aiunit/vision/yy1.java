package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BasicDao.kt */
@Dao
/* loaded from: classes10.dex */
public interface yy1<T> {
    @Update
    void b(List<? extends T> list);

    @Insert
    void c(ArrayList arrayList);

    @Update
    int e(T... tArr);

    @Insert(onConflict = 5)
    long i(StickerItem stickerItem);
}
