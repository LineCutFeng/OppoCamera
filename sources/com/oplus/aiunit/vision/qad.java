package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MtpLargeImageRequest.kt */
/* loaded from: classes8.dex */
public final class qad implements ecb<qja> {

    /* renamed from: a  reason: collision with root package name */
    public final pad f8887a;

    public qad(pad pad) {
        Intrinsics.checkNotNullParameter(pad, "mtpImage");
        this.f8887a = pad;
    }

    /* renamed from: a */
    public final qja e(fcb fcb) {
        Object obj;
        Unit unit;
        boolean z;
        pad pad = this.f8887a;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        try {
            Result.Companion companion = Result.Companion;
            byte[] g0 = pad.g0();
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
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.K("MtpLargeImageRequest", "Region decode fail e=" + r5.getMessage(), null);
        }
        return null;
    }
}
