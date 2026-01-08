package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.aiunit.vision.jca;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionInterpolateStrategy.kt */
/* loaded from: classes10.dex */
public final class mx implements wx0 {
    public static final COUIMoveEaseInterpolator b = new COUIMoveEaseInterpolator();

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f7360a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: AiCompositionInterpolateStrategy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<jca.a> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final jca.a invoke() {
            COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = mx.b;
            return new jca.a(500, mx.b);
        }
    }

    @Override // com.oplus.aiunit.vision.wx0
    public final jca a(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "operation");
        return (jca.a) this.f7360a.getValue();
    }
}
