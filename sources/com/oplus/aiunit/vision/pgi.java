package com.oplus.aiunit.vision;

import com.arc.app.focusshot.ArcEngine;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RearPortraitBlurEngine.kt */
/* loaded from: classes10.dex */
public final class pgi {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f8499a = LazyKt.lazy(a.INSTANCE);

    /* compiled from: RearPortraitBlurEngine.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<ArcEngine> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ArcEngine invoke() {
            return new ArcEngine();
        }
    }
}
