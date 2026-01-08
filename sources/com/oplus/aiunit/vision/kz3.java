package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zw3;
import com.oplus.gallery.cobox.systemdependencies.asset.b;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExportReply.kt */
/* loaded from: classes8.dex */
public final class kz3 implements yi7 {

    /* renamed from: a  reason: collision with root package name */
    public final qi7 f6553a;
    public final Function1<xi7, Unit> b;
    public Function1<? super zi7, Unit> c = hz3.INSTANCE;
    public Function1<? super Float, Unit> d = jz3.INSTANCE;
    public Function1<? super b, ? extends Map<String, ? extends Object>> e = iz3.INSTANCE;
    public boolean f;
    public boolean g;
    public boolean h;
    public float i;

    public kz3(qi7 qi7, zw3.b bVar) {
        Intrinsics.checkNotNullParameter(qi7, "options");
        Intrinsics.checkNotNullParameter(bVar, "onExportFinished");
        this.f6553a = qi7;
        this.b = bVar;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> */
    @Override // com.oplus.aiunit.vision.xi7
    public final Function1<Float, Unit> a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yi7
    public final boolean b() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final void c(j94 j94) {
        Intrinsics.checkNotNullParameter(j94, "<set-?>");
        this.d = j94;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final void cancel() {
        this.h = true;
    }

    @Override // com.oplus.aiunit.vision.yi7
    public final void d() {
        this.f = true;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final void e(i94 i94) {
        Intrinsics.checkNotNullParameter(i94, "<set-?>");
        this.e = i94;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final void f(k94 k94) {
        Intrinsics.checkNotNullParameter(k94, "<set-?>");
        this.c = k94;
    }

    @Override // com.oplus.aiunit.vision.yi7
    public final void g(zi7 zi7) {
        Intrinsics.checkNotNullParameter(zi7, "result");
        this.c.invoke(zi7);
        Unit unit = Unit.INSTANCE;
        this.g = true;
        this.b.invoke(this);
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final qi7 getOptions() {
        return this.f6553a;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final float getProgress() {
        return this.i;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: kotlin.jvm.functions.Function1<? super com.oplus.gallery.cobox.systemdependencies.asset.b, ? extends java.util.Map<java.lang.String, ? extends java.lang.Object>>, kotlin.jvm.functions.Function1<com.oplus.gallery.cobox.systemdependencies.asset.b, java.util.Map<java.lang.String, java.lang.Object>> */
    @Override // com.oplus.aiunit.vision.xi7
    public final Function1<b, Map<String, Object>> h() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final boolean isCancelled() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.xi7
    public final boolean isCompleted() {
        return this.g;
    }
}
