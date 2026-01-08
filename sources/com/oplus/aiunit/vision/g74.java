package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import com.oplus.aiunit.vision.fg4;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class g74 extends fl implements b7a {
    public final Context b;
    public final g74 c = this;
    public hg4 d;

    /* compiled from: CollageAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ g74 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(g74 g74) {
            super(0);
            this.this$0 = g74;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLoad] sessions=" + this.this$0.d;
        }
    }

    /* compiled from: CollageAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ g74 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(g74 g74) {
            super(0);
            this.this$0 = g74;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onUnload] sessions=" + this.this$0.d;
        }
    }

    public g74(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        this.d = new hg4(this.b);
        kg8.C("CollageAbilityImpl", null, new a(this));
    }

    @Override // com.oplus.aiunit.vision.b7a
    public final gg4 R(fg4.a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "config");
        hg4 hg4 = this.d;
        if (hg4 != null) {
            Intrinsics.checkNotNullParameter(aVar, "config");
            EGLContext eGLContext = EGL14.EGL_NO_CONTEXT;
            EGLContext eGLContext2 = aVar.f4118a;
            if (Intrinsics.areEqual(eGLContext2, eGLContext) || eGLContext2.getNativeHandle() == 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                eGLContext2 = ((d07) hg4.c.getValue()).a().a();
            }
            ReentrantReadWriteLock.ReadLock readLock = hg4.e;
            readLock.lock();
            try {
                if (!hg4.b.get()) {
                    String uuid = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
                    gg4 gg4 = new gg4(uuid, aVar, new cx3(hg4.f5048a, new ig4(eGLContext2)), new jg4(hg4));
                    hg4.d.put(gg4.f4568a, gg4);
                    return gg4;
                }
            } finally {
                readLock.unlock();
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.b7a
    public final void e6(fg4 fg4) {
        Intrinsics.checkNotNullParameter(fg4, "session");
        hg4 hg4 = this.d;
        if (hg4 != null) {
            hg4.e6(fg4);
        }
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        kg8.C("CollageAbilityImpl", null, new b(this));
        hg4 hg4 = this.d;
        if (hg4 != null) {
            hg4.close();
        }
        this.d = null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
