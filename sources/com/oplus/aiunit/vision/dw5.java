package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.aiunit.vision.dw5;
import com.oplus.channel.client.utils.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DrawableRendererWrapper.kt */
/* loaded from: classes8.dex */
public abstract class dw5<RenderTarget, RenderContent> extends zv5<RenderTarget, RenderContent> {
    public final zv5<RenderTarget, RenderContent> g;
    public final String h;
    public Function0<String> i;

    /* compiled from: DrawableRendererWrapper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<p9e, Unit> {
        public static final a INSTANCE = new a();

        public a() {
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

    /* compiled from: DrawableRendererWrapper.kt */
    /* loaded from: classes8.dex */
    public static final class d implements xae {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dw5<RenderTarget, RenderContent> f3444a;

        /* compiled from: DrawableRendererWrapper.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<xae, Unit> {
            final /* synthetic */ boolean $isValid;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(1);
                this.$isValid = z;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(xae xae) {
                invoke(xae);
                return Unit.INSTANCE;
            }

            public final void invoke(xae xae) {
                Intrinsics.checkNotNullParameter(xae, "it");
                xae.a(this.$isValid);
            }
        }

        public d(dw5<RenderTarget, RenderContent> dw5) {
            this.f3444a = dw5;
        }

        @Override // com.oplus.aiunit.vision.xae
        public final void a(boolean z) {
            this.f3444a.B(new a(z));
        }
    }

    public dw5(zv5<RenderTarget, RenderContent> zv5) {
        Intrinsics.checkNotNullParameter(zv5, "wrappedRenderer");
        this.g = zv5;
        this.h = super.D() + zv5.D();
        this.i = zv5.C();
        cw5 cw5 = new p9e() { // from class: com.oplus.aiunit.vision.cw5
            @Override // com.oplus.aiunit.vision.p9e
            public final void onContentChanged() {
                dw5 dw5 = dw5.this;
                Intrinsics.checkNotNullParameter(dw5, "this$0");
                dw5.A(dw5.a.INSTANCE);
            }
        };
        zv5.z(new d(this));
        zv5.y(cw5);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function0<String> C() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final String D() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function3<Integer, View, tx0, Unit> E() {
        return new Function3<Integer, View, tx0, Unit>(this) { // from class: com.oplus.aiunit.vision.dw5.b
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
                ((dw5) this.receiver).O(i, view, tx0);
            }
        };
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function2<RectF, Rect, Unit> F() {
        return new Function2<RectF, Rect, Unit>(this) { // from class: com.oplus.aiunit.vision.dw5.c
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Rect rect) {
                invoke(rectF, rect);
                return Unit.INSTANCE;
            }

            public final void invoke(RectF rectF, Rect rect) {
                Intrinsics.checkNotNullParameter(rectF, "p0");
                Intrinsics.checkNotNullParameter(rect, "p1");
                dw5 dw5 = (dw5) this.receiver;
                dw5.getClass();
                Intrinsics.checkNotNullParameter(rectF, "visibleArea");
                Intrinsics.checkNotNullParameter(rect, "displayArea");
                Function2<RectF, Rect, Unit> F = dw5.g.F();
                if (F != null) {
                    F.invoke(rectF, rect);
                }
            }
        };
    }

    @Override // com.oplus.aiunit.vision.zv5
    public void H(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.g.H(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.g.I(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void J() {
        this.g.J();
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void K(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.i = function0;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void L(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "value");
        this.g.L(function2);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.g.M(function1);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        this.g.N(function1);
    }

    public void O(int i, View view, tx0 tx0) {
        Intrinsics.checkNotNullParameter(view, "parent");
        Intrinsics.checkNotNullParameter(tx0, "animationControl");
        Function3<Integer, View, tx0, Unit> E = this.g.E();
        if (E != null) {
            E.invoke(Integer.valueOf(i), view, tx0);
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final void a() {
        this.g.a();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getHeight() {
        return this.g.getHeight();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getWidth() {
        return this.g.getWidth();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public RenderContent k() {
        return this.g.k();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public void t(RenderContent rendercontent) {
        this.g.t(rendercontent);
    }

    @Override // com.oplus.aiunit.vision.p7a
    public RenderTarget v() {
        return this.g.v();
    }
}
