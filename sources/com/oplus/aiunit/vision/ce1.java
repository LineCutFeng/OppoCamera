package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.shield.authcode.dao.AuthenticationDb;

/* compiled from: AuthenticationDao_Impl.java */
/* loaded from: classes6.dex */
public final class ce1 extends SharedSQLiteStatement {
    public ce1(AuthenticationDb authenticationDb) {
        super(authenticationDb);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE from a_e";
    }
}
