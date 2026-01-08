package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MtpImageRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class nad implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final rad f7512a;

    public nad(rad rad) {
        Intrinsics.checkNotNullParameter(rad, "mtpResource");
        this.f7512a = rad;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final Object request() {
        Object obj;
        Unit unit;
        boolean z;
        rad rad = this.f7512a;
        try {
            Result.Companion companion = Result.Companion;
            byte[] g0 = rad.f9349a.g0();
            if (g0 != null) {
                Intrinsics.checkNotNull(g0);
                if (g0.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    int length = g0.length;
                    Intrinsics.checkNotNullParameter(g0, "data");
                    g52 g52 = new g52(g0, length);
                    pad pad = rad.f9349a;
                    ad2 ad2 = new ad2(pad.j, Long.valueOf(pad.m));
                    Intrinsics.checkNotNullParameter(ad2, "tombstone");
                    g52.d = ad2;
                    return g52;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 == null) {
            return null;
        }
        kg8.K("MtpImageRegionDecoder", "Region decode fail e=" + r6.getMessage(), null);
        return null;
    }
}
