package com.oplus.aiunit.vision;

import androidx.room.SharedSQLiteStatement;
import com.heytap.shield.authcode.dao.AuthenticationDb;

/* compiled from: AuthenticationDao_Impl.java */
/* loaded from: classes6.dex */
public final class be1 extends SharedSQLiteStatement {
    public be1(AuthenticationDb authenticationDb) {
        super(authenticationDb);
    }

    @Override // androidx.room.SharedSQLiteStatement
    public final String createQuery() {
        return "DELETE from a_e WHERE a_e.uid = (?)AND a_e.capability_name = (?)AND a_e.auth_code = (?)";
    }
}
