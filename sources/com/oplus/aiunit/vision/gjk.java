package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class gjk extends fl implements ema {
    public final Context b;
    public final gjk c = this;
    public final Lazy d = LazyKt.lazy(b.INSTANCE);
    public final Lazy e = LazyKt.lazy(new a(this));
    public final Lazy f = LazyKt.lazy(c.INSTANCE);

    /* compiled from: SharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<emb> {
        final /* synthetic */ gjk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gjk gjk) {
            super(0);
            this.this$0 = gjk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final emb invoke() {
            return new emb(this.this$0.b);
        }
    }

    /* compiled from: SharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ijd> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ijd invoke() {
            if (h01.c()) {
                return null;
            }
            return new ijd();
        }
    }

    /* compiled from: SharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<l6k> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final l6k invoke() {
            return new l6k();
        }
    }

    public gjk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.ema
    public final sca c1() {
        return (sca) this.e.getValue();
    }

    @Override // com.oplus.aiunit.vision.ema
    public final gea c4() {
        return (gea) this.d.getValue();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ijd ijd;
        gea c4 = c4();
        if (c4 instanceof ijd) {
            ijd = (ijd) c4;
        } else {
            ijd = null;
        }
        if (ijd != null) {
            ijd.close();
        }
        sca c1 = c1();
        if (c1 instanceof emb) {
            emb emb = (emb) c1;
        }
        zla zla = (zla) this.f.getValue();
        if (zla instanceof l6k) {
            l6k l6k = (l6k) zla;
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }
}
