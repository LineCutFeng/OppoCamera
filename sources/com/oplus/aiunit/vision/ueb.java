package com.oplus.aiunit.vision;

import java.security.KeyPair;
import java.util.Date;

/* compiled from: KeyPairContainer.java */
/* loaded from: classes.dex */
public final class ueb {

    /* renamed from: a  reason: collision with root package name */
    public final KeyPair f10773a;
    public final Date b;

    public ueb(KeyPair keyPair, Date date) {
        this.f10773a = keyPair;
        this.b = date;
    }

    public final boolean a() {
        Date date = this.b;
        if (date == null || System.currentTimeMillis() <= date.getTime()) {
            return false;
        }
        return true;
    }
}
