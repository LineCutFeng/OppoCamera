package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewTreeObserver;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayerSfVideoRenderer.kt */
/* loaded from: classes8.dex */
public final class ek extends dw5<SurfaceView, mcn> implements k8a, vja, sha, SurfaceHolder.Callback, yba, ViewTreeObserver.OnWindowFocusChangeListener {
    public Boolean j;
    public boolean k;
    public mcn l;
    public final SurfaceView m;
    public boolean n;
    public volatile boolean o;

    /* compiled from: AVPlayerSfVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "shouldDelay:shouldDelayPrepareContent not set,set default value true";
        }
    }

    /* compiled from: AVPlayerSfVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Boolean $value;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Boolean bool) {
            super(0);
            this.$value = bool;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setShouldDelayPrepareContent = " + this.$value;
        }
    }

    /* compiled from: AVPlayerSfVideoRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ ek this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ek ekVar) {
            super(0);
            this.this$0 = ekVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            AVPlayer aVPlayer;
            AVPlayer aVPlayer2;
            ek ekVar = this.this$0;
            if (ekVar.n) {
                mcn mcn = ekVar.l;
                oj ojVar = null;
                oj ojVar2 = mcn instanceof oj ? (oj) mcn : null;
                if (!(ojVar2 == null || (aVPlayer2 = ojVar2.b) == null)) {
                    aVPlayer2.f.f();
                }
                mcn mcn2 = this.this$0.l;
                if (mcn2 instanceof oj) {
                    ojVar = (oj) mcn2;
                }
                if (ojVar != null && (aVPlayer = ojVar.b) != null) {
                    aVPlayer.y(true);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ek(Context context) {
        super(new l4k(context));
        SurfaceHolder holder;
        Intrinsics.checkNotNullParameter(context, "context");
        SurfaceView surfaceView = (SurfaceView) this.g.v();
        surfaceView.setVisibility(4);
        this.m = surfaceView;
        surfaceView = !(surfaceView instanceof SurfaceView) ? null : surfaceView;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.addCallback(this);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void H(Function1<? super Boolean, Unit> function1) {
        Unit unit;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        mcn mcn = this.l;
        if (mcn != null) {
            if (Q()) {
                mcn.g(function1);
            } else {
                super.H(function1);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("AVPlayerSfVideoRenderer", 3, vdo.a(new StringBuilder("[prepare] "), this.i.invoke(), ", content isn't setup yet"), null);
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Unit unit;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        mcn mcn = this.l;
        if (mcn != null) {
            if (Q()) {
                mcn.h(function1);
            } else {
                super.I(function1);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("AVPlayerSfVideoRenderer", 3, vdo.a(new StringBuilder("[release] "), this.i.invoke(), ", content isn't setup yet"), null);
            function1.invoke(Boolean.TRUE);
        }
        r(null);
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.k = true;
        if (Q()) {
            if (this.k) {
                super.t(this.l);
            } else {
                super.t(null);
            }
        }
        super.M(function1);
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        super.N(function1);
        this.k = false;
        if (!Q()) {
            return;
        }
        if (this.k) {
            super.t(this.l);
        } else {
            super.t(null);
        }
    }

    /* renamed from: P */
    public final void t(mcn mcn) {
        this.l = mcn;
        if (!Q()) {
            super.t(this.l);
        } else if (this.k) {
            super.t(this.l);
        } else {
            super.t(null);
        }
    }

    public final boolean Q() {
        Boolean bool = this.j;
        if (bool != null) {
            return bool.booleanValue();
        }
        kg8.c("AVPlayerSfVideoRenderer", 3, a.INSTANCE);
        r(Boolean.TRUE);
        return true;
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
        oj ojVar;
        mcn mcn = this.l;
        if (mcn instanceof oj) {
            ojVar = (oj) mcn;
        } else {
            ojVar = null;
        }
        if (ojVar != null) {
            oj.k(ojVar);
        }
    }

    @Override // com.oplus.aiunit.vision.sha
    public final void i(int i) {
        SurfaceView surfaceView = this.m;
        if (surfaceView.getVisibility() != i) {
            surfaceView.setVisibility(i);
        }
    }

    @Override // com.oplus.aiunit.vision.yba
    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        this.n = true;
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final Object k() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
        this.n = true;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        if (z && this.n) {
            this.n = false;
        }
    }

    @Override // com.oplus.aiunit.vision.k8a
    public final void r(Boolean bool) {
        if (!Intrinsics.areEqual(this.j, bool)) {
            if (this.j == null || bool == null) {
                this.j = bool;
                kg8.c("AVPlayerSfVideoRenderer", 3, new b(bool));
                return;
            }
            throw new IllegalStateException("setShouldDelayPrepareContent:only can be set one time");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        if (!this.o) {
            this.o = true;
            this.m.getViewTreeObserver().addOnWindowFocusChangeListener(this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
        qi8.b("AVPlayerSfVideoRenderer.surfaceDestroyed", new c(this));
        if (this.o) {
            if (this.m.getViewTreeObserver().isAlive()) {
                this.m.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
            }
            this.o = false;
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        oj ojVar;
        if (z) {
            mcn mcn = this.l;
            if (mcn instanceof oj) {
                ojVar = (oj) mcn;
            } else {
                ojVar = null;
            }
            if (ojVar != null) {
                oj.k(ojVar);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.dw5, com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.k8a
    public final Boolean w() {
        return this.j;
    }
}
