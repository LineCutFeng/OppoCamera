package com.oplus.aiunit.vision;

import androidx.annotation.WorkerThread;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IAvEffectUsage.kt */
/* loaded from: classes9.dex */
public interface d4a {

    /* compiled from: IAvEffectUsage.kt */
    /* loaded from: classes9.dex */
    public interface a {
        @WorkerThread
        void a(Object obj, String str);
    }

    @Override // com.oplus.aiunit.vision.p3a
    <T> T a(String str);

    int b();

    AvEffect c();

    void e(String str, a aVar);

    void f(Function1<? super mp6, Unit> function1);

    void g(Function1<? super mp6, Unit> function1);

    void h(String str, a aVar);
}
