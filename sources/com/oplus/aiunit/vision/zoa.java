package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: IUpdate.kt */
/* loaded from: classes4.dex */
public interface zoa {

    /* compiled from: IUpdate.kt */
    /* loaded from: classes4.dex */
    public static final class a {
        public static void a(zoa zoa, String str, Float f) {
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(f, "value");
            zoa.a(f, str);
        }
    }

    void a(Object obj, String str);

    void b(v93 v93, String str, Float f, int i);
}
