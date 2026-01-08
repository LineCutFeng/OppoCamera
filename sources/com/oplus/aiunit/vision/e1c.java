package com.oplus.aiunit.vision;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* compiled from: LottieCompositionFactory.java */
/* loaded from: classes.dex */
public final class e1c implements Callable<n1c<y0c>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ InputStream f3509a;
    public final /* synthetic */ String b = null;

    public e1c(ByteArrayInputStream byteArrayInputStream) {
        this.f3509a = byteArrayInputStream;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final n1c<y0c> call() {
        return a1c.c(this.f3509a, this.b);
    }
}
