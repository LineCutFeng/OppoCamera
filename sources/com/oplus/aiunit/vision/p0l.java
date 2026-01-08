package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.bean.SongItem;

/* compiled from: SongDao_Impl.java */
/* loaded from: classes11.dex */
public final class p0l extends EntityDeletionOrUpdateAdapter<SongItem> {
    public p0l(VideoEditorSourceDatabase videoEditorSourceDatabase) {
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
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM `resource_song` WHERE `song_id` = ?";
    }
}
