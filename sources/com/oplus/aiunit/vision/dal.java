package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;

/* compiled from: StickerItemDao_Impl.java */
/* loaded from: classes10.dex */
public final class dal extends SharedSQLiteStatement {
    public dal(StickerDatabase stickerDatabase) {
        super(stickerDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM sticker_item WHERE id == ?";
    }
}
