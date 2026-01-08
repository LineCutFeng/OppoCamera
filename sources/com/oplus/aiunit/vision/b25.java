package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CvInpaintingImpl.kt */
/* loaded from: classes10.dex */
public final class b25 {

    /* renamed from: a  reason: collision with root package name */
    public static final b25 f2193a = new b25();
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* compiled from: CvInpaintingImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<a25> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a25 invoke() {
            return new a25();
        }
    }
}
