package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: ThemeDao_Impl.java */
/* loaded from: classes11.dex */
public final class a0m extends SharedSQLiteStatement {
    public a0m(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM source_theme WHERE builtin = 1";
    }
}
