package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvTrackCompositor.kt */
/* loaded from: classes9.dex */
public final class ki1 implements e4a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ fh1 f6325a;

    public ki1(fh1 fh1) {
        this.f6325a = fh1;
    }

    @Override // com.oplus.aiunit.vision.e4a
    public final void a(Object obj, String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        fh1 fh1 = this.f6325a;
        fh1.getClass();
        Intrinsics.checkNotNullParameter(str, "key");
        synchronized (fh1.d) {
            fh1.g.put(str, obj);
            fh1.b = System.currentTimeMillis();
            Unit unit = Unit.INSTANCE;
        }
    }
}
