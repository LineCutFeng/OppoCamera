package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.oplus.channel.client.utils.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SfVideoRenderer.kt */
@SourceDebugExtension({"SMAP\nSfVideoRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SfVideoRenderer.kt\ncom/oplus/gallery/photopager/renderer/SfVideoRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,227:1\n1#2:228\n*E\n"})
/* loaded from: classes10.dex */
public final class l4k extends zv5<SurfaceView, mcn> implements Drawable.Callback {
    public final b h;
    public final SurfaceView i;
    public mcn j;
    public final SurfaceControl.Transaction g = new SurfaceControl.Transaction();
    public final a k = new a(this);

    /* compiled from: SfVideoRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ l4k this$0;

        /* compiled from: SfVideoRenderer.kt */
        /* renamed from: com.oplus.aiunit.vision.l4k$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0300a extends Lambda implements Function0<String> {
            final /* synthetic */ mcn $videoDrawable;
            final /* synthetic */ l4k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0300a(l4k l4k, mcn mcn) {
                super(0);
                this.this$0 = l4k;
                this.$videoDrawable = mcn;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onVideoInfoChanged] " + this.this$0.f.invoke() + ", INFO_SIZE_CHANGED, set fixed surface size: " + this.$videoDrawable.getIntrinsicWidth() + 'x' + this.$videoDrawable.getIntrinsicHeight();
            }
        }

        /* compiled from: SfVideoRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<p9e, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p9e p9e) {
                invoke(p9e);
                return Unit.INSTANCE;
            }

            public final void invoke(p9e p9e) {
                Intrinsics.checkNotNullParameter(p9e, "it");
                p9e.onContentChanged();
            }
        }

        /* compiled from: SfVideoRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ l4k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(l4k l4k) {
                super(0);
                this.this$0 = l4k;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("[onVideoInfoChanged] "), this.this$0.f.invoke(), ", INFO_VIDEO_RENDERING_START, mark as content valid");
            }
        }

        /* compiled from: SfVideoRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onVideoInfoChanged] INFO_UNSPECIFIED_REASON, new implementation of VideoDrawable?";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l4k l4k) {
            super(1);
            this.this$0 = l4k;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            if (i == 1) {
                l4k l4k = this.this$0;
                mcn mcn = l4k.j;
                if (mcn != null) {
                    n85.b("SfVideoRenderer", new C0300a(l4k, mcn));
                    l4k.i.getHolder().setFixedSize(mcn.getIntrinsicWidth(), mcn.getIntrinsicHeight());
                    Function2<? super Integer, ? super Integer, Unit> function2 = l4k.b;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(mcn.getIntrinsicWidth()), Integer.valueOf(mcn.getIntrinsicHeight()));
                    }
                    l4k.A(b.INSTANCE);
                }
            } else if (i != 2) {
                n85.g("SfVideoRenderer", d.INSTANCE);
            } else {
                n85.b("SfVideoRenderer", new c(this.this$0));
                l4k l4k2 = this.this$0;
                l4k2.getClass();
                l4k2.B(new bw5(l4k2));
                l4k.O(this.this$0, 1.0f);
            }
        }
    }

    /* compiled from: SfVideoRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class b implements SurfaceHolder.Callback2 {

        /* renamed from: a  reason: collision with root package name */
        public mcn f6615a;
        public final /* synthetic */ l4k b;

        /* compiled from: SfVideoRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $height;
            final /* synthetic */ int $width;
            final /* synthetic */ l4k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(l4k l4k, int i, int i2) {
                super(0);
                this.this$0 = l4k;
                this.$width = i;
                this.$height = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[surfaceChanged] " + this.this$0.f.invoke() + ", surface size: " + this.$width + 'x' + this.$height;
            }
        }

        /* compiled from: SfVideoRenderer.kt */
        /* renamed from: com.oplus.aiunit.vision.l4k$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0301b extends Lambda implements Function0<String> {
            final /* synthetic */ l4k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0301b(l4k l4k) {
                super(0);
                this.this$0 = l4k;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("[surfaceCreated] "), this.this$0.f.invoke(), ", bind surface");
            }
        }

        /* compiled from: SfVideoRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ l4k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(l4k l4k) {
                super(0);
                this.this$0 = l4k;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return vdo.a(new StringBuilder("[surfaceDestroyed] "), this.this$0.f.invoke(), ", unbind surface");
            }
        }

        public b(l4k l4k) {
            this.b = l4k;
        }

        public final void a() {
            mcn mcn;
            mcn mcn2 = this.f6615a;
            l4k l4k = this.b;
            if (!Intrinsics.areEqual(mcn2, l4k.j)) {
                Surface surface = l4k.i.getHolder().getSurface();
                mcn mcn3 = this.f6615a;
                if (mcn3 != null) {
                    Intrinsics.checkNotNullExpressionValue(surface, "surface");
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    mcn3.f(surface);
                }
                this.f6615a = l4k.j;
                if (surface.isValid() && (mcn = this.f6615a) != null) {
                    Intrinsics.checkNotNullExpressionValue(surface, "surface");
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    mcn.e(surface);
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            n85.b("SfVideoRenderer", new a(this.b, i2, i3));
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            l4k l4k = this.b;
            l4k.O(l4k, 0.0f);
            mcn mcn = this.f6615a;
            if (mcn != null) {
                Surface surface = surfaceHolder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "holder.surface");
                Intrinsics.checkNotNullParameter(surface, "surface");
                mcn.e(surface);
            }
            n85.b("SfVideoRenderer", new C0301b(l4k));
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            l4k l4k = this.b;
            n85.b("SfVideoRenderer", new c(l4k));
            mcn mcn = this.f6615a;
            if (mcn != null) {
                Surface surface = surfaceHolder.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "holder.surface");
                Intrinsics.checkNotNullParameter(surface, "surface");
                mcn.f(surface);
            }
            l4k.getClass();
            l4k.B(new aw5(l4k));
        }

        @Override // android.view.SurfaceHolder.Callback2
        public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            mcn mcn = this.f6615a;
            if (mcn != null) {
                mcn.d();
            }
        }
    }

    public l4k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        b bVar = new b(this);
        this.h = bVar;
        SurfaceView surfaceView = new SurfaceView(context);
        surfaceView.getHolder().addCallback(bVar);
        this.i = surfaceView;
    }

    public static final void O(l4k l4k, float f) {
        SurfaceControl surfaceControl = l4k.i.getSurfaceControl();
        if (surfaceControl != null) {
            if (!surfaceControl.isValid()) {
                surfaceControl = null;
            }
            if (surfaceControl != null) {
                n85.d("SfVideoRenderer", new m4k(f));
                l4k.g.setAlpha(surfaceControl, f).apply();
                return;
            }
        }
        n85.g("SfVideoRenderer", new n4k(f));
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void H(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (this.j == null) {
            n85.c("SfVideoRenderer", "[prepare] " + this.f.invoke() + ", content isn't setup yet", null);
            Unit unit = Unit.INSTANCE;
        }
        mcn mcn = this.j;
        if (mcn != null) {
            mcn.g(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (this.j == null) {
            n85.c("SfVideoRenderer", "[release] " + this.f.invoke() + ", content isn't setup yet", null);
            Unit unit = Unit.INSTANCE;
        }
        mcn mcn = this.j;
        if (mcn != null) {
            mcn.h(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (this.j == null) {
            n85.c("SfVideoRenderer", "[start] " + this.f.invoke() + ", content isn't setup yet", null);
            Unit unit = Unit.INSTANCE;
        }
        mcn mcn = this.j;
        if (mcn != null) {
            mcn.i(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (this.j == null) {
            n85.c("SfVideoRenderer", "[stop] " + this.f.invoke() + ", content isn't setup yet", null);
            Unit unit = Unit.INSTANCE;
        }
        mcn mcn = this.j;
        if (mcn != null) {
            mcn.j(function1);
        }
    }

    /* renamed from: P */
    public final void t(mcn mcn) {
        if (!Intrinsics.areEqual(this.j, mcn)) {
            mcn mcn2 = this.j;
            if (mcn2 != null) {
                mcn2.f7124a = null;
            }
            if (mcn2 != null) {
                mcn2.setCallback(null);
            }
            this.j = mcn;
            if (mcn != null) {
                mcn.f7124a = this.k;
            }
            if (mcn != null) {
                mcn.setCallback(this);
            }
            B(new aw5(this));
            this.i.setBackground(this.j);
            this.h.a();
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final void a() {
        t(null);
        this.h.a();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getHeight() {
        mcn mcn = this.j;
        if (mcn != null) {
            return mcn.a();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getWidth() {
        mcn mcn = this.j;
        if (mcn != null) {
            return mcn.c();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "who");
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object k() {
        return this.j;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        Intrinsics.checkNotNullParameter(runnable, "what");
        this.i.scheduleDrawable(drawable, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        Intrinsics.checkNotNullParameter(runnable, "what");
        this.i.unscheduleDrawable(drawable, runnable);
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.i;
    }
}
