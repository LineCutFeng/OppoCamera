package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.kxg;
import com.oplus.aiunit.vision.re5;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayCache.kt */
/* loaded from: classes9.dex */
public final class une<Overlay extends kxg> {

    /* renamed from: a  reason: collision with root package name */
    public final int f10898a;
    public final Function0<Overlay> b;
    public Pools.SynchronizedPool c;

    public une() {
        throw null;
    }

    public une(re5.f.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "createInvoker");
        this.f10898a = 7;
        this.b = aVar;
        this.c = new Pools.SynchronizedPool(7);
    }
}
