package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CacheStrategyContext.kt */
/* loaded from: classes9.dex */
public final class pv2 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8698a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final sn1 e;

    public pv2(h7a h7a, pba pba) {
        Unit unit;
        IDisplay p0;
        boolean z;
        boolean z2;
        sn1 sn1;
        IDisplay.a aVar;
        boolean z3;
        boolean z4 = true;
        this.d = true;
        IDisplay.a aVar2 = null;
        if (h7a != null) {
            Boolean l6 = h7a.l6("is_tablet", false);
            if (l6 != null) {
                z = l6.booleanValue();
            } else {
                z = false;
            }
            this.f8698a = z;
            Boolean l62 = h7a.l6("is_fold", false);
            if (l62 != null) {
                z2 = l62.booleanValue();
            } else {
                z2 = false;
            }
            this.b = z2;
            if (z2 && pba != null) {
                IDisplay p02 = pba.p0();
                if (p02 != null) {
                    aVar = p02.d();
                } else {
                    aVar = null;
                }
                if (!Intrinsics.areEqual(aVar, IDisplay.a.c.f14138a)) {
                    if (Intrinsics.areEqual(aVar, IDisplay.a.C0788a.f14136a)) {
                        z3 = true;
                        this.c = z3;
                    } else {
                        Intrinsics.areEqual(aVar, IDisplay.a.b.f14137a);
                    }
                }
                z3 = false;
                this.c = z3;
            }
            z4 = (z || z2) ? false : z4;
            this.d = z4;
            if (z4 || this.c) {
                sn1 = new u5f();
            } else {
                sn1 = new hsl();
            }
            this.e = sn1;
            kg8.b("CacheStrategyContext", 3, "init by device type");
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.e = new u5f();
            kg8.b("CacheStrategyContext", 3, "init by default strategy");
        }
        StringBuilder sb = new StringBuilder("init done, isTablet:");
        sb.append(this.f8698a);
        sb.append(", isFold:");
        sb.append(this.b);
        sb.append(", isNormalPhone:");
        sb.append(this.d);
        sb.append(", isFoldClosed:");
        sb.append(this.c);
        sb.append(", strategy:");
        sn1 sn12 = this.e;
        if (sn12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strategy");
            sn12 = null;
        }
        sb.append(sn12.getClass().getSimpleName());
        sb.append(", foldMode:");
        if (!(pba == null || (p0 = pba.p0()) == null)) {
            aVar2 = p0.d();
        }
        sb.append(aVar2);
        kg8.b("CacheStrategyContext", 3, sb.toString());
    }
}
