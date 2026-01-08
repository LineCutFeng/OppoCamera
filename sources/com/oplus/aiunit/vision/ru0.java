package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;

/* compiled from: AndesPrivateDao_Impl.java */
/* loaded from: classes7.dex */
public final class ru0 extends SharedSQLiteStatement {
    public ru0(AndesRoomDatabase andesRoomDatabase) {
        super(andesRoomDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM andes_private_entry WHERE type = ? AND value = ?";
    }
}
