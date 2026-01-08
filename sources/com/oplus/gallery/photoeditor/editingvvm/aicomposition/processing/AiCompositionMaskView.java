package com.oplus.gallery.photoeditor.editingvvm.aicomposition.processing;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.jy8;
import com.oplus.aiunit.vision.kdj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l9e;
import com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView2;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionMaskView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001f !B'\b\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000eR$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionMaskView;", "Landroid/view/View;", "Lcom/oplus/gallery/foundation/ui/gesture/GestureRecognizerView2$a;", "listener", "", "setSimpleGestureListener", "Landroid/graphics/RectF;", "rect", "setHollowRect", "", "enable", "setHollowEnable", "Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionMaskView$b;", "setOnSlideListener", "Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionMaskView$a;", "setOnLongPressListener", "", "value", "q", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "setCornerRadius", "(F)V", "cornerRadius", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", com.baidu.mapauto.auth.net.a.b, "b", "TouchState", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AiCompositionMaskView extends View {
    public static final PorterDuffXfermode r = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);

    /* renamed from: a  reason: collision with root package name */
    public final Paint f14719a;
    public final Paint b;
    public final RectF c;
    public final RectF d;
    public boolean e;
    public final ValueAnimator f;
    public int g;
    public boolean h;
    public TouchState i;
    public b j;
    public float k;
    public boolean l;
    public a m;
    public GestureRecognizerView2.a n;
    public boolean o;
    public final jy8 p;
    public float q;

    /* compiled from: AiCompositionMaskView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/processing/AiCompositionMaskView$TouchState;", "", "(Ljava/lang/String;I)V", "UNDEFINED", "SCALING", "SCROLLING", "CLICKING", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class TouchState extends Enum<TouchState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TouchState[] $VALUES;
        public static final TouchState UNDEFINED = new TouchState("UNDEFINED", 0);
        public static final TouchState SCALING = new TouchState("SCALING", 1);
        public static final TouchState SCROLLING = new TouchState("SCROLLING", 2);
        public static final TouchState CLICKING = new TouchState("CLICKING", 3);

        private static final /* synthetic */ TouchState[] $values() {
            return new TouchState[]{UNDEFINED, SCALING, SCROLLING, CLICKING};
        }

        static {
            TouchState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TouchState(String str, int i) {
        }

        public static EnumEntries<TouchState> getEntries() {
            return $ENTRIES;
        }

        public static TouchState valueOf(String str) {
            return (TouchState) Enum.valueOf(TouchState.class, str);
        }

        public static TouchState[] values() {
            return (TouchState[]) $VALUES.clone();
        }
    }

    /* compiled from: AiCompositionMaskView.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void d(MotionEvent motionEvent);

        void e();
    }

    /* compiled from: AiCompositionMaskView.kt */
    /* loaded from: classes10.dex */
    public interface b {
        void b();

        void c();
    }

    /* compiled from: AiCompositionMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class c implements l9e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ AiCompositionMaskView f14720a;
        public final /* synthetic */ Context b;

        /* compiled from: AiCompositionMaskView.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onScaleRotateBegin";
            }
        }

        /* compiled from: AiCompositionMaskView.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onScaleRotateEnd";
            }
        }

        public c(AiCompositionMaskView aiCompositionMaskView, Context context) {
            this.f14720a = aiCompositionMaskView;
            this.b = context;
        }

        @Override // com.oplus.aiunit.vision.kdj.b
        public final boolean d(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
            Intrinsics.checkNotNullParameter(kdj, "detector");
            GestureRecognizerView2.a aVar = this.f14720a.n;
            if (aVar == null || !aVar.d(f, f2, f3, f6, kdj)) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.f0a.a
        public final boolean g() {
            return false;
        }

        @Override // com.oplus.aiunit.vision.kdj.b
        public final boolean i(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
            kg8.c("MaskView", 3, a.INSTANCE);
            int color = this.b.getResources().getColor(R$color.picture3d_editor_background_editable_not, null);
            AiCompositionMaskView aiCompositionMaskView = this.f14720a;
            aiCompositionMaskView.g = color;
            aiCompositionMaskView.h = true;
            aiCompositionMaskView.invalidate();
            aiCompositionMaskView.i = TouchState.SCALING;
            aiCompositionMaskView.getParent().requestDisallowInterceptTouchEvent(true);
            GestureRecognizerView2.a aVar = aiCompositionMaskView.n;
            if (aVar == null || !aVar.f(f, f2, f3, f6)) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.kdj.b
        public final boolean j(float f, float f2, float f3, float f4, float f5, float f6, kdj kdj) {
            kg8.c("MaskView", 3, b.INSTANCE);
            GestureRecognizerView2.a aVar = this.f14720a.n;
            if (aVar == null || !aVar.b(f, f2, f3, f6)) {
                return false;
            }
            return true;
        }

        @Override // com.oplus.aiunit.vision.t5n.a
        public final boolean n(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            AiCompositionMaskView aiCompositionMaskView = this.f14720a;
            if (aiCompositionMaskView.i == TouchState.SCALING) {
                aiCompositionMaskView.h = false;
                aiCompositionMaskView.g = this.b.getResources().getColor(R$color.picture3d_editor_background_editable, null);
                aiCompositionMaskView.invalidate();
                GestureRecognizerView2.a aVar = aiCompositionMaskView.n;
                if (aVar != null) {
                    aVar.e(motionEvent.getX(), motionEvent.getY());
                }
            }
            if (aiCompositionMaskView.o) {
                a aVar2 = aiCompositionMaskView.m;
                if (aVar2 != null) {
                    aVar2.e();
                }
                aiCompositionMaskView.o = false;
            }
            aiCompositionMaskView.l = false;
            aiCompositionMaskView.i = TouchState.UNDEFINED;
            return true;
        }

        @Override // com.oplus.aiunit.vision.f0a.a
        public final boolean o() {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            AiCompositionMaskView aiCompositionMaskView = this.f14720a;
            aiCompositionMaskView.k = 0.0f;
            aiCompositionMaskView.l = false;
            aiCompositionMaskView.i = TouchState.CLICKING;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            AiCompositionMaskView aiCompositionMaskView = this.f14720a;
            a aVar = aiCompositionMaskView.m;
            if (aVar != null) {
                aVar.d(motionEvent);
            }
            aiCompositionMaskView.o = true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            AiCompositionMaskView aiCompositionMaskView = this.f14720a;
            if (aiCompositionMaskView.i == TouchState.SCALING) {
                GestureRecognizerView2.a aVar = aiCompositionMaskView.n;
                if (aVar != null) {
                    aVar.c(f, f2);
                }
                return true;
            } else if (!aiCompositionMaskView.d.contains(motionEvent2.getX(), motionEvent2.getY())) {
                return false;
            } else {
                if (Math.toDegrees((double) ((float) Math.atan2((double) Math.abs(f2), (double) Math.abs(f)))) > 70.0d) {
                    aiCompositionMaskView.k = 0.0f;
                    return false;
                }
                float f3 = aiCompositionMaskView.k + f;
                aiCompositionMaskView.k = f3;
                Context context = this.b;
                if (f3 < (-(context.getResources().getDisplayMetrics().density * 25.0f)) && !aiCompositionMaskView.l) {
                    if (aiCompositionMaskView.getLayoutDirection() == 1) {
                        b bVar = aiCompositionMaskView.j;
                        if (bVar != null) {
                            bVar.c();
                        }
                    } else {
                        b bVar2 = aiCompositionMaskView.j;
                        if (bVar2 != null) {
                            bVar2.b();
                        }
                    }
                    aiCompositionMaskView.l = true;
                    aiCompositionMaskView.k = 0.0f;
                } else if (aiCompositionMaskView.k > 25.0f * context.getResources().getDisplayMetrics().density && !aiCompositionMaskView.l) {
                    if (aiCompositionMaskView.getLayoutDirection() == 1) {
                        b bVar3 = aiCompositionMaskView.j;
                        if (bVar3 != null) {
                            bVar3.b();
                        }
                    } else {
                        b bVar4 = aiCompositionMaskView.j;
                        if (bVar4 != null) {
                            bVar4.c();
                        }
                    }
                    aiCompositionMaskView.l = true;
                    aiCompositionMaskView.k = 0.0f;
                }
                return true;
            }
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            this.f14720a.l = false;
            return false;
        }
    }

    /* compiled from: AiCompositionMaskView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$enable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[setHollowEnable] enable = " + this.$enable;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionMaskView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void a(AiCompositionMaskView aiCompositionMaskView, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(aiCompositionMaskView, "this$0");
        Intrinsics.checkNotNullParameter(valueAnimator, "it");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        aiCompositionMaskView.setCornerRadius(((Float) animatedValue).floatValue());
    }

    private final void setCornerRadius(float f) {
        this.q = f;
        invalidate();
    }

    public final void b(float f) {
        boolean z;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        if (this.q == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z && f >= 0.0f) {
            setCornerRadius(f);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f;
        valueAnimator.cancel();
        valueAnimator.removeAllListeners();
        this.j = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.c;
        Paint paint = this.f14719a;
        int saveLayer = canvas.saveLayer(rectF, paint);
        canvas.drawColor(this.g);
        if (this.e) {
            boolean z = this.h;
            RectF rectF2 = this.d;
            if (z) {
                canvas.drawRoundRect(rectF2, 0.0f, 0.0f, this.b);
            }
            paint.setXfermode(r);
            float f = this.q;
            if (f > 0.0f) {
                canvas.drawRoundRect(rectF2, f, f, paint);
            } else {
                canvas.drawRect(rectF2, paint);
            }
            paint.setXfermode(null);
            canvas.restoreToCount(saveLayer);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        RectF rectF = this.d;
        if (rectF.isEmpty()) {
            rectF.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return this.p.a(motionEvent);
    }

    public final void setHollowEnable(boolean z) {
        kg8.s("MaskView", 3, null, new d(z), 4);
        this.e = z;
        invalidate();
    }

    public final void setHollowRect(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rect");
        this.d.set(rectF);
        invalidate();
    }

    public final void setOnLongPressListener(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.m = aVar;
    }

    public final void setOnSlideListener(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        this.j = bVar;
    }

    public final void setSimpleGestureListener(GestureRecognizerView2.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        this.n = aVar;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AiCompositionMaskView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AiCompositionMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14719a = new Paint(5);
        Paint paint = new Paint(1);
        paint.setStrokeWidth(context.getResources().getDimension(R$dimen.photo_editor_ai_composition_maskview_hollow_shadow_width));
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(context.getResources().getColor(R$color.photo_editor_ai_composition_line_color, null));
        paint.setShadowLayer(paint.getStrokeWidth(), 0.0f, 0.0f, context.getResources().getColor(R$color.photo_editor_ai_composition_mask_line_color, null));
        this.b = paint;
        this.c = new RectF();
        this.d = new RectF();
        this.e = true;
        this.f = new ValueAnimator();
        this.g = context.getResources().getColor(R$color.picture3d_editor_background_editable, null);
        this.i = TouchState.UNDEFINED;
        this.p = new jy8(context, new c(this, context));
    }
}
