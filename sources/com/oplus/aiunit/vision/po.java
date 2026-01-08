package com.oplus.aiunit.vision;

import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.ky8;
import com.oplus.aiunit.vision.mne;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class po implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ qo f8584a;

    public /* synthetic */ po(qo qoVar) {
        this.f8584a = qoVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        boolean z;
        int i;
        float f;
        qo qoVar = this.f8584a;
        Intrinsics.checkNotNullParameter(qoVar, "this$0");
        ygc ygc = qoVar.l;
        hkh hkh = qoVar.i;
        oc7.b(ygc, hkh);
        one one = qoVar.t;
        boolean a2 = one.a();
        one one2 = qoVar.u;
        boolean a3 = one2.a();
        mne mne = qoVar.v;
        mne.a aVar = mne.f7247a;
        boolean z2 = aVar.f;
        mne.a aVar2 = mne.f7247a;
        if (z2) {
            z = false;
        } else {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - aVar.d;
            long j2 = aVar.e;
            if (currentAnimationTimeMillis < j2) {
                float f2 = ((float) currentAnimationTimeMillis) / ((float) j2);
                Interpolator interpolator = mne.b;
                if (interpolator == null) {
                    f = bhj.a(f2);
                } else {
                    f = interpolator.getInterpolation(f2);
                }
                float f3 = aVar.f7248a;
                aVar.b = kw5.a(aVar.c, f3, f, f3);
            } else {
                aVar2.b = aVar2.c;
                aVar2.f = true;
            }
            z = true;
        }
        hkh.c = one.f8127a.c;
        hkh.d = one.b.c;
        hkh.f5123a = one2.f8127a.c;
        hkh.b = one2.b.c;
        hkh.e = aVar2.b;
        if (a2 || a3 || z) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i | 0;
        Intrinsics.checkNotNullParameter(hkh, "<this>");
        Intrinsics.checkNotNullParameter(ygc, TypedValues.AttributesType.S_TARGET);
        hkh.g.getClass();
        Intrinsics.checkNotNullParameter(hkh, "pose");
        ygc.reset();
        ygc.t0(hkh.c, hkh.d);
        ygc.Q(hkh.f5123a, hkh.b);
        ygc.s(hkh.e, 0.0f, 0.0f);
        Intrinsics.checkNotNullExpressionValue(ygc, "dest ?: Matrix.obtain())….angle, 0f, 0f)\n        }");
        akd.d(ygc, qoVar.o);
        ky8 ky8 = (ky8) qoVar;
        ky8.a aVar3 = ky8.a.AUTO_ANIM;
        ved<ky8.a> ved = ky8.D;
        if (!(!ved.a(aVar3)) && ky8.q() && !ved.a(ky8.a.SNAPBACK_POSITION)) {
            a aVar4 = ky8.o;
            if (aVar4.h() <= ((float) ky8.g.f9220a) && aVar4.i() >= ((float) ky8.g.c) && aVar4.j() <= ((float) ky8.g.b)) {
                aVar4.g();
                int i3 = ky8.g.d;
            }
        }
        ux0 ux0 = qoVar.c;
        ux0.getClass();
        boolean z3 = false;
        ux0.f11010a = UInt.m194constructorimpl(UInt.m194constructorimpl(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i2, 0), 1)) | UInt.m194constructorimpl(ux0.f11010a << 1));
        int a4 = ux0.a();
        py0 py0 = qoVar.d;
        if (a4 == 1) {
            py0.f8738a.invoke(qoVar);
        } else if (a4 == 2) {
            py0.b.invoke(qoVar);
        } else if (a4 == 3) {
            py0.c.invoke(qoVar);
        }
        int a5 = ux0.a();
        if (a5 == 1 || a5 == 2) {
            z3 = true;
        }
        if (z3) {
            qoVar.s("frameCallback");
        }
        qoVar.e.invoke(qoVar);
    }
}
