package com.oplus.aiunit.vision;

import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;
import com.oplus.gallery.videoeditorpage.resource.room.entity.VideoAudioItem;

/* compiled from: VideoAudioDao_Impl.java */
/* loaded from: classes11.dex */
public final class tbn extends EntityDeletionOrUpdateAdapter<VideoAudioItem> {
    public tbn(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.sqlite.db.SupportSQLiteStatement, java.lang.Object] */
    @Override // androidx.room.EntityDeletionOrUpdateAdapter
    public final void bind(SupportSQLiteStatement supportSQLiteStatement, VideoAudioItem videoAudioItem) {
        supportSQLiteStatement.bindLong(1, (long) videoAudioItem.getId());
    }

    @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM `resource_video_audio` WHERE `_id` = ?";
    }
}
