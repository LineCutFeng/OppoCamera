package com.oplus.gallery.photopager.renderer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.n85;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* compiled from: SkImageView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001R.\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/photopager/renderer/SkImageView;", "Landroid/view/View;", "Landroid/graphics/drawable/Drawable;", "value", com.baidu.mapauto.auth.net.a.b, "Landroid/graphics/drawable/Drawable;", "getContent", "()Landroid/graphics/drawable/Drawable;", "setContent", "(Landroid/graphics/drawable/Drawable;)V", "content", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class SkImageView extends View {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f15194a;

    /* compiled from: SkImageView.kt */
    @DebugMetadata(c = "com.oplus.gallery.photopager.renderer.SkImageView$invalidateDrawable$1", f = "SkImageView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        int label;
        final /* synthetic */ SkImageView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Drawable drawable, SkImageView skImageView, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$drawable = drawable;
            this.this$0 = skImageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$drawable, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$drawable, this.this$0.getContent())) {
                    this.this$0.invalidate();
                } else {
                    SkImageView.super.invalidateDrawable(this.$drawable);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SkImageView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $roomHeight;
        final /* synthetic */ int $roomWidth;
        final /* synthetic */ SkImageView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SkImageView skImageView, int i, int i2) {
            super(0);
            this.this$0 = skImageView;
            this.$roomWidth = i;
            this.$roomHeight = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Drawable content = this.this$0.getContent();
            int i = 0;
            int intrinsicWidth = content != null ? content.getIntrinsicWidth() : 0;
            if (intrinsicWidth < 0) {
                i = this.$roomWidth;
            } else if (intrinsicWidth != 0) {
                Drawable content2 = this.this$0.getContent();
                if (content2 != null) {
                    content2.getIntrinsicHeight();
                }
                this.this$0.getClass();
                i = (int) (((float) intrinsicWidth) * 1.0f);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SkImageView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $roomHeight;
        final /* synthetic */ int $roomWidth;
        final /* synthetic */ SkImageView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SkImageView skImageView, int i, int i2) {
            super(0);
            this.this$0 = skImageView;
            this.$roomHeight = i;
            this.$roomWidth = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Drawable content = this.this$0.getContent();
            int i = 0;
            int intrinsicHeight = content != null ? content.getIntrinsicHeight() : 0;
            if (intrinsicHeight < 0) {
                i = this.$roomHeight;
            } else if (intrinsicHeight != 0) {
                Drawable content2 = this.this$0.getContent();
                if (content2 != null) {
                    content2.getIntrinsicWidth();
                }
                this.this$0.getClass();
                i = (int) (((float) intrinsicHeight) * 1.0f);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SkImageView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $widthMeasureSpec;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i) {
            super(0);
            this.$widthMeasureSpec = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(View.MeasureSpec.getSize(this.$widthMeasureSpec));
        }
    }

    /* compiled from: SkImageView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        final /* synthetic */ int $heightMeasureSpec;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i) {
            super(0);
            this.$heightMeasureSpec = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(View.MeasureSpec.getSize(this.$heightMeasureSpec));
        }
    }

    /* compiled from: SkImageView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ SkImageView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SkImageView skImageView) {
            super(0);
            this.this$0 = skImageView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onMeasure] content size: ");
            Drawable content = this.this$0.getContent();
            int i = 0;
            sb.append(content != null ? content.getIntrinsicWidth() : 0);
            sb.append('x');
            Drawable content2 = this.this$0.getContent();
            if (content2 != null) {
                i = content2.getIntrinsicHeight();
            }
            sb.append(i);
            sb.append(", measured size: ");
            sb.append(this.this$0.getMeasuredWidth());
            sb.append('x');
            sb.append(this.this$0.getMeasuredHeight());
            return sb.toString();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkImageView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Drawable getContent() {
        return this.f15194a;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Job unused = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new a(drawable, this, null), 2, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Drawable drawable = this.f15194a;
        if (drawable != null) {
            if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
                z = true;
            } else {
                z = false;
            }
            drawable.getIntrinsicWidth();
            drawable.getIntrinsicHeight();
            getWidth();
            getHeight();
            if (z) {
                drawable.getBounds().set(0, 0, getWidth(), getHeight());
                drawable.draw(canvas);
                return;
            }
            drawable.getBounds().set(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            canvas.scale(1.0f, 1.0f);
            canvas.translate(mz4.a((float) drawable.getIntrinsicWidth(), 1.0f, (float) getWidth(), 2.0f), (((float) getHeight()) - (((float) drawable.getIntrinsicHeight()) * 1.0f)) / 2.0f);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        Function0 function0;
        Function0 function02;
        int i3;
        int i4;
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 0 || mode2 == Integer.MIN_VALUE || mode2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            function02 = new b(this, size, size2);
            function0 = new c(this, size2, size);
        } else {
            function02 = new d(i);
            function0 = new e(i2);
        }
        int mode3 = View.MeasureSpec.getMode(i);
        if (mode3 == Integer.MIN_VALUE || mode3 == 0) {
            i3 = ((Number) function02.invoke()).intValue();
        } else if (mode3 != 1073741824) {
            i3 = View.MeasureSpec.getSize(i);
        } else {
            i3 = View.MeasureSpec.getSize(i);
        }
        int mode4 = View.MeasureSpec.getMode(i2);
        if (mode4 == Integer.MIN_VALUE || mode4 == 0) {
            i4 = ((Number) function0.invoke()).intValue();
        } else if (mode4 != 1073741824) {
            i4 = View.MeasureSpec.getSize(i2);
        } else {
            i4 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(i3, i4);
        n85.b("SkImageView", new f(this));
    }

    public final void setContent(Drawable drawable) {
        if (!Intrinsics.areEqual(this.f15194a, drawable)) {
            Drawable drawable2 = this.f15194a;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.f15194a = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            requestLayout();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SkImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SkImageView(android.content.Context r2, android.util.AttributeSet r3, int r4, int r5) {
        /*
            r1 = this;
            r0 = r5 & 2
            if (r0 == 0) goto L_0x0005
            r3 = 0
        L_0x0005:
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L_0x000b
            r4 = r0
        L_0x000b:
            java.lang.String r5 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.renderer.SkImageView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
