package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: IStack.kt */
/* loaded from: classes10.dex */
public interface qma<T> {
    T a();

    boolean b();

    List<T> clear();

    boolean d();

    List<T> e();

    void g(Function1<? super T, Unit> function1);

    T peek();

    T pop();

    void push(T t);
}
