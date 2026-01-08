package com.oplus.gallery.videoeditorpage.widget.ruleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.cbe;
import com.oplus.aiunit.vision.h3l;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o7j;
import com.oplus.aiunit.vision.okn;
import com.oplus.aiunit.vision.q89;
import com.oplus.aiunit.vision.s7b;
import com.oplus.gallery.videoeditorpage.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: RuleView.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\b\b\u0002\u0010'\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)J\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0014\u0010\u000b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004J\b\u0010\f\u001a\u00020\u0002H\u0002R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\u0019¨\u0006*"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ruleview/RuleView;", "Landroid/view/View;", "", "getContentWidth", "", "Lcom/oplus/aiunit/vision/q89;", "gapRules", "", "setGradationGapRules", "Lcom/oplus/aiunit/vision/h3l;", "specialValues", "setSpecialGradations", "getHalfContentWidth", "Lcom/oplus/aiunit/vision/cbe;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/aiunit/vision/cbe;", "getRuleChangedListener", "()Lcom/oplus/aiunit/vision/cbe;", "setRuleChangedListener", "(Lcom/oplus/aiunit/vision/cbe;)V", "ruleChangedListener", "Landroid/graphics/Paint;", "f", "Lkotlin/Lazy;", "getGradationPaint", "()Landroid/graphics/Paint;", "gradationPaint", "Landroid/widget/OverScroller;", "g", "getScroller", "()Landroid/widget/OverScroller;", "scroller", "k", "getTextPaint", "textPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRuleView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuleView.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/RuleView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,798:1\n1747#2,3:799\n1045#2:802\n*S KotlinDebug\n*F\n+ 1 RuleView.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/RuleView\n*L\n447#1:799,3\n637#1:802\n*E\n"})
/* loaded from: classes11.dex */
public final class RuleView extends View {
    public static final /* synthetic */ int l = 0;

    /* renamed from: a  reason: collision with root package name */
    public cbe f15919a;
    public final o7j b;
    public final ArrayList<h3l> c;
    public final ArrayList<q89> d;
    public final s7b e;
    public final Lazy f;
    public final Lazy g;
    public float h;
    public Vibrator i;
    public VelocityTracker j;
    public final Lazy k;

    /* compiled from: RuleView.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Paint> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            return new Paint(1);
        }
    }

    /* compiled from: RuleView.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<OverScroller> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OverScroller invoke() {
            return new OverScroller(this.$context);
        }
    }

    /* compiled from: Comparisons.kt */
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 RuleView.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/RuleView\n*L\n1#1,328:1\n637#2:329\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Float.valueOf(((q89) t).f8862a), Float.valueOf(((q89) t2).f8862a));
        }
    }

    /* compiled from: RuleView.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<Paint> {
        final /* synthetic */ RuleView this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(RuleView ruleView) {
            super(0);
            this.this$0 = ruleView;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(1);
            RuleView ruleView = this.this$0;
            paint.setTypeface(Typeface.create("OPPO Sans 4.0 SC", 0));
            paint.setTextSize(ruleView.b.x);
            paint.setColor(ruleView.b.w);
            return paint;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static String c(float f) {
        StringBuilder sb = new StringBuilder();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        sb.append(format);
        sb.append('x');
        return sb.toString();
    }

    private final Paint getGradationPaint() {
        return (Paint) this.f.getValue();
    }

    private final int getHalfContentWidth() {
        return getContentWidth() / 2;
    }

    private final OverScroller getScroller() {
        return (OverScroller) this.g.getValue();
    }

    private final Paint getTextPaint() {
        return (Paint) this.k.getValue();
    }

    public final int a(int i, boolean z) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE && !z) {
            return (int) Math.min((double) size, (double) ((int) TypedValue.applyDimension(1, 60.0f, getResources().getDisplayMetrics())));
        }
        return size;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0081, code lost:
        if (r10 < r5) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0090, code lost:
        if (r10 > r5) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0092, code lost:
        r10 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00a3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r12 = this;
            android.os.Vibrator r0 = r12.i
            if (r0 == 0) goto L_0x00b6
            float r0 = r12.h
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x0010
            r1 = r2
            goto L_0x0011
        L_0x0010:
            r1 = r3
        L_0x0011:
            com.oplus.aiunit.vision.s7b r4 = r12.e
            if (r1 == 0) goto L_0x001a
            float r0 = r4.j
            r12.h = r0
            return
        L_0x001a:
            float r1 = r4.j
            float r0 = r0 - r1
            int r0 = (int) r0
            int r0 = com.oplus.aiunit.vision.bra.a(r0)
            if (r0 != 0) goto L_0x0025
            return
        L_0x0025:
            float r1 = r4.j
            float r5 = r12.h
            int r6 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r6 != 0) goto L_0x002f
            r7 = r2
            goto L_0x0030
        L_0x002f:
            r7 = r3
        L_0x0030:
            if (r7 != 0) goto L_0x009b
            if (r0 != 0) goto L_0x0036
            goto L_0x009b
        L_0x0036:
            java.util.List<com.oplus.aiunit.vision.p89> r7 = r4.e
            boolean r8 = com.oplus.aiunit.vision.tj4.b(r7)
            if (r8 == 0) goto L_0x0040
            goto L_0x009b
        L_0x0040:
            java.lang.Object r8 = kotlin.collections.CollectionsKt.first(r7)
            com.oplus.aiunit.vision.p89 r8 = (com.oplus.aiunit.vision.p89) r8
            float r8 = r8.f8380a
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x004e
            r8 = r2
            goto L_0x004f
        L_0x004e:
            r8 = r3
        L_0x004f:
            if (r8 != 0) goto L_0x009c
            java.lang.Object r8 = kotlin.collections.CollectionsKt.last(r7)
            com.oplus.aiunit.vision.p89 r8 = (com.oplus.aiunit.vision.p89) r8
            float r8 = r8.f8380a
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 != 0) goto L_0x005f
            r8 = r2
            goto L_0x0060
        L_0x005f:
            r8 = r3
        L_0x0060:
            if (r8 == 0) goto L_0x0063
            goto L_0x009c
        L_0x0063:
            int r8 = r7.size()
            int r8 = r8 - r2
            r9 = r3
        L_0x0069:
            if (r9 >= r8) goto L_0x009b
            java.lang.Object r10 = r7.get(r9)
            com.oplus.aiunit.vision.p89 r10 = (com.oplus.aiunit.vision.p89) r10
            if (r0 == r2) goto L_0x0084
            r11 = 2
            if (r0 == r11) goto L_0x0077
            goto L_0x0094
        L_0x0077:
            if (r6 >= 0) goto L_0x0094
            float r10 = r10.f8380a
            int r11 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r11 < 0) goto L_0x0094
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 >= 0) goto L_0x0094
            goto L_0x0092
        L_0x0084:
            int r11 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r11 <= 0) goto L_0x0094
            float r10 = r10.f8380a
            int r11 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r11 > 0) goto L_0x0094
            int r10 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r10 <= 0) goto L_0x0094
        L_0x0092:
            r10 = r2
            goto L_0x0095
        L_0x0094:
            r10 = r3
        L_0x0095:
            if (r10 == 0) goto L_0x0098
            goto L_0x009c
        L_0x0098:
            int r9 = r9 + 1
            goto L_0x0069
        L_0x009b:
            r2 = r3
        L_0x009c:
            if (r2 != 0) goto L_0x00a3
            float r0 = r4.j
            r12.h = r0
            return
        L_0x00a3:
            float r0 = r4.j
            r12.h = r0
            android.os.Vibrator r12 = r12.i
            if (r12 == 0) goto L_0x00b6
            r0 = 15
            r2 = 50
            android.os.VibrationEffect r0 = android.os.VibrationEffect.createOneShot(r0, r2)
            r12.vibrate(r0)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.ruleview.RuleView.b():void");
    }

    @Override // android.view.View
    public final void computeScroll() {
        cbe cbe;
        if (getScroller().computeScrollOffset()) {
            s7b s7b = this.e;
            s7b.j = (float) getScroller().getCurrX();
            s7b.a();
            invalidate();
            b();
            if (getScroller().getCurrX() == getScroller().getFinalX() && (cbe = this.f15919a) != null) {
                float f = s7b.f;
                cbe.c(f, c(f));
            }
        }
    }

    public final void d(int i) {
        s7b s7b = this.e;
        f(((float) s7b.c(Math.min(Math.max(((float) ((i - getPaddingStart()) - getHalfContentWidth())) + s7b.j, 0.0f), s7b.i), true)) / 10.0f, true);
    }

    public final void e() {
        int i;
        VelocityTracker velocityTracker = this.j;
        o7j o7j = this.b;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, (float) o7j.b);
        }
        VelocityTracker velocityTracker2 = this.j;
        boolean z = false;
        if (velocityTracker2 != null) {
            i = (int) velocityTracker2.getXVelocity();
        } else {
            i = 0;
        }
        int i2 = (Math.abs((double) i) > ((double) o7j.f7922a) ? 1 : (Math.abs((double) i) == ((double) o7j.f7922a) ? 0 : -1));
        s7b s7b = this.e;
        if (i2 >= 0) {
            OverScroller scroller = getScroller();
            int i3 = (int) s7b.j;
            int i4 = 1;
            if (getLayoutDirection() == 1) {
                z = true;
            }
            if (!z) {
                i4 = -1;
            }
            scroller.fling(i3, 0, i4 * i, 0, 0, (int) s7b.i, 0, 0);
            invalidate();
            return;
        }
        cbe cbe = this.f15919a;
        if (cbe != null) {
            float f = s7b.f;
            cbe.c(f, c(f));
        }
    }

    public final void f(float f, boolean z) {
        boolean z2;
        o7j o7j = this.b;
        if (f < o7j.y || f > o7j.z) {
            kg8.l("RuleView", 3, "[setCurrentValue] " + f + " out of the valid range: [" + o7j + ".minValue, " + o7j + ".maxValue]", null);
            return;
        }
        s7b s7b = this.e;
        if (f == s7b.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            kg8.l("RuleView", 3, "[setCurrentValue] currentIndicatorValue equals to currentValue", null);
            return;
        }
        if (!getScroller().isFinished()) {
            getScroller().forceFinished(true);
        }
        s7b.f = f;
        int i = (int) (f * 10.0f);
        s7b.g = i;
        if (z) {
            int b2 = (int) (s7b.b(i) - s7b.j);
            getScroller().startScroll((int) s7b.j, 0, b2, 0, (int) Math.min((Math.abs((double) b2) * ((double) 1000)) / ((double) s7b.i), 1000.0d));
        } else {
            s7b.j = s7b.b(i);
        }
        postInvalidate();
    }

    public final void g() {
        getScroller().forceFinished(true);
    }

    public final int getContentWidth() {
        return (getWidth() - getPaddingStart()) - getPaddingRight();
    }

    public final cbe getRuleChangedListener() {
        return this.f15919a;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getScroller().abortAnimation();
        VelocityTracker velocityTracker = this.j;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f15919a = null;
        this.i = null;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(r5v2 float), ('x' char)] */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Float f2;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.translate((float) getPaddingStart(), (float) getPaddingTop());
        int i8 = 1;
        boolean z = !this.d.isEmpty();
        s7b s7b = this.e;
        o7j o7j = this.b;
        if (z) {
            float f3 = o7j.x;
            int i9 = 0;
            int c2 = s7b.c(Math.max(0.0f, s7b.j - ((float) getHalfContentWidth())), false);
            int c3 = s7b.c(Math.min(s7b.i, s7b.j + ((float) getHalfContentWidth())), false);
            int i10 = o7j.t;
            int i11 = i10 << 1;
            Pair pair = new Pair(Integer.valueOf(Math.max(o7j.A, c2 - i11)), Integer.valueOf(Math.min(o7j.B, c3 + i11)));
            int intValue = ((Number) pair.component1()).intValue();
            int intValue2 = ((Number) pair.component2()).intValue();
            int i12 = intValue;
            while (i12 <= intValue2) {
                float b2 = (s7b.b(i12) - s7b.j) + ((float) getHalfContentWidth());
                if (getLayoutDirection() == i8) {
                    i2 = i8;
                } else {
                    i2 = i9;
                }
                if (i2 != 0) {
                    b2 = ((float) getWidth()) - b2;
                }
                float f4 = ((float) i12) / 10.0f;
                ArrayList<h3l> arrayList = this.c;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator<h3l> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next().f4905a == f4) {
                            i7 = i8;
                            continue;
                        } else {
                            i7 = i9;
                            continue;
                        }
                        if (i7 != 0) {
                            i3 = i8;
                            break;
                        }
                    }
                }
                i3 = i9;
                if (i12 % (o7j.p * i10) == 0) {
                    i4 = i8;
                } else {
                    i4 = i9;
                }
                if (i4 == 0 && i3 == 0) {
                    i5 = i9;
                } else {
                    i5 = i8;
                }
                if (i5 != 0) {
                    getGradationPaint().setColor(o7j.u);
                    getGradationPaint().setStrokeWidth(o7j.g);
                    f2 = Float.valueOf(o7j.i);
                } else {
                    getGradationPaint().setColor(o7j.v);
                    getGradationPaint().setStrokeWidth(o7j.f);
                    f2 = Float.valueOf(o7j.h);
                }
                Paint gradationPaint = getGradationPaint();
                float f5 = f3 + o7j.q;
                canvas.drawLine(b2, f5, b2, f2.floatValue() + f5, gradationPaint);
                if (i5 != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(f4);
                    sb.append('x');
                    String sb2 = sb.toString();
                    float measureText = getTextPaint().measureText(sb2);
                    float abs = (float) Math.abs((double) (b2 - ((float) getHalfContentWidth())));
                    float f6 = 1.9f * measureText;
                    if (abs < f6) {
                        float f7 = abs / f6;
                        i6 = (int) (f7 * f7 * ((float) 255));
                    } else {
                        i6 = 255;
                    }
                    getTextPaint().setAlpha(i6);
                    canvas.drawText(sb2, b2 - (measureText * 0.5f), f3, getTextPaint());
                }
                i12 += i10;
                i8 = 1;
                i9 = 0;
            }
            getTextPaint().setAlpha(255);
            canvas.restore();
        }
        canvas.save();
        canvas.translate((float) getPaddingStart(), (float) getPaddingTop());
        boolean z2 = s7b.o;
        if (z2) {
            f = o7j.n;
        } else {
            f = o7j.l;
        }
        if (z2) {
            i = o7j.k;
        } else {
            i = o7j.j;
        }
        float f8 = o7j.x + o7j.q + o7j.i;
        float f9 = o7j.m;
        float f10 = f8 - f9;
        getGradationPaint().setColor(i);
        getGradationPaint().setStrokeWidth(f);
        canvas.drawLine((float) getHalfContentWidth(), f10, (float) getHalfContentWidth(), f9 + f10, getGradationPaint());
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(a(i, true), a(i2, false));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d2, code lost:
        if (r5 == false) goto L_0x00d6;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
        // Method dump skipped, instructions count: 344
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.ruleview.RuleView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "changedView");
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            getScroller().abortAnimation();
        }
    }

    public final void setGradationGapRules(List<q89> list) {
        Intrinsics.checkNotNullParameter(list, "gapRules");
        if (!list.isEmpty()) {
            List sortedWith = CollectionsKt.sortedWith(list, new c());
            float f = ((q89) CollectionsKt.first((List<? extends Object>) sortedWith)).f8862a;
            o7j o7j = this.b;
            o7j.y = f;
            o7j.z = ((q89) CollectionsKt.last((List<? extends Object>) sortedWith)).b;
            o7j.A = (int) (o7j.y * 10.0f);
            o7j.B = (int) (o7j.z * 10.0f);
            ArrayList<q89> arrayList = this.d;
            arrayList.clear();
            arrayList.addAll(CollectionsKt.toList(sortedWith));
            this.e.e();
            postInvalidate();
        }
    }

    public final void setRuleChangedListener(cbe cbe) {
        this.f15919a = cbe;
    }

    public final void setSpecialGradations(List<h3l> list) {
        Intrinsics.checkNotNullParameter(list, "specialValues");
        ArrayList<h3l> arrayList = this.c;
        arrayList.clear();
        arrayList.addAll(list);
        invalidate();
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RuleView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RuleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<h3l> arrayList = new ArrayList<>();
        this.c = arrayList;
        ArrayList<q89> arrayList2 = new ArrayList<>();
        this.d = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f = LazyKt.lazy(a.INSTANCE);
        this.g = LazyKt.lazy(new b(context));
        this.h = -1.0f;
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RuleView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int color = obtainStyledAttributes.getColor(R$styleable.RuleView_ruleViewBgColor, Color.parseColor("#f5f8f5"));
        int color2 = obtainStyledAttributes.getColor(R$styleable.RuleView_gradationColor, -3355444);
        int color3 = obtainStyledAttributes.getColor(R$styleable.RuleView_longLineColor, color2);
        int color4 = obtainStyledAttributes.getColor(R$styleable.RuleView_shortLineColor, color2);
        int color5 = obtainStyledAttributes.getColor(R$styleable.RuleView_gradationTextColor, ViewCompat.MEASURED_STATE_MASK);
        int i2 = R$styleable.RuleView_indicatorLineColor;
        obtainStyledAttributes.getColor(i2, Color.parseColor("#48b975"));
        int i3 = R$styleable.RuleView_indicatorLinePressedColor;
        obtainStyledAttributes.getColor(i3, Color.parseColor("#48b975"));
        float dimension = obtainStyledAttributes.getDimension(R$styleable.RuleView_shortLineWidth, (float) okn.a(context, 1.0f));
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.RuleView_shortGradationLen, (float) okn.a(context, 16.0f));
        float f = (float) 2;
        float dimension3 = obtainStyledAttributes.getDimension(R$styleable.RuleView_longGradationLen, dimension2 * f);
        float dimension4 = obtainStyledAttributes.getDimension(R$styleable.RuleView_longLineWidth, f * dimension);
        float dimension5 = obtainStyledAttributes.getDimension(R$styleable.RuleView_indicatorLineWidth, (float) okn.a(context, 3.0f));
        float dimension6 = obtainStyledAttributes.getDimension(R$styleable.RuleView_indicatorLinePressedWidth, (float) okn.a(context, 3.0f));
        float dimension7 = obtainStyledAttributes.getDimension(R$styleable.RuleView_indicatorLineLength, (float) okn.a(context, 35.0f));
        float dimension8 = obtainStyledAttributes.getDimension(R$styleable.RuleView_textGradationGap, (float) okn.a(context, 5.0f));
        float f2 = obtainStyledAttributes.getFloat(R$styleable.RuleView_gradationMinValue, 0.0f);
        float f3 = obtainStyledAttributes.getFloat(R$styleable.RuleView_gradationMaxValue, 100.0f);
        float f4 = obtainStyledAttributes.getFloat(R$styleable.RuleView_gradationUnit, 0.1f);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int[] iArr = {viewConfiguration.getScaledTouchSlop(), viewConfiguration.getScaledMinimumFlingVelocity(), viewConfiguration.getScaledMaximumFlingVelocity()};
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int a2 = okn.a(context, 8.0f);
        int a3 = okn.a(context, 2.0f);
        int i7 = (int) (f4 * 10.0f);
        float dimension9 = obtainStyledAttributes.getDimension(R$styleable.RuleView_gradationTextSize, (float) ((int) TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics())));
        int[] iArr2 = {obtainStyledAttributes.getColor(i2, Color.parseColor("#48b975")), obtainStyledAttributes.getColor(i3, Color.parseColor("#48b975"))};
        Pair pair = TuplesKt.to(Integer.valueOf(iArr2[0]), Integer.valueOf(iArr2[1]));
        int intValue = ((Number) pair.component1()).intValue();
        int intValue2 = ((Number) pair.component2()).intValue();
        int i8 = obtainStyledAttributes.getInt(R$styleable.RuleView_numberPerCount, 10);
        obtainStyledAttributes.recycle();
        o7j o7j = new o7j(i5, i6, i4, color, color2, dimension, dimension4, dimension2, dimension3, intValue, intValue2, dimension5, dimension7, dimension6, f4, i8, dimension8, (float) a3, (float) a2, i7, color3, color4, color5, dimension9, f2, f3, (int) (f2 * 10.0f), (int) (f3 * 10.0f));
        this.b = o7j;
        s7b s7b = new s7b(this, arrayList2, arrayList, o7j, arrayList3);
        this.e = s7b;
        s7b.e();
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.i = (Vibrator) systemService;
        this.k = LazyKt.lazy(new d(this));
    }
}
