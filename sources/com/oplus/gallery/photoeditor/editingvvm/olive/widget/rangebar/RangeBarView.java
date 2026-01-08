package com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.state.DrawableStateProxy;
import com.oplus.aiunit.vision.ar7;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.fub;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.lld;
import com.oplus.aiunit.vision.ovm;
import com.oplus.aiunit.vision.s7l;
import com.oplus.aiunit.vision.wei;
import com.oplus.aiunit.vision.xei;
import com.oplus.aiunit.vision.yei;
import com.oplus.aiunit.vision.zei;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.R$styleable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: RangeBarView.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B'\b\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006R$\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView;", "Landroid/view/View;", "", "rate", "", "setSelectedAreaRate", "Lkotlin/Pair;", "getStartSelectorScope", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$a;", "v", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$a;", "getSelectedAreaListener", "()Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$a;", "setSelectedAreaListener", "(Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$a;)V", "selectedAreaListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "SelectAreaEvent", com.baidu.mapauto.auth.net.a.b, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class RangeBarView extends View {
    public static final /* synthetic */ int z = 0;

    /* renamed from: a  reason: collision with root package name */
    public final float f14919a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public jw1 g;
    public final wei h;
    public final yei i;
    public final xei j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final RectF n;
    public final String o;
    public float p;
    public final Paint q;
    public float r;
    public float s;
    public final int t;
    public final int u;
    public a v;
    public final boolean w;
    public final boolean x;
    public final zei y;

    /* compiled from: RangeBarView.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/rangebar/RangeBarView$SelectAreaEvent;", "", "(Ljava/lang/String;I)V", "START", "UPDATED", "END", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class SelectAreaEvent extends Enum<SelectAreaEvent> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SelectAreaEvent[] $VALUES;
        public static final SelectAreaEvent START = new SelectAreaEvent("START", 0);
        public static final SelectAreaEvent UPDATED = new SelectAreaEvent("UPDATED", 1);
        public static final SelectAreaEvent END = new SelectAreaEvent("END", 2);

        private static final /* synthetic */ SelectAreaEvent[] $values() {
            return new SelectAreaEvent[]{START, UPDATED, END};
        }

        static {
            SelectAreaEvent[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SelectAreaEvent(String str, int i) {
        }

        public static EnumEntries<SelectAreaEvent> getEntries() {
            return $ENTRIES;
        }

        public static SelectAreaEvent valueOf(String str) {
            return (SelectAreaEvent) Enum.valueOf(SelectAreaEvent.class, str);
        }

        public static SelectAreaEvent[] values() {
            return (SelectAreaEvent[]) $VALUES.clone();
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14920a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.TRANSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f14920a = iArr;
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Unit> {
        final /* synthetic */ RangeBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(RangeBarView rangeBarView) {
            super(0);
            this.this$0 = rangeBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RangeBarView.a(this.this$0);
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ RangeBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RangeBarView rangeBarView) {
            super(0);
            this.this$0 = rangeBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.b(Event.ANIM_TO_NORMAL);
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ RangeBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(RangeBarView rangeBarView) {
            super(0);
            this.this$0 = rangeBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RangeBarView.a(this.this$0);
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Unit> {
        final /* synthetic */ RangeBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(RangeBarView rangeBarView) {
            super(0);
            this.this$0 = rangeBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RangeBarView.a(this.this$0);
        }
    }

    /* compiled from: RangeBarView.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ RangeBarView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(RangeBarView rangeBarView) {
            super(0);
            this.this$0 = rangeBarView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            RangeBarView rangeBarView = this.this$0;
            rangeBarView.g = new lld(0, rangeBarView);
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RangeBarView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void a(RangeBarView rangeBarView) {
        lld lld;
        int i = b.f14920a[((State) rangeBarView.y.b).ordinal()];
        int i2 = rangeBarView.u;
        wei wei = rangeBarView.h;
        yei yei = rangeBarView.i;
        if (i == 1) {
            Drawable drawable = yei.b;
            if (drawable != null) {
                drawable.setState(new int[0]);
            }
            wei.f11667a.setColor(i2);
            lld = new fub(System.currentTimeMillis(), rangeBarView);
        } else if (i == 2) {
            Drawable drawable2 = yei.b;
            if (drawable2 != null) {
                drawable2.setState(new int[0]);
            }
            wei.f11667a.setColor(i2);
            ovm ovm = new ovm(System.currentTimeMillis(), rangeBarView);
            rangeBarView.postOnAnimationDelayed(new e31(rangeBarView, 6), 1500);
            lld = ovm;
        } else if (i == 3) {
            Drawable drawable3 = yei.b;
            if (drawable3 != null) {
                drawable3.setState(new int[]{DrawableStateProxy.STATE_ENABLED});
            }
            wei.f11667a.setColor(rangeBarView.t);
            lld lld2 = new lld(System.currentTimeMillis(), rangeBarView);
            lld2.m = Math.min(rangeBarView.r, rangeBarView.s);
            lld2.n = Math.max(rangeBarView.r, rangeBarView.s);
            lld2.l = rangeBarView.p;
            String str = rangeBarView.o;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            lld2.k = str;
            Paint paint = rangeBarView.q;
            Intrinsics.checkNotNullParameter(paint, "<set-?>");
            lld2.t = paint;
            lld2.v = new ar7(rangeBarView);
            lld = lld2;
        } else if (i == 4) {
            lld = new lld(0, rangeBarView);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        rangeBarView.g = lld;
        rangeBarView.invalidate();
    }

    public final void b(Event event) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        this.y.a(event);
    }

    public final void c(float f2, float f3) {
        lld lld;
        this.r = f2;
        this.s = f3;
        jw1 jw1 = this.g;
        if (jw1 instanceof lld) {
            lld = (lld) jw1;
        } else {
            lld = null;
        }
        if (lld != null) {
            lld.m = Math.min(f2, f3);
            lld.n = Math.max(f2, f3);
            invalidate();
        }
    }

    public final a getSelectedAreaListener() {
        return this.v;
    }

    public final Pair<Float, Float> getStartSelectorScope() {
        return new Pair<>(Float.valueOf(this.r), Float.valueOf(this.s));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        RectF rectF = this.k;
        wei wei = this.h;
        wei.getClass();
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "backgroundRectF");
        canvas.drawRoundRect(0.0f, 0.0f, rectF.width(), rectF.height(), wei.b, wei.c, wei.f11667a);
        if (this.w) {
            RectF rectF2 = this.l;
            yei yei = this.i;
            yei.getClass();
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(rectF2, "iconRectF");
            Drawable drawable = yei.b;
            if (drawable != null) {
                int i = (int) rectF2.left;
                boolean z2 = yei.f;
                View view = yei.f12528a;
                if (z2) {
                    f2 = (((float) view.getHeight()) - yei.d) / ((float) 2);
                } else {
                    f2 = ((float) view.getPaddingTop()) + yei.e;
                }
                int i2 = (int) f2;
                Rect rect = yei.g;
                rect.set(i, i2, (int) (((float) i) + yei.c), (int) (((float) i2) + yei.d));
                drawable.setBounds(rect);
                drawable.draw(canvas);
            }
        }
        if (this.x) {
            RectF rectF3 = this.m;
            xei xei = this.j;
            xei.getClass();
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            Intrinsics.checkNotNullParameter(rectF3, "dividerRectF");
            float f3 = rectF3.left;
            float height = ((float) xei.f12080a.getHeight()) / 2.0f;
            float f4 = xei.b / ((float) 2);
            canvas.drawLine(f3, height - f4, f3, f4 + height, xei.d);
        }
        this.g.a(canvas, this.n);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        boolean z2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        super.onSizeChanged(i, i2, i3, i4);
        if (getLayoutDirection() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        RectF rectF = this.l;
        float f7 = this.f14919a;
        if (z2) {
            f2 = (float) getPaddingStart();
        } else {
            f2 = (((float) i) - ((float) getPaddingStart())) - f7;
        }
        float paddingTop = (float) getPaddingTop();
        if (z2) {
            f3 = ((float) getPaddingStart()) + f7;
        } else {
            f3 = ((float) i) - ((float) getPaddingStart());
        }
        rectF.set(f2, paddingTop, f3, ((float) getPaddingTop()) + this.b);
        RectF rectF2 = this.m;
        float f8 = this.c;
        float f9 = this.d;
        if (z2) {
            f4 = rectF.right + f9;
        } else {
            f4 = (rectF.left - f9) - f8;
        }
        float paddingTop2 = (float) getPaddingTop();
        if (z2) {
            f5 = rectF.right + f9 + f8;
        } else {
            f5 = rectF.left - f9;
        }
        rectF2.set(f4, paddingTop2, f5, (float) ((i2 - getPaddingTop()) - getPaddingBottom()));
        float f10 = (float) i;
        float f11 = (float) i2;
        this.k.set(0.0f, 0.0f, f10, f11);
        RectF rectF3 = this.n;
        float f12 = this.e;
        float f13 = this.f;
        if (z2) {
            f6 = f12;
        } else {
            f6 = f10 - f13;
        }
        float paddingTop3 = (float) getPaddingTop();
        if (z2) {
            f12 = f10 - f13;
        }
        rectF3.set(f6, paddingTop3, f12, f11);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean z3;
        lld.a aVar;
        lld.a aVar2;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        jw1 jw1 = this.g;
        if (!(jw1 instanceof lld)) {
            return true;
        }
        Intrinsics.checkNotNull(jw1, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.drawer.NormalStateDrawer");
        lld lld = (lld) jw1;
        RectF rectF = this.n;
        lld.getClass();
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        float f2 = rectF.left;
        float width = rectF.width();
        int action = motionEvent.getAction();
        if (action == 0) {
            float f3 = (lld.n * width) + f2;
            float abs = Math.abs(motionEvent.getX() - ((lld.m * width) + f2));
            float f4 = lld.j;
            if (abs < f4) {
                z2 = true;
            } else {
                z2 = false;
            }
            lld.o = z2;
            if (Math.abs(motionEvent.getX() - f3) < f4) {
                z3 = true;
            } else {
                z3 = false;
            }
            lld.p = z3;
            if (lld.o) {
                lld.a aVar3 = lld.v;
                if (aVar3 == null) {
                    return true;
                }
                ((ar7) aVar3).a(SelectAreaEvent.START, true, lld.m, lld.n);
                return true;
            } else if (!z3 || (aVar = lld.v) == null) {
                return true;
            } else {
                ((ar7) aVar).a(SelectAreaEvent.START, false, lld.m, lld.n);
                return true;
            }
        } else if (action == 1) {
            if (lld.o) {
                float coerceIn = RangesKt.coerceIn((motionEvent.getX() - f2) / width, 0.0f, 1.0f);
                lld.m = coerceIn;
                if (coerceIn >= lld.n) {
                    lld.n = coerceIn;
                }
            } else if (lld.p) {
                float coerceIn2 = RangesKt.coerceIn((motionEvent.getX() - f2) / width, 0.0f, 1.0f);
                lld.n = coerceIn2;
                if (coerceIn2 <= lld.m) {
                    lld.m = coerceIn2;
                }
            }
            boolean z4 = lld.o;
            if ((z4 || lld.p) && (aVar2 = lld.v) != null) {
                ((ar7) aVar2).a(SelectAreaEvent.END, z4, lld.m, lld.n);
            }
            lld.o = false;
            lld.p = false;
            return true;
        } else if (action == 2) {
            boolean z5 = lld.o;
            View view = lld.f6068a;
            if (z5) {
                float coerceIn3 = RangesKt.coerceIn((motionEvent.getX() - f2) / width, 0.0f, 1.0f);
                lld.m = coerceIn3;
                if (coerceIn3 >= lld.n) {
                    lld.n = coerceIn3;
                }
                lld.a aVar4 = lld.v;
                if (aVar4 != null) {
                    ((ar7) aVar4).a(SelectAreaEvent.UPDATED, true, coerceIn3, lld.n);
                }
                view.invalidate();
                return true;
            } else if (!lld.p) {
                return false;
            } else {
                float coerceIn4 = RangesKt.coerceIn((motionEvent.getX() - f2) / width, 0.0f, 1.0f);
                lld.n = coerceIn4;
                if (coerceIn4 <= lld.m) {
                    lld.m = coerceIn4;
                }
                lld.a aVar5 = lld.v;
                if (aVar5 != null) {
                    ((ar7) aVar5).a(SelectAreaEvent.UPDATED, false, lld.m, coerceIn4);
                }
                view.invalidate();
                return true;
            }
        } else if (action != 3) {
            return true;
        } else {
            lld.o = false;
            lld.p = false;
            return true;
        }
    }

    public final void setSelectedAreaListener(a aVar) {
        this.v = aVar;
    }

    public final void setSelectedAreaRate(float f2) {
        this.p = f2;
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RangeBarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RangeBarView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RangeBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = getResources();
        int i2 = R$dimen.olive_edit_range_bar_divider_width;
        this.c = resources.getDimension(i2);
        Resources resources2 = getResources();
        int i3 = R$dimen.olive_edit_range_bar_divider_padding_start;
        this.d = resources2.getDimension(i3);
        Resources resources3 = getResources();
        int i4 = R$dimen.olive_edit_range_bar_scale_padding_start;
        this.e = resources3.getDimension(i4);
        this.f = getResources().getDimension(i4);
        Resources resources4 = getResources();
        int i5 = R$dimen.olive_edit_range_bar_scale_length;
        resources4.getDimension(i5);
        this.g = new lld(0, this);
        wei wei = new wei(this);
        this.h = wei;
        yei yei = new yei(this);
        this.i = yei;
        xei xei = new xei(this);
        this.j = xei;
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new RectF();
        this.p = 1.0f;
        Paint paint = new Paint();
        paint.setColor(getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_select_text_color));
        paint.setTextSize(25.0f);
        paint.setTextAlign(Paint.Align.CENTER);
        this.q = paint;
        this.t = ContextCompat.getColor(context, R$color.picture3d_olive_slow_motion_range_bar_normal_background_color);
        this.u = ContextCompat.getColor(context, R$color.picture3d_olive_slow_motion_range_bar_loading_background_color);
        this.w = true;
        this.x = true;
        State state = State.IDLE;
        zei zei = new zei(state);
        State state2 = State.LOADING;
        zei.d(new s7l<>(state, state2, Event.TO_LOADING, new c(this)));
        State state3 = State.TRANSITION;
        Event event = Event.LOAD_SUCCESS;
        zei.d(new s7l<>(state, state3, event, new d(this)));
        zei.d(new s7l<>(state2, state3, event, new e(this)));
        State state4 = State.NORMAL;
        zei.d(new s7l<>(state3, state4, Event.ANIM_TO_NORMAL, new f(this)));
        zei.d(new s7l<>(state4, state, Event.CLOSE, new g(this)));
        this.y = zei;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RangeBarView, i, 0);
        wei.f11667a.setColor(obtainStyledAttributes.getColor(R$styleable.RangeBarView_rangeBarViewBackgroundColor, 0));
        yei.b = obtainStyledAttributes.getDrawable(R$styleable.RangeBarView_android_drawableStart);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDrawableWidth, obtainStyledAttributes.getResources().getDimension(R$dimen.olive_edit_range_bar_left_drawable_width));
        this.f14919a = dimension;
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDrawableHeight, obtainStyledAttributes.getResources().getDimension(R$dimen.olive_edit_range_bar_left_drawable_height));
        this.b = dimension2;
        yei.e = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDrawableTopPadding, 0.0f);
        yei.f = obtainStyledAttributes.getBoolean(R$styleable.RangeBarView_rangeBarViewDrawableCenterInVertical, true);
        this.w = obtainStyledAttributes.getBoolean(R$styleable.RangeBarView_rangeBarViewShowDrawable, true);
        xei.b = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDividerHeight, obtainStyledAttributes.getResources().getDimension(R$dimen.olive_edit_range_bar_divider_length));
        float dimension3 = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDividerWidth, obtainStyledAttributes.getResources().getDimension(i2));
        this.c = dimension3;
        xei.d.setColor(obtainStyledAttributes.getColor(R$styleable.RangeBarView_rangeBarViewDividerColor, obtainStyledAttributes.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_divider_color)));
        this.d = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewDividerPaddingStart, obtainStyledAttributes.getResources().getDimension(i3));
        this.x = obtainStyledAttributes.getBoolean(R$styleable.RangeBarView_rangeBarViewShowDivider, true);
        this.e = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewScaleMarginStart, 0.0f);
        this.f = obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewScaleMarginEnd, 0.0f);
        obtainStyledAttributes.getDimension(R$styleable.RangeBarView_rangeBarViewScaleLength, obtainStyledAttributes.getResources().getDimension(i5));
        String string = obtainStyledAttributes.getString(R$styleable.RangeBarView_android_text);
        if (string == null) {
            string = context.getResources().getString(R$string.photoeditorpage_olive_slow_motion_scope);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            Intrinsics.checkNotNull(string);
        }
        this.o = string;
        paint.setColor(obtainStyledAttributes.getColor(R$styleable.RangeBarView_android_textColor, ViewCompat.MEASURED_STATE_MASK));
        paint.setTextSize(obtainStyledAttributes.getDimension(R$styleable.RangeBarView_android_textSize, 25.0f));
        Typeface font = obtainStyledAttributes.getFont(R$styleable.RangeBarView_android_fontFamily);
        paint.setTypeface(font == null ? Typeface.DEFAULT : font);
        obtainStyledAttributes.recycle();
        yei.c = dimension;
        yei.d = dimension2;
        xei.c = dimension3;
    }
}
