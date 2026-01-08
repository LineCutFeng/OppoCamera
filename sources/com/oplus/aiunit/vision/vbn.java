package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: VideoAudioDao_Impl.java */
/* loaded from: classes11.dex */
public final class vbn extends SharedSQLiteStatement {
    public vbn(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM resource_video_audio WHERE file_path LIKE ?";
    }
}
