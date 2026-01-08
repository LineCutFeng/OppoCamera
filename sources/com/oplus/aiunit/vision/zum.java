package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: TransitionDao_Impl.java */
/* loaded from: classes11.dex */
public final class zum extends SharedSQLiteStatement {
    public zum(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM transition WHERE builtin = 1";
    }
}
