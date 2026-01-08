package com.oplus.aiunit.vision;

import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class ir6 implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5611a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ ir6(int i, gr6 gr6) {
        this.f5611a = i;
        this.b = gr6;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (this.f5611a != ((Integer) obj).intValue()) {
            return Boolean.FALSE;
        }
        this.b.run();
        return Boolean.TRUE;
    }
}
