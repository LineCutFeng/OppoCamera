package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TraversalCondition.kt */
/* loaded from: classes10.dex */
public final class j1n {
    public static final j1n b = new j1n(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Boolean> f5719a;

    /* compiled from: TraversalCondition.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.TRUE;
        }
    }

    public j1n(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "condition");
        this.f5719a = function0;
    }
}
