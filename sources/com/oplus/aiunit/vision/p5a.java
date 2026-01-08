package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.un1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: ICast.kt */
/* loaded from: classes9.dex */
public interface p5a {
    Unit A(t5a t5a, boolean z, boolean z2, Function0 function0);

    void B(y5a y5a);

    boolean p(int i);

    Unit q(t5a t5a);

    boolean r(t5a t5a, t5a t5a2);

    void s(un1.d dVar);

    Unit stopSearch();

    Object t(r5a r5a, Function3<? super Integer, ? super r5a, ? super String, Unit> function3, Continuation<? super Unit> continuation);

    boolean u();

    boolean v();

    Unit w(boolean z);

    void x(un1.b bVar);

    Object y(Continuation<? super Unit> continuation);

    Unit z(Continuation continuation);
}
