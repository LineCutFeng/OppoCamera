package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Cancelable.kt */
/* loaded from: classes9.dex */
public final class cy2 implements k5a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3040a;
    public gga b;

    public final void a() {
        synchronized (this) {
            if (!this.f3040a) {
                this.f3040a = true;
                gga gga = this.b;
                Unit unit = Unit.INSTANCE;
                if (gga != null) {
                    gga.onCancel();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.k5a
    public final void c(gga gga) {
        synchronized (this) {
            if (!Intrinsics.areEqual(this.b, gga)) {
                this.b = gga;
                if (this.f3040a && gga != null) {
                    Unit unit = Unit.INSTANCE;
                    gga.onCancel();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.k5a
    public final synchronized boolean isCancelled() {
        return this.f3040a;
    }
}
