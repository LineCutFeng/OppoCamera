package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;

/* compiled from: MusicDao_Impl.java */
/* loaded from: classes11.dex */
public final class ded extends EntityDeletionOrUpdateAdapter<MusicItem> {
    public ded(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, MusicItem musicItem) {
        MusicItem musicItem2 = musicItem;
        supportSQLiteStatement.bindLong(1, (long) musicItem2.getPosition());
        supportSQLiteStatement.bindLong(2, (long) musicItem2.getMusicId());
        if (musicItem2.getZhName() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, musicItem2.getZhName());
        }
        if (musicItem2.getChName() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, musicItem2.getChName());
        }
        if (musicItem2.getEnName() == null) {
            supportSQLiteStatement.bindNull(5);
        } else {
            supportSQLiteStatement.bindString(5, musicItem2.getEnName());
        }
        if (musicItem2.getFileUrl() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, musicItem2.getFileUrl());
        }
        if (musicItem2.getSourcePath() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, musicItem2.getSourcePath());
        }
        supportSQLiteStatement.bindLong(8, (long) musicItem2.getDownloadState());
        if (musicItem2.getThumbnailUrl() == null) {
            supportSQLiteStatement.bindNull(9);
        } else {
            supportSQLiteStatement.bindString(9, musicItem2.getThumbnailUrl());
        }
        if (musicItem2.getThumbnailPath() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, musicItem2.getThumbnailPath());
        }
        supportSQLiteStatement.bindLong(11, musicItem2.getVersion());
        supportSQLiteStatement.bindLong(12, musicItem2.isBuiltin() ? 1 : 0);
        if (musicItem2.getUpdateTime() == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindString(13, musicItem2.getUpdateTime());
        }
        supportSQLiteStatement.bindLong(14, (long) musicItem2.getPosition());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `source_music` SET `position` = ?,`music_id` = ?,`zh_name` = ?,`ch_name` = ?,`en_name` = ?,`file_url` = ?,`source_path` = ?,`download_state` = ?,`thumbnail_url` = ?,`thumbnail_path` = ?,`version` = ?,`builtin` = ?,`update_time` = ? WHERE `position` = ?";
    }
}
