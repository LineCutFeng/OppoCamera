package com.oplus.aiunit.vision;

import android.content.ComponentName;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IIPCAbility.kt */
/* loaded from: classes9.dex */
public final class bca {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2306a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: IIPCAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<ComponentName> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ComponentName invoke() {
            return new ComponentName("com.oplus.camera", "com.oplus.camera.Camera");
        }
    }
}
