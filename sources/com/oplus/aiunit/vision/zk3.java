package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudKeyValueDao_CloudShareBase_Impl.java */
/* loaded from: classes6.dex */
public final class zk3 extends SharedSQLiteStatement {
    public zk3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "delete from CloudKeyValue";
    }
}
