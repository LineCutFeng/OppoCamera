package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fg4;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSessionImpl.kt */
/* loaded from: classes9.dex */
public final class gg4 implements fg4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f4568a;
    public final cx3 b;
    public final Function1<fg4, Unit> c;
    public final AtomicBoolean d = new AtomicBoolean(false);

    public gg4(String str, fg4.a aVar, cx3 cx3, jg4 jg4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(aVar, "config");
        Intrinsics.checkNotNullParameter(cx3, "cobox");
        Intrinsics.checkNotNullParameter(jg4, "onClosed");
        this.f4568a = str;
        this.b = cx3;
        this.c = jg4;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.d.compareAndSet(false, true)) {
            v44 v44 = this.b.b;
            v44.d.release();
            cj.g("CoEcs", null, new t44(v44));
            this.c.invoke(this);
        }
    }

    @Override // com.oplus.aiunit.vision.fg4
    public final String getId() {
        return this.f4568a;
    }
}
