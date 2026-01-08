package com.oplus.gallery.business.renderer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.UiThread;
import com.oplus.aiunit.vision.aw5;
import com.oplus.aiunit.vision.bw5;
import com.oplus.aiunit.vision.fc5;
import com.oplus.aiunit.vision.hb3;
import com.oplus.aiunit.vision.k4k;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p9e;
import com.oplus.aiunit.vision.t9o;
import com.oplus.aiunit.vision.tx0;
import com.oplus.aiunit.vision.v9o;
import com.oplus.aiunit.vision.yba;
import com.oplus.aiunit.vision.zv5;
import com.oplus.channel.client.utils.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SfImageRenderer.kt */
/* loaded from: classes8.dex */
public final class SfImageRenderer extends zv5<TextureView, v9o> implements Drawable.Callback, yba {
    public v9o i;
    public Surface j;
    public fc5 k;
    public final SfImageRenderer$presentation$1 m;
    public int g = -1;
    public final AtomicBoolean h = new AtomicBoolean(false);
    public final d l = new d(this);

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends fc5 {
        public final /* synthetic */ SfImageRenderer b;

        public a(SfImageRenderer sfImageRenderer) {
            this.b = sfImageRenderer;
        }

        @Override // com.oplus.aiunit.vision.fc5
        public final void a() {
            SfImageRenderer sfImageRenderer = this.b;
            sfImageRenderer.getClass();
            sfImageRenderer.B(new bw5(sfImageRenderer));
            sfImageRenderer.A(a.INSTANCE);
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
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

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ SfImageRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SfImageRenderer sfImageRenderer, String str) {
            super(0);
            this.this$0 = sfImageRenderer;
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyHomeRecentEvent] Renderer index" + this.this$0.g + ", reason=" + this.$reason + " Receive key event reason recentApps in " + this.this$0;
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ SfImageRenderer this$0;

        /* compiled from: SfImageRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ float $contentDegree;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f) {
                super(0);
                this.$contentDegree = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onContentRotationChange] contentDegree=" + this.$contentDegree;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(SfImageRenderer sfImageRenderer) {
            super(1);
            this.this$0 = sfImageRenderer;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            kg8.i("SfImageRenderer", new a(f), 2);
            ViewGroup.LayoutParams layoutParams = this.this$0.m.getLayoutParams();
            if (layoutParams != null) {
                SfImageRenderer sfImageRenderer = this.this$0;
                sfImageRenderer.m.setPivotX(((float) layoutParams.width) * 0.5f);
                SfImageRenderer$presentation$1 sfImageRenderer$presentation$1 = sfImageRenderer.m;
                sfImageRenderer$presentation$1.setPivotY(((float) layoutParams.height) * 0.5f);
                sfImageRenderer$presentation$1.setRotation(f);
                if (((int) f) % 180 != 0) {
                    sfImageRenderer$presentation$1.setScaleX(((float) layoutParams.height) / ((float) layoutParams.width));
                    sfImageRenderer$presentation$1.setScaleY(((float) layoutParams.width) / ((float) layoutParams.height));
                    return;
                }
                sfImageRenderer$presentation$1.setScaleX(1.0f);
                sfImageRenderer$presentation$1.setScaleY(1.0f);
            }
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ SfImageRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SfImageRenderer sfImageRenderer) {
            super(0);
            this.this$0 = sfImageRenderer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[prepareContent] Renderer index" + this.this$0.g;
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ SfImageRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SfImageRenderer sfImageRenderer) {
            super(0);
            this.this$0 = sfImageRenderer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseContent] Renderer index" + this.this$0.g;
        }
    }

    /* compiled from: SfImageRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeDelayFrameCallback:";
        }
    }

    public SfImageRenderer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.m = new SfImageRenderer$presentation$1(this, context);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function3<Integer, View, tx0, Unit> E() {
        return new Function3<Integer, View, tx0, Unit>(this) { // from class: com.oplus.gallery.business.renderer.SfImageRenderer.e
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, View view, tx0 tx0) {
                invoke(num.intValue(), view, tx0);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, View view, tx0 tx0) {
                Intrinsics.checkNotNullParameter(view, "p1");
                Intrinsics.checkNotNullParameter(tx0, "p2");
                ((SfImageRenderer) this.receiver).g = i;
            }
        };
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void H(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        kg8.i("SfImageRenderer", new f(this), 2);
        super.H(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        t(null);
        kg8.i("SfImageRenderer", new g(this), 2);
        super.I(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        if (this.h.compareAndSet(true, false)) {
            P();
        }
        super.M(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.h.set(true);
        super.N(function1);
    }

    public final void O() {
        boolean z;
        if (this.i != null && this.j != null) {
            if (P()) {
                SfImageRenderer$presentation$1 sfImageRenderer$presentation$1 = this.m;
                if (sfImageRenderer$presentation$1.getAlpha() == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    sfImageRenderer$presentation$1.setAlpha(1.0f);
                }
                a aVar = new a(this);
                kg8.i("SfImageRenderer", new k4k(2), 2);
                Q();
                this.k = aVar;
                Choreographer instance = Choreographer.getInstance();
                Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
                Intrinsics.checkNotNullParameter(instance, "<this>");
                Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = 2;
                hb3 hb3 = new hb3(intRef, aVar, instance);
                instance.postFrameCallback(hb3);
                aVar.f4074a = hb3;
                return;
            }
            Q();
            B(new aw5(this));
            A(b.INSTANCE);
        }
    }

    public final boolean P() {
        Boolean bool;
        boolean z;
        v9o v9o = this.i;
        if (v9o == null) {
            return false;
        }
        Surface surface = this.j;
        if (surface != null) {
            boolean z2 = true;
            t9o t9o = v9o.f11160a;
            if (t9o != null) {
                z = t9o.g();
            } else {
                z = true;
            }
            if (!z) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                if (t9o != null) {
                    t9o.a(surface);
                }
            } else {
                z2 = false;
            }
            bool = Boolean.valueOf(z2);
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @UiThread
    public final void Q() {
        fc5 fc5 = this.k;
        if (fc5 != null) {
            kg8.i("SfImageRenderer", h.INSTANCE, 2);
            Choreographer instance = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(instance, "getInstance(...)");
            Intrinsics.checkNotNullParameter(instance, "<this>");
            Intrinsics.checkNotNullParameter(fc5, "delay");
            Choreographer.FrameCallback frameCallback = fc5.f4074a;
            if (frameCallback != null) {
                instance.removeFrameCallback(frameCallback);
            }
            this.k = null;
        }
    }

    /* renamed from: R */
    public final void t(v9o v9o) {
        if (!Intrinsics.areEqual(this.i, v9o)) {
            v9o v9o2 = this.i;
            if (v9o2 != null) {
                v9o2.b = null;
            }
            this.i = v9o;
            if (v9o != null) {
                this.b.invoke(Integer.valueOf(v9o.getIntrinsicWidth()), Integer.valueOf(v9o.getIntrinsicHeight()));
                SfImageRenderer$presentation$1 sfImageRenderer$presentation$1 = this.m;
                sfImageRenderer$presentation$1.getLayoutParams().width = v9o.getIntrinsicWidth();
                sfImageRenderer$presentation$1.getLayoutParams().height = v9o.getIntrinsicHeight();
                Float valueOf = Float.valueOf(v9o.c);
                d dVar = this.l;
                dVar.invoke((d) valueOf);
                v9o.b = dVar;
                O();
                return;
            }
            B(new aw5(this));
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final void a() {
        t(null);
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getHeight() {
        v9o v9o = this.i;
        if (v9o != null) {
            return v9o.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getWidth() {
        v9o v9o = this.i;
        if (v9o != null) {
            return v9o.getIntrinsicWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        this.m.invalidate();
    }

    @Override // com.oplus.aiunit.vision.yba
    public final void j(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.i("SfImageRenderer", new c(this, str), 2);
        if ("recentapps".equals(str)) {
            this.h.set(true);
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object k() {
        return this.i;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        Intrinsics.checkNotNullParameter(runnable, "what");
        this.m.scheduleDrawable(drawable, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Intrinsics.checkNotNullParameter(drawable, "who");
        Intrinsics.checkNotNullParameter(runnable, "what");
        this.m.unscheduleDrawable(drawable, runnable);
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.m;
    }
}
