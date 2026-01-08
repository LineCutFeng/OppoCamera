package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.ArrayList;

/* compiled from: ThemeDao.java */
@Dao
/* loaded from: classes11.dex */
public interface wzl extends aqk<ThemeItem> {
    @Query("SELECT * FROM source_theme")
    ArrayList b();

    @Query("SELECT * FROM source_theme WHERE builtin = 1")
    ArrayList d();

    @Query("DELETE FROM source_theme WHERE position > :maxPosition")
    int e(int i);

    @Query("SELECT * FROM source_theme WHERE download_state & 1 = 0")
    ArrayList f();

    @Query("SELECT * FROM source_theme WHERE position > :maxPosition")
    ArrayList g(int i);

    @Query("SELECT * FROM source_theme WHERE position = :position")
    ThemeItem h(int i);

    @Query("DELETE FROM source_theme WHERE builtin = 1")
    void i();

    @Query("SELECT * FROM source_theme where download_state & 2=0 and memory_theme = 1")
    ArrayList j();

    @Query("SELECT * FROM source_theme WHERE theme_id = :themeId")
    ThemeItem n(int i);

    @Query("SELECT * FROM source_theme where download_state & 5 > 0 and memory_theme = 1")
    ArrayList p();

    @Query("SELECT * FROM source_theme WHERE source_path = :path")
    ThemeItem t(String str);

    @Query("SELECT * FROM source_theme WHERE song_id = :songId")
    ThemeItem u(int i);

    @Query("SELECT * FROM source_theme where download_state & 2=2 and memory_theme = 1")
    ArrayList w();
}
