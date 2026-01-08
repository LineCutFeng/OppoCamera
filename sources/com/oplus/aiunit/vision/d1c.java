package com.oplus.aiunit.vision;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class d1c implements Callable<n1c<y0c>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f3083a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;

    public d1c(WeakReference weakReference, Context context, int i, String str) {
        this.f3083a = weakReference;
        this.b = context;
        this.c = i;
        this.d = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final n1c<y0c> call() {
        Context context = (Context) this.f3083a.get();
        if (context == null) {
            context = this.b;
        }
        return a1c.e(context, this.c, this.d);
    }
}
