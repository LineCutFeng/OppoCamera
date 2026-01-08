package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;

/* compiled from: CloudTransferRecordEntityDao_CloudShareBase_Impl.java */
/* loaded from: classes6.dex */
public final class kw3 extends SharedSQLiteStatement {
    public kw3(CloudDataBase cloudDataBase) {
        super(cloudDataBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM CloudTransferRecordEntity WHERE data < ? ";
    }
}
