package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: SongDao_Impl.java */
/* loaded from: classes11.dex */
public final class s0l extends SharedSQLiteStatement {
    public s0l(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM resource_song WHERE builtin = 1";
    }
}
