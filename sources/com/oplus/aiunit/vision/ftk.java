package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photopager.renderer.SkImageView;
import com.oplus.gallery.photopager.renderer.content.tile.TileDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SkImageRenderer.kt */
/* loaded from: classes10.dex */
public final class ftk extends zv5<SkImageView, Drawable> {
    public final SkImageView g;
    public Drawable h;
    public final RectF i = new RectF();
    public final Rect j = new Rect();
    public final b k = new b(this);

    /* compiled from: SkImageRenderer.kt */
    /* loaded from: classes10.dex */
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

    /* compiled from: SkImageRenderer.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<RectF, Rect, Unit> {
        final /* synthetic */ ftk this$0;

        /* compiled from: SkImageRenderer.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ Rect $displayArea;
            final /* synthetic */ RectF $visibleArea;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(RectF rectF, Rect rect) {
                super(0);
                this.$visibleArea = rectF;
                this.$displayArea = rect;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onUpdateRendererAreaChanged] visibleArea: " + this.$visibleArea + ", displayArea: " + this.$displayArea;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ftk ftk) {
            super(2);
            this.this$0 = ftk;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Rect rect) {
            invoke(rectF, rect);
            return Unit.INSTANCE;
        }

        public final void invoke(RectF rectF, Rect rect) {
            Intrinsics.checkNotNullParameter(rectF, "visibleArea");
            Intrinsics.checkNotNullParameter(rect, "displayArea");
            n85.e("SkImageRenderer", new a(rectF, rect));
            this.this$0.i.set(rectF);
            this.this$0.j.set(rect);
            this.this$0.O();
        }
    }

    public ftk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SkImageView skImageView = new SkImageView(context, null, 0, 14);
        skImageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.g = skImageView;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function2<RectF, Rect, Unit> F() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void H(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Drawable drawable = this.h;
        if (drawable == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        if (!(drawable instanceof Animatable) && (drawable instanceof TileDrawable)) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.oplus.gallery.photopager.renderer.content.tile.TileDrawable");
            ((TileDrawable) drawable).l(0);
        }
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Drawable drawable = this.h;
        if (drawable instanceof Animatable) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.Animatable");
            ((Animatable) drawable).stop();
        } else if (drawable instanceof TileDrawable) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.oplus.gallery.photopager.renderer.content.tile.TileDrawable");
            ((TileDrawable) drawable).k();
        }
        t(null);
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        AnimatedImageDrawable animatedImageDrawable;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Drawable drawable = this.h;
        if (drawable instanceof AnimatedImageDrawable) {
            animatedImageDrawable = (AnimatedImageDrawable) drawable;
        } else {
            animatedImageDrawable = null;
        }
        if (animatedImageDrawable != null) {
            animatedImageDrawable.setRepeatCount(-1);
        }
        Drawable drawable2 = this.h;
        if (drawable2 instanceof Animatable) {
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.Animatable");
            ((Animatable) drawable2).start();
        } else if (drawable2 instanceof TileDrawable) {
            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type com.oplus.gallery.photopager.renderer.content.tile.TileDrawable");
            ((TileDrawable) drawable2).l(1);
        }
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Drawable drawable = this.h;
        if (drawable instanceof Animatable) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.Animatable");
            ((Animatable) drawable).stop();
        } else if (drawable instanceof TileDrawable) {
            Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type com.oplus.gallery.photopager.renderer.content.tile.TileDrawable");
            ((TileDrawable) drawable).l(0);
        }
        function1.invoke(Boolean.TRUE);
    }

    public final void O() {
        TileDrawable tileDrawable;
        Drawable drawable = this.h;
        if (drawable instanceof TileDrawable) {
            tileDrawable = (TileDrawable) drawable;
        } else {
            tileDrawable = null;
        }
        if (tileDrawable != null) {
            tileDrawable.o(this.j);
            tileDrawable.n(this.i);
        }
        Drawable drawable2 = this.h;
        if (drawable2 != null) {
            drawable2.setBounds(new Rect(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight()));
        }
    }

    /* renamed from: P */
    public final void t(Drawable drawable) {
        Unit unit;
        if (!Intrinsics.areEqual(this.h, drawable)) {
            this.h = drawable;
            if (drawable != null) {
                drawable.setBounds(this.c);
                Function2<? super Integer, ? super Integer, Unit> function2 = this.b;
                if (function2 != null) {
                    function2.invoke(Integer.valueOf(drawable.getIntrinsicWidth()), Integer.valueOf(drawable.getIntrinsicHeight()));
                }
            }
            Drawable drawable2 = this.h;
            SkImageView skImageView = this.g;
            skImageView.setContent(drawable2);
            skImageView.invalidate();
            if (this.h != null) {
                O();
                B(new bw5(this));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                B(new aw5(this));
            }
            A(a.INSTANCE);
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getHeight() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getWidth() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object k() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final void a() {
    }
}
