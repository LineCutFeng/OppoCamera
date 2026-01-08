package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;

/* compiled from: VideoAudioDao_Impl.java */
/* loaded from: classes11.dex */
public final class ubn extends EntityDeletionOrUpdateAdapter<VideoAudioItem> {
    public ubn(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, VideoAudioItem videoAudioItem) {
        VideoAudioItem videoAudioItem2 = videoAudioItem;
        if (videoAudioItem2.getOriginalVideoPath() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, videoAudioItem2.getOriginalVideoPath());
        }
        supportSQLiteStatement.bindLong(2, videoAudioItem2.getDateTaken());
        supportSQLiteStatement.bindLong(3, (long) videoAudioItem2.getId());
        if (videoAudioItem2.getZhName() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, videoAudioItem2.getZhName());
        }
        if (videoAudioItem2.getChName() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, videoAudioItem2.getChName());
        }
        if (videoAudioItem2.getEnName() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, videoAudioItem2.getEnName());
        }
        if (videoAudioItem2.getIconUrl() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, videoAudioItem2.getIconUrl());
        }
        if (videoAudioItem2.getFilePath() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, videoAudioItem2.getFilePath());
        }
        supportSQLiteStatement.bindLong(9, (long) videoAudioItem2.getSongType());
        if (videoAudioItem2.getVersion() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, videoAudioItem2.getVersion());
        }
        if (videoAudioItem2.getUpdateTime() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, videoAudioItem2.getUpdateTime());
        }
        supportSQLiteStatement.bindLong(12, (long) videoAudioItem2.getBuiltin());
        supportSQLiteStatement.bindLong(13, (long) videoAudioItem2.getTimeSecondLength());
        supportSQLiteStatement.bindLong(14, (long) videoAudioItem2.getDownloadState());
        supportSQLiteStatement.bindLong(15, (long) videoAudioItem2.getSongId());
        supportSQLiteStatement.bindLong(16, (long) videoAudioItem2.getId());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `resource_video_audio` SET `original_video_path` = ?,`date_taken` = ?,`_id` = ?,`zh_name` = ?,`ch_name` = ?,`en_name` = ?,`icon_url` = ?,`file_path` = ?,`song_type` = ?,`version` = ?,`update_time` = ?,`is_builtin` = ?,`time_length` = ?,`download_state` = ?,`song_id` = ? WHERE `_id` = ?";
    }
}
