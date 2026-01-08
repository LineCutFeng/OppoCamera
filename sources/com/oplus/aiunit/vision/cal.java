package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;

/* compiled from: StickerItemDao_Impl.java */
/* loaded from: classes10.dex */
public final class cal extends SharedSQLiteStatement {
    public cal(StickerDatabase stickerDatabase) {
        super(stickerDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "UPDATE sticker_item SET request_time = 0 WHERE id == ?";
    }
}
