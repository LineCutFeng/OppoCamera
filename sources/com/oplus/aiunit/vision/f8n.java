package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

/* compiled from: UrlFileMapDao.java */
@Dao
/* loaded from: classes9.dex */
public interface f8n {
    @Insert
    long a(h8n h8n);

    @Query("DELETE FROM tb_url_file_map WHERE url = :url")
    void b(String str);

    @Query("SELECT * FROM tb_url_file_map WHERE url = :url")
    h8n c(String str);
}
