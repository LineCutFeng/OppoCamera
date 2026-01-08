package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.aca;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IPCAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class dha extends fl implements aca {
    public final dha b = this;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: IPCAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<cw2> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final cw2 invoke() {
            return new cw2();
        }
    }

    @Override // com.oplus.aiunit.vision.aca
    public final aca.a J0() {
        return (aca.a) this.c.getValue();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
