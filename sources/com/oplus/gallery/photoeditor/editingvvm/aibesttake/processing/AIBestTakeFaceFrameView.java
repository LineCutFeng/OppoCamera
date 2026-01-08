package com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.tgc;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AIBestTakeFaceFrameView.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010\t\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002J\u001a\u0010\f\u001a\u00020\u00052\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\nR\u001b\u0010\u0011\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078\u0002@BX\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeFaceFrameView;", "Landroid/view/View;", "", "Landroid/graphics/RectF;", "rectangles", "", "setFaceRectangles", "", "indices", "setDisabledFaceIndices", "Lkotlin/Function1;", "listener", "setOnFaceSelectedListener", "i", "Lkotlin/Lazy;", "getHotAreaExtraPixel", "()I", "hotAreaExtraPixel", "value", "j", "I", "setSelectedIndex", "(I)V", "selectedIndex", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAIBestTakeFaceFrameView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeFaceFrameView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeFaceFrameView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1864#2,3:385\n350#2,7:388\n1747#2,3:395\n*S KotlinDebug\n*F\n+ 1 AIBestTakeFaceFrameView.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/processing/AIBestTakeFaceFrameView\n*L\n175#1:385,3\n244#1:388,7\n281#1:395,3\n*E\n"})
/* loaded from: classes10.dex */
public final class AIBestTakeFaceFrameView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final int f14706a;
    public final int b;
    public List<? extends RectF> c;
    public List<Integer> d;
    public final Paint e;
    public final Path f;
    public final RectF g;
    public Function1<? super Integer, Unit> h;
    public final Lazy i;
    public int j;
    public float k;
    public float l;
    public float m;

    /* compiled from: AIBestTakeFaceFrameView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clearAll";
        }
    }

    /* compiled from: AIBestTakeFaceFrameView.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "clearFaceRectangles";
        }
    }

    /* compiled from: AIBestTakeFaceFrameView.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $rect;
        final /* synthetic */ RectF $targetRect;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(RectF rectF, RectF rectF2) {
            super(0);
            this.$rect = rectF;
            this.$targetRect = rectF2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getLargerRectIfNecessary: rect =" + this.$rect + " , targetRect =" + this.$targetRect;
        }
    }

    /* compiled from: AIBestTakeFaceFrameView.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_best_take_hot_area_extra_pixel));
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeFaceFrameView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getHotAreaExtraPixel() {
        return ((Number) this.i.getValue()).intValue();
    }

    private final void setSelectedIndex(int i) {
        this.j = i;
        invalidate();
    }

    public final void a() {
        this.c = CollectionsKt.emptyList();
        this.d = CollectionsKt.emptyList();
        setSelectedIndex(-1);
        invalidate();
        kg8.c("AIBestTakeFaceFrameView", 3, a.INSTANCE);
    }

    public final void b() {
        this.c = CollectionsKt.emptyList();
        invalidate();
        kg8.c("AIBestTakeFaceFrameView", 3, b.INSTANCE);
    }

    public final void c(Path path, float f, float f2, float f3, float f4) {
        RectF rectF = this.g;
        rectF.set(f - f3, f2 - f3, f + f3, f2 + f3);
        path.arcTo(rectF, f4, 90.0f);
    }

    public final void d(Canvas canvas, RectF rectF) {
        float width = rectF.width();
        Rect rect = ogj.f8043a;
        float p = ogj.p(tgc.z(width, 2, RoundingMode.HALF_EVEN));
        this.m = p;
        float f = 1.2f;
        if (p > 24.0f) {
            f = 1.2f + ((p - 24.0f) * 0.0116f * ((float) Math.log((double) (p / 24.0f))));
        }
        float f2 = 3.0f;
        if (f <= 3.0f) {
            f2 = tgc.z(f, 2, RoundingMode.HALF_EVEN);
        }
        Paint paint = this.e;
        paint.setStrokeWidth(ogj.i * f2);
        float f3 = this.m;
        float f4 = ogj.i;
        this.l = 0.01f * f3 * f4;
        this.k = f3 * 0.25f * f4;
        Path path = this.f;
        path.reset();
        float f5 = rectF.left;
        float f6 = this.l;
        c(path, f5 + f6, rectF.top + f6, f6, 180.0f);
        path.moveTo(rectF.left + this.l, rectF.top);
        path.lineTo(rectF.left + this.k, rectF.top);
        path.moveTo(rectF.right - this.k, rectF.top);
        path.lineTo(rectF.right - this.l, rectF.top);
        float f7 = rectF.right;
        float f8 = this.l;
        c(path, f7 - f8, rectF.top + f8, f8, 270.0f);
        path.moveTo(rectF.right, rectF.top + this.l);
        path.lineTo(rectF.right, rectF.top + this.k);
        path.moveTo(rectF.right, rectF.bottom - this.k);
        path.lineTo(rectF.right, rectF.bottom - this.l);
        float f9 = rectF.right;
        float f10 = this.l;
        c(path, f9 - f10, rectF.bottom - f10, f10, 0.0f);
        path.moveTo(rectF.right - this.l, rectF.bottom);
        path.lineTo(rectF.right - this.k, rectF.bottom);
        path.moveTo(rectF.left + this.k, rectF.bottom);
        path.lineTo(rectF.left + this.l, rectF.bottom);
        float f11 = rectF.left;
        float f12 = this.l;
        c(path, f11 + f12, rectF.bottom - f12, f12, 90.0f);
        path.moveTo(rectF.left, rectF.bottom - this.l);
        path.lineTo(rectF.left, rectF.bottom - this.k);
        path.moveTo(rectF.left, rectF.top + this.k);
        path.lineTo(rectF.left, rectF.top + this.l);
        canvas.drawPath(path, paint);
    }

    public final RectF e(RectF rectF) {
        RectF rectF2;
        if (rectF.width() <= 200.0f || rectF.height() <= 200.0f) {
            int hotAreaExtraPixel = getHotAreaExtraPixel();
            Intrinsics.checkNotNullParameter(rectF, "<this>");
            float f = (float) hotAreaExtraPixel;
            rectF2 = new RectF(RangesKt.coerceAtLeast(rectF.left - f, 0.0f), RangesKt.coerceAtLeast(rectF.top - f, 0.0f), rectF.right + f, rectF.bottom + f);
        } else {
            rectF2 = rectF;
        }
        kg8.c("AIBestTakeFaceFrameView", 3, new c(rectF, rectF2));
        return rectF2;
    }

    public final boolean f(float f, float f2) {
        List<? extends RectF> list = this.c;
        if (list == null) {
            return false;
        }
        List<? extends RectF> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (RectF rectF : list2) {
            if (e(rectF).contains(f, f2)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i) {
        setSelectedIndex(i);
    }

    public final boolean h(float f, float f2) {
        int i;
        List<? extends RectF> list = this.c;
        boolean z = false;
        if (list == null) {
            return false;
        }
        Iterator<? extends RectF> it = list.iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (e((RectF) it.next()).contains(f, f2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0 && i2 != this.j) {
            List<Integer> list2 = this.d;
            if (list2 != null) {
                z = list2.contains(Integer.valueOf(i2));
            }
            if (!z) {
                i = i2;
            }
            setSelectedIndex(i);
            Function1<? super Integer, Unit> function1 = this.h;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i2));
            }
        } else if (i2 != this.j) {
            return false;
        } else {
            List<Integer> list3 = this.d;
            if (list3 != null) {
                z = list3.contains(Integer.valueOf(i2));
            }
            if (!z) {
                setSelectedIndex(-1);
            }
            Function1<? super Integer, Unit> function12 = this.h;
            if (function12 != null) {
                function12.invoke(-1);
            }
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (r7.contains(java.lang.Integer.valueOf(r4)) == true) goto L_0x0045;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r10) {
        /*
            r9 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.onDraw(r10)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.CLEAR
            r1 = 0
            r10.drawColor(r1, r0)
            java.util.List<? extends android.graphics.RectF> r0 = r9.c
            if (r0 == 0) goto L_0x0067
            android.graphics.Paint r2 = r9.e
            int r3 = r9.f14706a
            r2.setColor(r3)
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
            r4 = r1
        L_0x0021:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x0050
            java.lang.Object r5 = r3.next()
            int r6 = r4 + 1
            if (r4 >= 0) goto L_0x0032
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L_0x0032:
            android.graphics.RectF r5 = (android.graphics.RectF) r5
            java.util.List<java.lang.Integer> r7 = r9.d
            if (r7 == 0) goto L_0x0044
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r7 = r7.contains(r8)
            r8 = 1
            if (r7 != r8) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r8 = r1
        L_0x0045:
            if (r8 != 0) goto L_0x004e
            int r7 = r9.j
            if (r4 == r7) goto L_0x004e
            r9.d(r10, r5)
        L_0x004e:
            r4 = r6
            goto L_0x0021
        L_0x0050:
            int r1 = r9.j
            r3 = -1
            if (r1 == r3) goto L_0x0067
            int r1 = r9.b
            r2.setColor(r1)
            int r1 = r9.j
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            if (r0 == 0) goto L_0x0067
            r9.d(r10, r0)
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeFaceFrameView.onDraw(android.graphics.Canvas):void");
    }

    public final void setDisabledFaceIndices(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "indices");
        this.d = CollectionsKt.toList(list);
        invalidate();
    }

    public final void setFaceRectangles(List<? extends RectF> list) {
        Intrinsics.checkNotNullParameter(list, "rectangles");
        this.c = CollectionsKt.toList(list);
        invalidate();
    }

    public final void setOnFaceSelectedListener(Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "listener");
        this.h = function1;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeFaceFrameView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AIBestTakeFaceFrameView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIBestTakeFaceFrameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayerType(2, null);
        int color = context.getResources().getColor(R$color.photo_editor_ai_best_take_face_frame_stroke_color, null);
        this.f14706a = color;
        this.b = context.getResources().getColor(R$color.photo_editor_ai_best_take_face_frame_stroke_selected_color, null);
        int color2 = context.getResources().getColor(R$color.photo_editor_ai_best_take_face_frame_shadow_color, null);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(color);
        paint.setShadowLayer(2.0f, 0.0f, 1.0f, color2);
        this.e = paint;
        this.f = new Path();
        this.g = new RectF();
        this.i = LazyKt.lazy(d.INSTANCE);
        this.j = -1;
    }
}
