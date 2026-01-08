package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d07;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedEglSource.kt */
/* loaded from: classes8.dex */
public final class dik implements d07 {

    /* renamed from: a  reason: collision with root package name */
    public final d07.a f3294a;

    public dik(d07.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "eglContext");
        this.f3294a = aVar;
    }

    @Override // com.oplus.aiunit.vision.d07
    public final d07.a a() {
        return this.f3294a;
    }

    @Override // com.oplus.aiunit.vision.d07
    public final void release() {
    }
}
