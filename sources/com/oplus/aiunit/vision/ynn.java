package com.oplus.aiunit.vision;

import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.xa8;
import com.oplus.aiunit.vision.zhc;
import com.oplus.gallery.cobox.assets.b;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WaterMarkFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ynn implements xa8 {

    /* compiled from: WaterMarkFrameProviderImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a implements xa8.a {

        /* renamed from: a  reason: collision with root package name */
        public Function1<? super xa8, Unit> f12638a;
        public Function2<? super xa8, ? super b, Unit> b;

        @Override // com.oplus.aiunit.vision.xa8.a
        public final void a(zhc.b bVar) {
            this.f12638a = bVar;
        }

        @Override // com.oplus.aiunit.vision.xa8.a
        public final void b(zhc.c cVar) {
            this.b = cVar;
        }
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final w58<?> a(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, RequestParamConstant.PARAM_KEY_TIME_OUT);
        return null;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final xa8.a b() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object c() {
        Result.Companion companion = Result.Companion;
        return Result.m99constructorimpl(Unit.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final Object d() {
        Result.Companion companion = Result.Companion;
        return Result.m99constructorimpl(Unit.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void e(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "focusPts");
    }

    @Override // com.oplus.aiunit.vision.wa8
    public final qyc getMetadata() {
        return qyc.a.f9213a;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean isReady() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final boolean stop() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.xa8
    public final void release() {
    }
}
