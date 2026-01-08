package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.Unit;

/* compiled from: IInterceptor.kt */
/* loaded from: classes9.dex */
public interface hca<Param, Result> {

    /* compiled from: IInterceptor.kt */
    /* loaded from: classes9.dex */
    public interface a<Param, Result> {
        void a(Param param);

        void b(Param param);

        void c(Bundle bundle);

        Param getParam();

        Unit proceed(Object obj);
    }

    Unit a(zfi zfi);

    void destroy();
}
