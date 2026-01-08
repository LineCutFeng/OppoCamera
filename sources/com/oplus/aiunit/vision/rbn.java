package com.oplus.aiunit.vision;

import androidx.room.Dao;
import androidx.room.Query;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;
import java.util.ArrayList;

/* compiled from: VideoAudioDao.kt */
@Dao
/* loaded from: classes11.dex */
public interface rbn extends aqk<VideoAudioItem> {
    @Query("SELECT * FROM resource_video_audio ORDER BY _id DESC")
    ArrayList getAll();

    @Query("DELETE FROM resource_video_audio WHERE file_path LIKE :filePath")
    int k(String str);

    @Query("SELECT * FROM resource_video_audio WHERE original_video_path LIKE :originalVideoPath")
    VideoAudioItem v(String str);
}
