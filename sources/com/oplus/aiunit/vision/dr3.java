package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;

/* compiled from: CloudSliceRuleDao_Impl.java */
/* loaded from: classes6.dex */
public final class dr3 extends SharedSQLiteStatement {
    public dr3(CloudPublicBase cloudPublicBase) {
        super(cloudPublicBase);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE FROM CloudSliceRule";
    }
}
