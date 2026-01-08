package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.ArrayList;

/* compiled from: DownloadInfoDao.java */
@Dao
/* loaded from: classes9.dex */
public interface at5 {
    @Insert
    long a(ct5 ct5);

    @Update
    void b(ct5 ct5);

    @Query("DELETE FROM tb_download_info WHERE filePath = :filePath")
    void c(String str);

    @Query("SELECT * FROM tb_download_info WHERE filePath = :filePath")
    ArrayList d(String str);
}
