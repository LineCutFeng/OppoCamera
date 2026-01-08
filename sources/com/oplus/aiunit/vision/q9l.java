package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Transaction;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* compiled from: StickerCategoryDao.kt */
@Dao
/* loaded from: classes10.dex */
public interface q9l extends yy1<o9l> {
    @Query("SELECT * FROM sticker_category WHERE position == :position ORDER BY position ")
    @Transaction
    v9l f(int i);

    @Query("SELECT * FROM sticker_category ORDER BY position")
    ArrayList g();

    @Query("SELECT * FROM sticker_category ORDER BY position")
    Flow<List<o9l>> l();

    @Query("SELECT * FROM sticker_category WHERE sticker_category.position != 0 ORDER BY position ")
    @Transaction
    ArrayList m();

    @Query("SELECT * FROM sticker_category WHERE position == :position ORDER BY position ")
    @Transaction
    Flow<v9l> n(int i);
}
