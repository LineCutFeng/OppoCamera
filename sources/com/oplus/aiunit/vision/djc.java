package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.oplus.andes.photos.kit.search.db.AndesRoomDatabase;

/* compiled from: MediaDataDao_Impl.java */
/* loaded from: classes7.dex */
public final class djc extends SharedSQLiteStatement {
    public djc(AndesRoomDatabase andesRoomDatabase) {
        super(andesRoomDatabase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM andes_index_status WHERE gallery_id = ?";
    }
}
