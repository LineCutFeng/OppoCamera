package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.videoeditorpage.resource.room.VideoEditorSourceDatabase;

/* compiled from: TextTranslateDao_Impl.java */
/* loaded from: classes11.dex */
public final class ayl extends SharedSQLiteStatement {
    public ayl(VideoEditorSourceDatabase videoEditorSourceDatabase) {
        super(videoEditorSourceDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM text_translate WHERE text_id = ?";
    }
}
