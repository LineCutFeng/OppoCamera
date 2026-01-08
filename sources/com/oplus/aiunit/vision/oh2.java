package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ByteArrayRegionDecoderRequester.kt */
/* loaded from: classes9.dex */
public final class oh2 implements bka {

    /* renamed from: a  reason: collision with root package name */
    public final ph2 f8051a;

    public oh2(ph2 ph2) {
        Intrinsics.checkNotNullParameter(ph2, "byteArrayResource");
        this.f8051a = ph2;
    }

    @Override // com.oplus.aiunit.vision.bka
    public final Object request() {
        Object obj;
        qja qja = null;
        try {
            Result.Companion companion = Result.Companion;
            this.f8051a.getClass();
            kg8.K("ByteArrayRegionDecoderRequester", "[request] byteArrayResource.data is null, so we return null.", null);
            obj = Result.m99constructorimpl(null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.K("ByteArrayRegionDecoderRequester", "[request] decode fail e=" + r2.getMessage(), null);
        }
        if (!Result.m105isFailureimpl(obj)) {
            qja = obj;
        }
        return qja;
    }
}
