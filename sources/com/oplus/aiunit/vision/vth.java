package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUISpringInterpolator;
import com.oplus.aiunit.vision.jca;
import com.oplus.aiunit.vision.zw0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PreviewInterpolatorStrategy.kt */
/* loaded from: classes11.dex */
public final class vth implements wx0 {

    /* renamed from: a  reason: collision with root package name */
    public final ma5 f11413a = new ma5();
    public final tth b = new tth();
    public final COUISpringInterpolator c = new COUISpringInterpolator(0.8d, 0.0d);
    public final uth d = new uth(this);

    @Override // com.oplus.aiunit.vision.wx0
    public final jca a(zw0 zw0) {
        Intrinsics.checkNotNullParameter(zw0, "animateOperation");
        if (Intrinsics.areEqual(zw0, zw0.l.h)) {
            return new jca.a(250, this.b);
        }
        boolean areEqual = Intrinsics.areEqual(zw0, zw0.o.h);
        COUISpringInterpolator cOUISpringInterpolator = this.c;
        if (areEqual) {
            return new jca.a(600, cOUISpringInterpolator);
        }
        if (Intrinsics.areEqual(zw0, zw0.m.h)) {
            return new jca.a(500, cOUISpringInterpolator);
        }
        boolean areEqual2 = Intrinsics.areEqual(zw0, zw0.e.h);
        uth uth = this.d;
        if (areEqual2) {
            return new jca.a(700, uth);
        }
        if (Intrinsics.areEqual(zw0, zw0.a.h)) {
            return new jca.a(620, uth);
        }
        return this.f11413a.a(zw0);
    }
}
