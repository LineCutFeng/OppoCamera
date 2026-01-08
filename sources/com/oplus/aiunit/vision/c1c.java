package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.concurrent.Callable;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class c1c implements Callable<n1c<y0c>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f2619a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public c1c(Context context, String str, String str2) {
        this.f2619a = context;
        this.b = str;
        this.c = str2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final n1c<y0c> call() {
        return a1c.b(this.f2619a, this.b, this.c);
    }
}
