package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Transaction;
import com.oplus.gallery.videoeditorpage.resource.room.bean.TransitionItem;
import java.util.ArrayList;

/* compiled from: TransitionDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface uum extends aqk<TransitionItem> {
    @Query("DELETE FROM transition WHERE _id IN (:ids)")
    @Transaction
    int a(ArrayList arrayList);

    @Query("SELECT * FROM transition ORDER BY order_num ASC")
    ArrayList c();

    @Query("SELECT * FROM transition WHERE _id = :id")
    TransitionItem getItem(String str);
}
