package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionInterceptor.kt */
/* loaded from: classes9.dex */
public abstract class tp4 implements hca<Bundle, Unit> {
    @Override // com.oplus.aiunit.vision.hca
    public final Unit a(zfi zfi) {
        Intrinsics.checkNotNullParameter(zfi, "chain");
        if (b(zfi.getParam())) {
            d(zfi);
        } else {
            c(zfi);
        }
        return Unit.INSTANCE;
    }

    public abstract boolean b(Bundle bundle);

    public void c(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.b(aVar.getParam());
    }

    public void d(hca.a<Bundle, Unit> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        aVar.proceed(aVar.getParam());
    }

    @Override // com.oplus.aiunit.vision.hca
    public void destroy() {
    }
}
