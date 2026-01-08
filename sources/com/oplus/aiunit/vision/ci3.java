package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudIOFileRoomDao_CloudPublicBase_Impl.java */
/* loaded from: classes6.dex */
public final class ci3 extends SharedSQLiteStatement {
    public ci3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE from cloudIOFile WHERE module=?";
    }
}
