package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedImageRegionDecoderRequester.kt */
/* loaded from: classes9.dex */
public final class kik implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final qik f6336a;

    public kik(qik qik) {
        Intrinsics.checkNotNullParameter(qik, "sharedMediaResource");
        this.f6336a = qik;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final Object request() {
        qik qik = this.f6336a;
        String w = qik.f9008a.w();
        if (w == null) {
            w = "";
        }
        try {
            Result.Companion companion = Result.Companion;
            g52 f = c95.f(w);
            if (f == null) {
                return null;
            }
            ad2 ad2 = new ad2(w, Long.valueOf(qik.f9008a.m));
            Intrinsics.checkNotNullParameter(ad2, "tombstone");
            f.d = ad2;
            return f;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            n4c.b(c, new StringBuilder("request: Region decode fail "), "SharedImageRegionDecoderRequester", null);
            return null;
        }
    }
}
