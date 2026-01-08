package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;

/* compiled from: SongDao_Impl.java */
/* loaded from: classes11.dex */
public final class q0l extends EntityDeletionOrUpdateAdapter<SongItem> {
    public q0l(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, SongItem songItem) {
        SongItem songItem2 = songItem;
        if (songItem2.getSongId() == null) {
            supportSQLiteStatement.bindNull(1);
        } else {
            supportSQLiteStatement.bindString(1, songItem2.getSongId());
        }
        supportSQLiteStatement.bindLong(2, (long) songItem2.getPosition());
        if (songItem2.getTag() == null) {
            supportSQLiteStatement.bindNull(3);
        } else {
            supportSQLiteStatement.bindString(3, songItem2.getTag());
        }
        if (songItem2.getSource() == null) {
            supportSQLiteStatement.bindNull(4);
        } else {
            supportSQLiteStatement.bindString(4, songItem2.getSource());
        }
        supportSQLiteStatement.bindLong(5, songItem2.getDuration());
        if (songItem2.getZhName() == null) {
            supportSQLiteStatement.bindNull(6);
        } else {
            supportSQLiteStatement.bindString(6, songItem2.getZhName());
        }
        if (songItem2.getChName() == null) {
            supportSQLiteStatement.bindNull(7);
        } else {
            supportSQLiteStatement.bindString(7, songItem2.getChName());
        }
        if (songItem2.getEnName() == null) {
            supportSQLiteStatement.bindNull(8);
        } else {
            supportSQLiteStatement.bindString(8, songItem2.getEnName());
        }
        supportSQLiteStatement.bindLong(9, (long) songItem2.getBuiltin());
        if (songItem2.getResourceUrl() == null) {
            supportSQLiteStatement.bindNull(10);
        } else {
            supportSQLiteStatement.bindString(10, songItem2.getResourceUrl());
        }
        if (songItem2.getResourcePath() == null) {
            supportSQLiteStatement.bindNull(11);
        } else {
            supportSQLiteStatement.bindString(11, songItem2.getResourcePath());
        }
        if (songItem2.getUpdateTime() == null) {
            supportSQLiteStatement.bindNull(12);
        } else {
            supportSQLiteStatement.bindString(12, songItem2.getUpdateTime());
        }
        if (songItem2.getThumbnailPath() == null) {
            supportSQLiteStatement.bindNull(13);
        } else {
            supportSQLiteStatement.bindString(13, songItem2.getThumbnailPath());
        }
        supportSQLiteStatement.bindLong(14, songItem2.getResourceSize());
        supportSQLiteStatement.bindLong(15, (long) songItem2.getNewResource());
        if (songItem2.getResourceHash() == null) {
            supportSQLiteStatement.bindNull(16);
        } else {
            supportSQLiteStatement.bindString(16, songItem2.getResourceHash());
        }
        if (songItem2.getThumbnailUrl() == null) {
            supportSQLiteStatement.bindNull(17);
        } else {
            supportSQLiteStatement.bindString(17, songItem2.getThumbnailUrl());
        }
        if (songItem2.getCategory() == null) {
            supportSQLiteStatement.bindNull(18);
        } else {
            supportSQLiteStatement.bindString(18, songItem2.getCategory());
        }
        supportSQLiteStatement.bindLong(19, (long) songItem2.getDownloadState());
        if (songItem2.getVersion() == null) {
            supportSQLiteStatement.bindNull(20);
        } else {
            supportSQLiteStatement.bindString(20, songItem2.getVersion());
        }
        if (songItem2.getSongId() == null) {
            supportSQLiteStatement.bindNull(21);
        } else {
            supportSQLiteStatement.bindString(21, songItem2.getSongId());
        }
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE OR ABORT `resource_song` SET `song_id` = ?,`position` = ?,`tag` = ?,`source` = ?,`duration` = ?,`zh_name` = ?,`ch_name` = ?,`en_name` = ?,`builtin` = ?,`resource_url` = ?,`resource_path` = ?,`update_time` = ?,`thumbnail_path` = ?,`resource_size` = ?,`new_resource` = ?,`resource_hash` = ?,`thumbnail_url` = ?,`category` = ?,`download_state` = ?,`version` = ? WHERE `song_id` = ?";
    }
}
