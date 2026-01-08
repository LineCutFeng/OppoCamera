package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q6d;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class u6d implements q6d.h, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10679a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u6d(Object obj, Object obj2) {
        this.f10679a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.q6d.h
    public final void a() {
        q6d.g0(((v6d) this.f10679a).b, (fm6) this.b);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return ((IOTriFunction) this.f10679a).lambda$andThen$0((IOFunction) this.b, obj, obj2, obj3);
    }
}
