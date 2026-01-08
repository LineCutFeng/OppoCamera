package com.oplus.aiunit.vision;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class nz6 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f7843a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public /* synthetic */ nz6(WeakReference weakReference, Context context, int i, String str) {
        this.f7843a = weakReference;
        this.b = context;
        this.c = i;
        this.d = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Context context = (Context) this.f7843a.get();
        if (context == null) {
            context = this.b;
        }
        return sz6.e(context, this.c, this.d);
    }
}
