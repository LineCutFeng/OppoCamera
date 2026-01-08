package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.ArrayList;

/* compiled from: MusicDao.java */
@Dao
/* loaded from: classes11.dex */
public interface aed extends aqk<MusicItem> {
    @Query("SELECT * FROM source_music")
    ArrayList b();

    @Query("SELECT * FROM source_music WHERE builtin = 1")
    ArrayList d();

    @Query("DELETE FROM source_music WHERE position > :maxPosition")
    int e(int i);

    @Query("SELECT * FROM source_music WHERE download_state & 1 = 0")
    ArrayList f();

    @Query("SELECT * FROM source_music WHERE position > :maxPosition")
    ArrayList g(int i);

    @Query("SELECT * FROM source_music WHERE position = :position")
    MusicItem h(int i);

    @Query("DELETE FROM source_music WHERE builtin = 1")
    void i();

    @Query("SELECT * FROM source_music where download_state & 5 > 0")
    ArrayList l();

    @Query("SELECT * FROM source_music WHERE source_path = :musicPath")
    MusicItem m(String str);

    @Query("SELECT * FROM source_music WHERE music_id = :musicId")
    MusicItem q(int i);
}
