package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q6d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class r6d implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q6d.b f9301a;
    public final /* synthetic */ int b;

    public /* synthetic */ r6d(q6d.b bVar, int i) {
        this.f9301a = bVar;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        q6d q6d = q6d.this;
        q6d.k0();
        if (this.b == 0) {
            z = true;
        } else {
            z = false;
        }
        b7d.c("2006024001", new z6d(z, 0, q6d.e0));
        return Unit.INSTANCE;
    }
}
