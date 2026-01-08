package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudIOFileRoomDao_CloudShareBase_Impl.java */
/* loaded from: classes6.dex */
public final class aj3 extends SharedSQLiteStatement {
    public aj3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE from cloudIOFile";
    }
}
