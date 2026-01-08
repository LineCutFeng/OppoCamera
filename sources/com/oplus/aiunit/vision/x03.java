package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: CaptionFontsDao_Impl.java */
/* loaded from: classes11.dex */
public final class x03 extends SharedSQLiteStatement {
    public x03(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM caption_fonts WHERE builtin = 1";
    }
}
