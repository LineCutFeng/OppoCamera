package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewAnimationProperties.kt */
/* loaded from: classes9.dex */
public interface j3a<T> {

    /* compiled from: PreviewAnimationProperties.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static <T> boolean a(j3a<T> j3a) {
            return !Intrinsics.areEqual(j3a.a(), j3a.getDefault());
        }
    }

    T a();

    T b();

    boolean c();

    T getDefault();
}
