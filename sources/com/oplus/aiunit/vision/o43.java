package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: CaptionStylesDao_Impl.java */
/* loaded from: classes11.dex */
public final class o43 extends SharedSQLiteStatement {
    public o43(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM caption_styles WHERE builtin = 1";
    }
}
