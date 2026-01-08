package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IBusSubscriber.kt */
/* loaded from: classes9.dex */
public interface z4a {
    List e(String str);

    @MainThread
    gmd f(String str, Function1 function1);

    gmd g(String str);

    @MainThread
    <T> void h(String str, Function1<? super T, Unit> function1);

    @MainThread
    <T, R> void i(String str, gmd<R> gmd, Function1<? super T, Unit> function1);

    @MainThread
    <R> void m(String str, gmd<R> gmd);

    @MainThread
    <T> void n(String str, mna mna, Function1<? super T, Unit> function1);
}
