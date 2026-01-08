package com.oplus.aiunit.vision;

import androidx.room.RoomDatabase;
import com.heytap.shield.authcode.dao.AuthenticationDb;

/* compiled from: AuthenticationDao_Impl.java */
/* loaded from: classes6.dex */
public final class de1 implements zd1 {

    /* renamed from: a  reason: collision with root package name */
    public final RoomDatabase f3225a;
    public final ae1 b;

    public de1(AuthenticationDb authenticationDb) {
        this.f3225a = authenticationDb;
        this.b = new ae1(authenticationDb);
        new be1(authenticationDb);
        new ce1(authenticationDb);
    }
}
