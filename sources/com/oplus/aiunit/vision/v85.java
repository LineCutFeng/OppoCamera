package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class v85 implements yda, IOQuadFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11132a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v85(Object obj, Object obj2) {
        this.f11132a = obj;
        this.b = obj2;
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return ((IOQuadFunction) this.f11132a).lambda$andThen$0((IOFunction) this.b, obj, obj2, obj3, obj4);
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        kg8.I("DecodeUtils", "decode: crash file = " + que.b.a((String) this.f11132a) + " , options = " + g42.a((BitmapFactory.Options) this.b));
    }
}
