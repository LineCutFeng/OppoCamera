package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.cast.CastType;

/* compiled from: ICastDevice.kt */
/* loaded from: classes9.dex */
public interface t5a {

    /* compiled from: ICastDevice.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static String a(t5a t5a) {
            return "(castType=" + t5a.c() + ", name=" + t5a.getName() + ", uniqueKey=" + t5a.b() + ", lastConnected=" + t5a.a() + ')';
        }
    }

    boolean a();

    String b();

    CastType c();

    String d();

    String getName();
}
