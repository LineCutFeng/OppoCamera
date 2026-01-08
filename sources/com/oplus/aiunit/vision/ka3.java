package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInterceptors.kt */
/* loaded from: classes10.dex */
public final class ka3 implements hca<Bundle, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final sja f6244a;

    public ka3(sja sja) {
        Intrinsics.checkNotNullParameter(sja, "remoteModelLoader");
        this.f6244a = sja;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        sja sja = this.f6244a;
        boolean isReady = sja.isReady();
        Object obj = zfi.c;
        if (!isReady || sja.b()) {
            zfi.proceed(obj);
        } else {
            Pair<Boolean, Boolean> a2 = sja.a(true);
            boolean booleanValue = a2.component1().booleanValue();
            boolean booleanValue2 = a2.component2().booleanValue();
            if (booleanValue) {
                zfi.a(obj);
            } else if (booleanValue2) {
                zfi.proceed(obj);
            } else {
                zfi.b(obj);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.hca
    public final void destroy() {
    }
}
