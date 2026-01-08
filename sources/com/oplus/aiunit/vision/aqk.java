package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import java.util.List;

/* compiled from: SimpleDao.java */
@Dao
/* loaded from: classes11.dex */
public interface aqk<T> {
    @Insert(onConflict = 1)
    List<Long> o(List<T> list);

    @Insert(onConflict = 1)
    long r(T t);

    @Update
    int s(Item item);
}
