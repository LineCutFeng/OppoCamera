package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.aiunit.vision.pv5;
import com.oplus.gallery.cobox.solutions.LayoutOrientation;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentDraggingManager.kt */
/* loaded from: classes8.dex */
public final class ey3 {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Float> f3891a;
    public final Function0<Float> b;
    public final Function0<Float> c;
    public final Function0<Long> d;
    public final Function0<k38> e;
    public final Function0<LayoutOrientation> f;
    public final Function0<qa7> g;
    public final Function2<Float, Float, PointF> h;
    public final Function0<Set<ra7>> i;
    public final Function2<Float, Float, ra7> j;
    public final Function0<Unit> k;
    public ra7 l;
    public pv5 m = pv5.b.m;

    public ey3(wrm wrm, xrm xrm, yrm yrm, zrm zrm, asm asm, bsm bsm, csm csm, dsm dsm, esm esm, urm urm, vrm vrm) {
        Intrinsics.checkNotNullParameter(wrm, "onGetAssetShownAlpha");
        Intrinsics.checkNotNullParameter(xrm, "onGetAssetHiddenAlpha");
        Intrinsics.checkNotNullParameter(yrm, "onGetAssetDraggingAlpha");
        Intrinsics.checkNotNullParameter(zrm, "onGetTimestamp");
        Intrinsics.checkNotNullParameter(asm, "onGetLayoutSize");
        Intrinsics.checkNotNullParameter(bsm, "onGetLayoutOrientation");
        Intrinsics.checkNotNullParameter(csm, "onGetEntities");
        Intrinsics.checkNotNullParameter(dsm, "onMapToLayout");
        Intrinsics.checkNotNullParameter(esm, "onGetAssetPlaceholderEntities");
        Intrinsics.checkNotNullParameter(urm, "onGetHoveredEntity");
        Intrinsics.checkNotNullParameter(vrm, "onPositionExchanged");
        this.f3891a = wrm;
        this.b = xrm;
        this.c = yrm;
        this.d = zrm;
        this.e = asm;
        this.f = bsm;
        this.g = csm;
        this.h = dsm;
        this.i = esm;
        this.j = urm;
        this.k = vrm;
    }

    public final <T> T a(Function1<? super pv5, ? extends T> function1) {
        pv5 pv5 = this.m;
        ra7 ra7 = this.l;
        if (!Intrinsics.areEqual(pv5.f8701a, ra7)) {
            pv5.f8701a = ra7;
        }
        Function0<qa7> function0 = this.g;
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        pv5.h = function0;
        Function2<Float, Float, PointF> function2 = this.h;
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        pv5.i = function2;
        Function0<Float> function02 = this.c;
        Intrinsics.checkNotNullParameter(function02, "<set-?>");
        pv5.d = function02;
        Function0<Float> function03 = this.f3891a;
        Intrinsics.checkNotNullParameter(function03, "<set-?>");
        pv5.b = function03;
        Function0<Float> function04 = this.b;
        Intrinsics.checkNotNullParameter(function04, "<set-?>");
        pv5.c = function04;
        Function0<k38> function05 = this.e;
        Intrinsics.checkNotNullParameter(function05, "<set-?>");
        pv5.f = function05;
        Function0<LayoutOrientation> function06 = this.f;
        Intrinsics.checkNotNullParameter(function06, "<set-?>");
        pv5.g = function06;
        Function0<Long> function07 = this.d;
        Intrinsics.checkNotNullParameter(function07, "<set-?>");
        pv5.e = function07;
        Function0<Set<ra7>> function08 = this.i;
        Intrinsics.checkNotNullParameter(function08, "<set-?>");
        pv5.j = function08;
        Function2<Float, Float, ra7> function22 = this.j;
        Intrinsics.checkNotNullParameter(function22, "<set-?>");
        pv5.k = function22;
        Function0<Unit> function09 = this.k;
        Intrinsics.checkNotNullParameter(function09, "<set-?>");
        pv5.l = function09;
        return (T) function1.invoke(pv5);
    }
}
