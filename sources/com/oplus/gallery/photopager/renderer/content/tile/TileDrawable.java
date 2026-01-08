package com.oplus.gallery.photopager.renderer.content.tile;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.LongSparseArray;
import androidx.annotation.Size;
import androidx.core.graphics.Insets;
import androidx.core.view.InputDeviceCompat;
import com.oplus.aiunit.vision.c7m;
import com.oplus.aiunit.vision.e7m;
import com.oplus.aiunit.vision.i7m;
import com.oplus.aiunit.vision.j7m;
import com.oplus.aiunit.vision.jmb;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.n8m;
import com.oplus.aiunit.vision.p0m;
import com.oplus.aiunit.vision.qv5;
import com.oplus.aiunit.vision.s8m;
import com.oplus.aiunit.vision.t8m;
import com.oplus.aiunit.vision.u8m;
import com.oplus.aiunit.vision.x7m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* compiled from: TileDrawable.kt */
@SourceDebugExtension({"SMAP\nTileDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileDrawable.kt\ncom/oplus/gallery/photopager/renderer/content/tile/TileDrawable\n+ 2 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n+ 3 Canvas.kt\nandroidx/core/graphics/CanvasKt\n+ 4 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,1088:1\n569#1:1093\n569#1:1099\n104#2,4:1089\n121#3,4:1094\n126#3,3:1100\n337#4:1098\n*S KotlinDebug\n*F\n+ 1 TileDrawable.kt\ncom/oplus/gallery/photopager/renderer/content/tile/TileDrawable\n*L\n417#1:1093\n450#1:1099\n377#1:1089,4\n446#1:1094,4\n446#1:1100,3\n448#1:1098\n*E\n"})
/* loaded from: classes10.dex */
public class TileDrawable extends Drawable implements e7m, p0m {
    public final h B;

    /* renamed from: a  reason: collision with root package name */
    public final ProgressiveDisplayType f15195a;
    public final boolean b;
    public final boolean c;
    public Xfermode e;
    public Xfermode f;
    public boolean g;
    public int h;
    public final int i;
    public final Insets j;
    public Bitmap k;
    public final jmb o;
    public final qv5 r;
    public final TextPaint t;
    public final TextPaint u;
    public final TextPaint v;
    public final c7m w;
    @Size(multiple = 90)
    public int z;
    public final String d = "TileDrawable " + hashCode();
    public int l = -1;
    public int m = -1;
    public int n = -3;
    public final u8m p = new u8m();
    public final j7m q = new j7m();
    public boolean s = true;
    public final Rect x = new Rect();
    public final RectF y = new RectF();
    public final Lazy A = LazyKt.lazy(l.INSTANCE);

    /* compiled from: TileDrawable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photopager/renderer/content/tile/TileDrawable$ProgressiveDisplayType;", "", "(Ljava/lang/String;I)V", "PROGRESSIVE", "PROGRESSIVE_NOT_PREPARE", "PROGRESSIVE_ONLY_PART_VISIBLE", "PROGRESSIVE_ONLY_FULL_VISIBLE", "photopager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public enum ProgressiveDisplayType {
        PROGRESSIVE,
        PROGRESSIVE_NOT_PREPARE,
        PROGRESSIVE_ONLY_PART_VISIBLE,
        PROGRESSIVE_ONLY_FULL_VISIBLE
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cacheLevelOffsetLimit changed";
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $value;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(TileDrawable tileDrawable, int i) {
            super(0);
            this.this$0 = tileDrawable;
            this.$value = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setOrientation, orientation = " + this.this$0.z + ", newValue = " + this.$value;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ RectF $value;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(TileDrawable tileDrawable, RectF rectF) {
            super(0);
            this.this$0 = tileDrawable;
            this.$value = rectF;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setContentVisibleRate, contentVisibleRate = " + this.this$0.y + ", newValue = " + this.$value;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Rect $value;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(TileDrawable tileDrawable, Rect rect) {
            super(0);
            this.this$0 = tileDrawable;
            this.$value = rect;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setDisplayBounds, displayBounds = " + this.this$0.x + ", newValue = " + this.$value;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ Rect $this_apply;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(TileDrawable tileDrawable, Canvas canvas, Rect rect) {
            super(0);
            this.this$0 = tileDrawable;
            this.$canvas = canvas;
            this.$this_apply = rect;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            TileDrawable tileDrawable = this.this$0;
            Canvas canvas = this.$canvas;
            Rect rect = this.$this_apply;
            Bitmap bitmap = tileDrawable.k;
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    n85.b(tileDrawable.d, new x7m(bitmap));
                }
                qv5 qv5 = tileDrawable.r;
                qv5.c.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
                float width = ((float) bitmap.getWidth()) / ((float) tileDrawable.l);
                float height = ((float) bitmap.getHeight()) / ((float) tileDrawable.m);
                qv5.b.set((int) (((float) rect.left) * width), (int) (((float) rect.top) * height), (int) (((float) rect.right) * width), (int) (((float) rect.bottom) * height));
                tileDrawable.e(bitmap, canvas);
            }
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $canDrawTile;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, TileDrawable tileDrawable) {
            super(0);
            this.$canDrawTile = z;
            this.this$0 = tileDrawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "canDrawTile: " + this.$canDrawTile + ", isContentFullVisible: " + this.this$0.s;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ Canvas $canvas;
        final /* synthetic */ float $length;
        final /* synthetic */ int $size;
        final /* synthetic */ Rect $this_apply;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Rect rect, int i, TileDrawable tileDrawable, Canvas canvas, float f) {
            super(0);
            this.$this_apply = rect;
            this.$size = i;
            this.this$0 = tileDrawable;
            this.$canvas = canvas;
            this.$length = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            int i;
            int i2;
            int i3;
            TileDrawable tileDrawable;
            n8m n8m;
            Bitmap bitmap;
            Bitmap bitmap2;
            Rect rect = this.$this_apply;
            IntProgression step = RangesKt.step(RangesKt.until(rect.top, rect.bottom), this.$size);
            int first = step.getFirst();
            int last = step.getLast();
            int step2 = step.getStep();
            if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
                while (true) {
                    Rect rect2 = this.$this_apply;
                    IntProgression step3 = RangesKt.step(RangesKt.until(rect2.left, rect2.right), this.$size);
                    int first2 = step3.getFirst();
                    int last2 = step3.getLast();
                    int step4 = step3.getStep();
                    if ((step4 > 0 && first2 <= last2) || (step4 < 0 && last2 <= first2)) {
                        while (true) {
                            TileDrawable tileDrawable2 = this.this$0;
                            Canvas canvas = this.$canvas;
                            int i4 = tileDrawable2.o.b;
                            float f = this.$length;
                            j7m j7m = tileDrawable2.q;
                            j7m.getClass();
                            LongSparseArray<n8m> longSparseArray = j7m.f5794a;
                            n8m n8m2 = longSparseArray.get(((((long) first) | (((long) first2) << 16)) << 16) | ((long) i4));
                            qv5 qv5 = tileDrawable2.r;
                            Rect rect3 = qv5.b;
                            int i5 = tileDrawable2.i;
                            rect3.set(0, 0, i5, i5);
                            float f2 = (float) first2;
                            i = last;
                            float f3 = (float) first;
                            i2 = step2;
                            qv5.c.set(f2, f3, f2 + f, f + f3);
                            Rect rect4 = qv5.b;
                            if (n8m2 == null || (bitmap2 = n8m2.f) == null || bitmap2.isRecycled()) {
                                jmb jmb = tileDrawable2.o;
                                int i6 = i4 + 1;
                                if (jmb.c <= i6 && i6 <= jmb.d) {
                                    int i7 = i5 << i6;
                                    i3 = last2;
                                    tileDrawable = tileDrawable2;
                                    n8m = longSparseArray.get((((((long) ((first2 / i7) * i7)) << 16) | ((long) ((first / i7) * i7))) << 16) | ((long) i6));
                                } else {
                                    i3 = last2;
                                    tileDrawable = tileDrawable2;
                                    n8m = null;
                                }
                                if (!(n8m == null || (bitmap = n8m.f) == null)) {
                                    Rect rect5 = n8m.f7491a;
                                    if (first2 == rect5.left) {
                                        rect4.left /= 2;
                                        rect4.right /= 2;
                                    } else {
                                        rect4.left = (rect4.left + i5) / 2;
                                        rect4.right = (rect4.right + i5) / 2;
                                    }
                                    if (first == rect5.top) {
                                        rect4.top /= 2;
                                        rect4.bottom /= 2;
                                    } else {
                                        rect4.top = (rect4.top + i5) / 2;
                                        rect4.bottom = (i5 + rect4.bottom) / 2;
                                    }
                                    if (!bitmap.isRecycled()) {
                                        Insets insets = n8m.d;
                                        rect4.offset(insets.left, insets.top);
                                        tileDrawable.j(bitmap, canvas);
                                        tileDrawable.e(bitmap, canvas);
                                    }
                                }
                            } else {
                                Insets insets2 = n8m2.d;
                                rect4.offset(insets2.left, insets2.top);
                                tileDrawable2.j(bitmap2, canvas);
                                tileDrawable2.e(bitmap2, canvas);
                                i3 = last2;
                            }
                            TileDrawable tileDrawable3 = this.this$0;
                            if (tileDrawable3.b) {
                                this.$canvas.drawRect(tileDrawable3.r.c, tileDrawable3.t);
                            }
                            if (first2 == i3) {
                                break;
                            }
                            first2 += step4;
                            last2 = i3;
                            step4 = step4;
                            last = i;
                            step2 = i2;
                        }
                    } else {
                        i2 = step2;
                        i = last;
                    }
                    if (first != i) {
                        first += i2;
                        last = i;
                        step2 = i2;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function2<Rect, Integer, Unit> {
        final /* synthetic */ c7m $tileAdapter;
        final /* synthetic */ TileDrawable this$0;

        /* compiled from: TileDrawable.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $level;
            final /* synthetic */ Rect $rect;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Rect rect, int i) {
                super(0);
                this.$rect = rect;
                this.$level = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "notifyLayoutTiles rect=" + this.$rect + ", level=" + this.$level;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(TileDrawable tileDrawable, c7m c7m) {
            super(2);
            this.this$0 = tileDrawable;
            this.$tileAdapter = c7m;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Rect rect, Integer num) {
            invoke(rect, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Rect rect, int i) {
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(rect, "rect");
            TileDrawable tileDrawable = this.this$0;
            if (tileDrawable.b) {
                n85.b(tileDrawable.d, new a(rect, i));
            }
            j7m j7m = this.this$0.q;
            int i2 = rect.left;
            int i3 = rect.top;
            j7m.getClass();
            n8m n8m = this.this$0.q.f5794a.get((((((long) i2) << 16) | ((long) i3)) << 16) | ((long) i));
            if (n8m != null) {
                TileDrawable tileDrawable2 = this.this$0;
                c7m c7m = this.$tileAdapter;
                j7m j7m2 = tileDrawable2.q;
                HashMap<Integer, Rect> hashMap = tileDrawable2.p.f10700a;
                j7m2.getClass();
                jmb jmb = tileDrawable2.o;
                if (j7m.a(i, rect, jmb, hashMap)) {
                    if (!((i == jmb.b && tileDrawable2.f15195a == ProgressiveDisplayType.PROGRESSIVE_NOT_PREPARE) || (bitmap = n8m.f) == null)) {
                        bitmap.prepareToDraw();
                    }
                    if (i == jmb.b) {
                        tileDrawable2.invalidateSelf();
                        return;
                    }
                    return;
                }
                c7m.k(n8m);
            }
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ float $scale;
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(TileDrawable tileDrawable, float f) {
            super(0);
            this.this$0 = tileDrawable;
            this.$scale = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBoundsChange, oldScale = " + this.this$0.o.f5956a + ", newScale = " + this.$scale;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLayoutChange displayBounds is invalid";
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isDecodeRectChange;
        final /* synthetic */ boolean $shouldRequestTiles;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z, boolean z2) {
            super(0);
            this.$shouldRequestTiles = z;
            this.$isDecodeRectChange = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onLayoutChange] shouldRequestTiles=" + this.$shouldRequestTiles + ", isDecodeRectChange=" + this.$isDecodeRectChange;
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<ThreadLocal<Paint>> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ThreadLocal<Paint> invoke() {
            return new ThreadLocal<>();
        }
    }

    /* compiled from: TileDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ TileDrawable this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(TileDrawable tileDrawable) {
            super(0);
            this.this$0 = tileDrawable;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("release release thumbnail.hashCode ");
            Bitmap bitmap = this.this$0.k;
            sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
            sb.append(" thumbnail:");
            return lg2.b(sb, this.this$0.k, ' ');
        }
    }

    public TileDrawable(c7m c7m, int i2, Insets insets, int i3, int i4, ProgressiveDisplayType progressiveDisplayType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(c7m, "tileAdapter");
        Intrinsics.checkNotNullParameter(insets, "tilePadding");
        Intrinsics.checkNotNullParameter(progressiveDisplayType, "progressiveDisplayType");
        this.f15195a = progressiveDisplayType;
        this.b = z;
        this.c = z2;
        this.h = RangesKt.coerceAtLeast(i3, 0);
        int coerceAtLeast = RangesKt.coerceAtLeast(i2, 0);
        this.i = coerceAtLeast;
        Insets of = Insets.of(RangesKt.coerceAtLeast(insets.left, 0), RangesKt.coerceAtLeast(insets.top, 0), RangesKt.coerceAtLeast(insets.right, 0), RangesKt.coerceAtLeast(insets.bottom, 0));
        Intrinsics.checkNotNullExpressionValue(of, "of(\n        tilePadding.…om.coerceAtLeast(0)\n    )");
        this.j = of;
        c7m.h();
        this.o = new jmb(RangesKt.coerceAtLeast(Integer.MAX_VALUE, 0), i4, i2, 15);
        this.r = new qv5(coerceAtLeast);
        TextPaint textPaint = new TextPaint();
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setColor(-7829368);
        textPaint.setPathEffect(new DashPathEffect(new float[]{20.0f, 10.0f}, 0.0f));
        textPaint.setStrokeWidth(15.0f);
        this.t = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setStyle(Paint.Style.STROKE);
        textPaint2.setColor(InputDeviceCompat.SOURCE_ANY);
        textPaint2.setPathEffect(new DashPathEffect(new float[]{20.0f, 10.0f}, 0.0f));
        textPaint2.setStrokeWidth(15.0f);
        textPaint2.setAlpha(128);
        this.u = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        textPaint3.setStyle(Paint.Style.FILL);
        textPaint3.setColor(-16711681);
        textPaint3.setAlpha(128);
        this.v = textPaint3;
        this.w = c7m;
        c7m.e().f3147a.add(this);
        c7m.n();
        c7m.m();
        this.B = new h(this, c7m);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r2v13, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r2v15, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    private final void i() {
        String str;
        String str2;
        boolean z;
        int i2;
        jmb jmb;
        boolean z2;
        LongSparseArray<n8m> longSparseArray;
        int i3;
        int i4;
        int i5;
        Rect rect;
        c7m c7m;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        float f2;
        boolean z4;
        u8m u8m;
        Rect rect2 = this.x;
        boolean isEmpty = rect2.isEmpty();
        String str3 = this.d;
        if (isEmpty) {
            n85.b(str3, j.INSTANCE);
            return;
        }
        RectF rectF = this.y;
        int i10 = this.l;
        int i11 = this.m;
        int i12 = this.z;
        u8m u8m2 = this.p;
        u8m2.getClass();
        Intrinsics.checkNotNullParameter(rectF, "visibleRate");
        Intrinsics.checkNotNullParameter(rect2, "displayBounds");
        jmb jmb2 = this.o;
        String str4 = "levelInfo";
        Intrinsics.checkNotNullParameter(jmb2, str4);
        String str5 = "TileLayouter";
        n85.b(str5, new s8m(i12, rectF));
        int i13 = jmb2.c;
        int i14 = jmb2.d;
        HashMap<Integer, Rect> hashMap = u8m2.f10700a;
        if (i13 <= i14) {
            z = false;
            while (true) {
                int width = rect2.width();
                int height = rect2.height();
                int i15 = i10 >> i13;
                str2 = str4;
                int i16 = i11 >> i13;
                str = str3;
                if (i12 % 180 == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f2 = (float) i15;
                } else {
                    f2 = (float) i16;
                }
                float f3 = (float) width;
                float f4 = f2 / f3;
                Rect rect3 = new Rect();
                float f5 = (float) height;
                rect3.set((int) (rectF.left * f3), (int) (rectF.top * f5), (int) (f3 * rectF.right), (int) (f5 * rectF.bottom));
                Rect rect4 = new Rect(rect3);
                if (f4 == 1.0f) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z4) {
                    rect4.left = (int) ((((float) rect4.left) * f4) + 0.5f);
                    rect4.top = (int) ((((float) rect4.top) * f4) + 0.5f);
                    rect4.right = (int) ((((float) rect4.right) * f4) + 0.5f);
                    rect4.bottom = (int) ((((float) rect4.bottom) * f4) + 0.5f);
                }
                Rect rect5 = new Rect();
                Intrinsics.checkNotNullParameter(rect5, "destRect");
                Intrinsics.checkNotNullParameter(rect4, "srcRect");
                if (i12 == 0) {
                    rect5.set(rect4);
                } else if (i12 == 90) {
                    rect5.left = rect4.top;
                    rect5.top = i16 - rect4.right;
                    rect5.right = rect4.bottom;
                    rect5.bottom = i16 - rect4.left;
                } else if (i12 == 180) {
                    rect5.left = i15 - rect4.right;
                    rect5.top = i16 - rect4.bottom;
                    rect5.right = i15 - rect4.left;
                    rect5.bottom = i16 - rect4.top;
                } else if (i12 == 270) {
                    rect5.left = i15 - rect4.bottom;
                    rect5.top = rect4.left;
                    rect5.right = i15 - rect4.top;
                    rect5.bottom = rect4.right;
                }
                int i17 = rect5.left;
                int i18 = this.i;
                Rect rect6 = new Rect((i17 / i18) * i18, (rect5.top / i18) * i18, ((rect5.right / i18) + 1) * i18, ((rect5.bottom / i18) + 1) * i18);
                int i19 = rect6.left << i13;
                rect6.left = i19;
                rect6.top <<= i13;
                rect6.right <<= i13;
                rect6.bottom <<= i13;
                i2 = 0;
                rect6.left = RangesKt.coerceAtLeast(i19, 0);
                rect6.top = RangesKt.coerceAtLeast(rect6.top, 0);
                rect6.right = RangesKt.coerceAtMost(rect6.right, i10);
                rect6.bottom = RangesKt.coerceAtMost(rect6.bottom, i11);
                if (!Intrinsics.areEqual(rect6, hashMap.get(Integer.valueOf(i13)))) {
                    z = true;
                }
                hashMap.put(Integer.valueOf(i13), rect6);
                jmb = jmb2;
                if (i13 == jmb.b) {
                    u8m = u8m2;
                    u8m.b = rect6;
                } else {
                    u8m = u8m2;
                }
                n85.b(str5, new t8m(i13, rect6));
                if (i13 == i14) {
                    break;
                }
                i13++;
                str5 = str5;
                i14 = i14;
                str4 = str2;
                jmb2 = jmb;
                u8m2 = u8m;
                rect2 = rect2;
                str3 = str;
            }
        } else {
            str = str3;
            jmb = jmb2;
            str2 = str4;
            i2 = 0;
            z = false;
        }
        Iterator<Map.Entry<Integer, Rect>> it = hashMap.entrySet().iterator();
        boolean z5 = z;
        while (it.hasNext()) {
            int i20 = jmb.c;
            int i21 = jmb.d;
            Integer key = it.next().getKey();
            Intrinsics.checkNotNullExpressionValue(key, "visibleSourceAreasIterator.next().key");
            int intValue = key.intValue();
            if (i20 > intValue || intValue > i21) {
                i9 = i2;
            } else {
                i9 = 1;
            }
            if (i9 == 0) {
                it.remove();
                z5 = true;
            }
        }
        if (z5 || !g()) {
            z2 = 1;
        } else {
            z2 = i2;
        }
        n85.b(str, new k(z2, z5));
        if (z2 != 0) {
            int i22 = this.i;
            h hVar = this.B;
            j7m j7m = this.q;
            j7m.getClass();
            c7m c7m2 = this.w;
            Intrinsics.checkNotNullParameter(c7m2, "tileAdapter");
            Intrinsics.checkNotNullParameter(jmb, str2);
            Intrinsics.checkNotNullParameter(hashMap, "visibleSourceAreas");
            Insets insets = this.j;
            Intrinsics.checkNotNullParameter(insets, "tilePadding");
            Intrinsics.checkNotNullParameter(hVar, "invalidateCallback");
            n85.b("TileCacheManager", i7m.INSTANCE);
            while (true) {
                longSparseArray = j7m.f5794a;
                if (i2 >= longSparseArray.size()) {
                    break;
                }
                n8m valueAt = longSparseArray.valueAt(i2);
                if (valueAt != null && !j7m.a(valueAt.b, valueAt.f7491a, jmb, hashMap)) {
                    longSparseArray.removeAt(i2);
                    c7m2.k(valueAt);
                    i2--;
                }
                i2++;
            }
            int i23 = jmb.b;
            int i24 = i22 << i23;
            Rect rect7 = hashMap.get(Integer.valueOf(i23));
            if (rect7 != null) {
                IntProgression step = RangesKt.step(RangesKt.until(rect7.top, rect7.bottom), i24);
                int first = step.getFirst();
                int last = step.getLast();
                int step2 = step.getStep();
                if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
                    int i25 = first;
                    while (true) {
                        IntProgression step3 = RangesKt.step(RangesKt.until(rect7.left, rect7.right), i24);
                        int first2 = step3.getFirst();
                        int last2 = step3.getLast();
                        int step4 = step3.getStep();
                        if ((step4 > 0 && first2 <= last2) || (step4 < 0 && last2 <= first2)) {
                            int i26 = first2;
                            while (true) {
                                rect = rect7;
                                long j2 = ((long) i23) | (((((long) i26) << 16) | ((long) i25)) << 16);
                                if (longSparseArray.get(j2) == null) {
                                    Rect rect8 = new Rect(i26, i25, i26 + i24, i25 + i24);
                                    i5 = i24;
                                    Insets of = Insets.of(Math.min(i26, insets.left), Math.min(i25, insets.top), insets.right, insets.bottom);
                                    Intrinsics.checkNotNullExpressionValue(of, "of(paddingStart, padding…ight, tilePadding.bottom)");
                                    i4 = i23;
                                    i8 = i26;
                                    i3 = i22;
                                    i7 = last2;
                                    i6 = i25;
                                    n8m n8m = new n8m(rect8, i23, i22, of, hVar);
                                    longSparseArray.put(j2, n8m);
                                    c7m = c7m2;
                                    c7m.j(n8m);
                                } else {
                                    i4 = i23;
                                    i3 = i22;
                                    i5 = i24;
                                    i8 = i26;
                                    i7 = last2;
                                    i6 = i25;
                                    c7m = c7m2;
                                }
                                if (i8 == i7) {
                                    break;
                                }
                                i26 = i8 + step4;
                                i25 = i6;
                                last2 = i7;
                                c7m2 = c7m;
                                rect7 = rect;
                                i24 = i5;
                                i23 = i4;
                                i22 = i3;
                            }
                        } else {
                            i4 = i23;
                            i3 = i22;
                            i5 = i24;
                            i6 = i25;
                            rect = rect7;
                            c7m = c7m2;
                        }
                        if (i6 == last) {
                            break;
                        }
                        i25 = i6 + step2;
                        c7m2 = c7m;
                        rect7 = rect;
                        i24 = i5;
                        i23 = i4;
                        i22 = i3;
                    }
                }
            }
        }
        invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.e7m
    public final void a() {
        m(this.w.d());
    }

    @Override // com.oplus.aiunit.vision.p0m
    public final void b(Paint paint) {
        Lazy lazy = this.A;
        if (paint == null) {
            ((ThreadLocal) lazy.getValue()).remove();
        } else {
            ((ThreadLocal) lazy.getValue()).set(paint);
        }
    }

    @Override // com.oplus.aiunit.vision.e7m
    public final void c() {
        int i2;
        c7m c7m = this.w;
        this.l = c7m.b();
        this.m = c7m.a();
        c7m.i();
        this.n = -3;
        m(c7m.d());
        c7m.h();
        int i3 = 0;
        int coerceAtLeast = RangesKt.coerceAtLeast(Integer.MAX_VALUE, 0);
        jmb jmb = this.o;
        jmb.e = coerceAtLeast;
        Bitmap bitmap = this.k;
        if (bitmap != null) {
            i2 = bitmap.getWidth();
        } else {
            i2 = c7m.g();
        }
        int i4 = this.l;
        if (i2 > 0) {
            float f2 = (((float) i4) * 1.0f) / ((float) i2);
            int i5 = 0;
            while (i5 < 31 && ((float) (1 << i5)) < f2) {
                i5++;
            }
            i3 = Math.max(0, i5 - 1);
        }
        jmb.h = RangesKt.coerceAtMost(i3, jmb.e);
        h();
        i();
    }

    @Override // com.oplus.aiunit.vision.e7m
    public final void d() {
        c7m c7m = this.w;
        c7m.g();
        c7m.f();
        this.k = c7m.l();
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x006c A[Catch: all -> 0x00c3, TRY_ENTER, TryCatch #0 {all -> 0x00c3, blocks: (B:3:0x0010, B:6:0x0017, B:8:0x0025, B:11:0x0046, B:14:0x004b, B:16:0x004f, B:19:0x0054, B:21:0x0058, B:26:0x0061, B:31:0x006c, B:33:0x0078, B:35:0x0087, B:37:0x0095, B:39:0x00bc), top: B:45:0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0078 A[Catch: all -> 0x00c3, TryCatch #0 {all -> 0x00c3, blocks: (B:3:0x0010, B:6:0x0017, B:8:0x0025, B:11:0x0046, B:14:0x004b, B:16:0x004f, B:19:0x0054, B:21:0x0058, B:26:0x0061, B:31:0x006c, B:33:0x0078, B:35:0x0087, B:37:0x0095, B:39:0x00bc), top: B:45:0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0087 A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:3:0x0010, B:6:0x0017, B:8:0x0025, B:11:0x0046, B:14:0x004b, B:16:0x004f, B:19:0x0054, B:21:0x0058, B:26:0x0061, B:31:0x006c, B:33:0x0078, B:35:0x0087, B:37:0x0095, B:39:0x00bc), top: B:45:0x0010 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00bc A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:3:0x0010, B:6:0x0017, B:8:0x0025, B:11:0x0046, B:14:0x004b, B:16:0x004f, B:19:0x0054, B:21:0x0058, B:26:0x0061, B:31:0x006c, B:33:0x0078, B:35:0x0087, B:37:0x0095, B:39:0x00bc), top: B:45:0x0010 }] */
    @Override // android.graphics.drawable.Drawable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void draw(android.graphics.Canvas r13) {
        /*
            r12 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.oplus.aiunit.vision.qv5 r0 = r12.r
            android.graphics.Matrix r0 = r0.d
            int r1 = r13.save()
            r13.concat(r0)
            boolean r0 = r12.g     // Catch: all -> 0x00c3
            com.oplus.aiunit.vision.u8m r2 = r12.p
            r3 = 0
            if (r0 == 0) goto L_0x0024
            android.graphics.Rect r0 = r2.b     // Catch: all -> 0x00c3
            android.graphics.RectF r4 = new android.graphics.RectF     // Catch: all -> 0x00c3
            r4.<init>(r0)     // Catch: all -> 0x00c3
            r0 = 0
            int r0 = r13.saveLayer(r4, r0)     // Catch: all -> 0x00c3
            goto L_0x0025
        L_0x0024:
            r0 = r3
        L_0x0025:
            com.oplus.aiunit.vision.jmb r4 = r12.o     // Catch: all -> 0x00c3
            int r4 = r4.b     // Catch: all -> 0x00c3
            int r5 = r12.i     // Catch: all -> 0x00c3
            int r4 = r5 << r4
            int r7 = kotlin.ranges.RangesKt.coerceAtLeast(r4, r3)     // Catch: all -> 0x00c3
            float r10 = (float) r7     // Catch: all -> 0x00c3
            android.graphics.Rect r6 = r2.b     // Catch: all -> 0x00c3
            android.graphics.Xfermode r4 = r12.e     // Catch: all -> 0x00c3
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$e r5 = new com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$e     // Catch: all -> 0x00c3
            r5.<init>(r12, r13, r6)     // Catch: all -> 0x00c3
            r12.p(r4, r5)     // Catch: all -> 0x00c3
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r4 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE     // Catch: all -> 0x00c3
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r5 = r12.f15195a     // Catch: all -> 0x00c3
            r8 = 1
            if (r5 != r4) goto L_0x0046
            goto L_0x005c
        L_0x0046:
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r4 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE_NOT_PREPARE     // Catch: all -> 0x00c3
            if (r5 != r4) goto L_0x004b
            goto L_0x005c
        L_0x004b:
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r4 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE_ONLY_PART_VISIBLE     // Catch: all -> 0x00c3
            if (r5 != r4) goto L_0x0054
            boolean r4 = r12.s     // Catch: all -> 0x00c3
            if (r4 != 0) goto L_0x0054
            goto L_0x005c
        L_0x0054:
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r4 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE_ONLY_FULL_VISIBLE     // Catch: all -> 0x00c3
            if (r5 != r4) goto L_0x005e
            boolean r4 = r12.s     // Catch: all -> 0x00c3
            if (r4 == 0) goto L_0x005e
        L_0x005c:
            r4 = r8
            goto L_0x005f
        L_0x005e:
            r4 = r3
        L_0x005f:
            if (r4 != 0) goto L_0x0067
            boolean r4 = r12.g()     // Catch: all -> 0x00c3
            if (r4 == 0) goto L_0x0068
        L_0x0067:
            r3 = r8
        L_0x0068:
            boolean r4 = r12.b
            if (r4 == 0) goto L_0x0076
            java.lang.String r5 = r12.d     // Catch: all -> 0x00c3
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$f r8 = new com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$f     // Catch: all -> 0x00c3
            r8.<init>(r3, r12)     // Catch: all -> 0x00c3
            com.oplus.aiunit.vision.n85.b(r5, r8)     // Catch: all -> 0x00c3
        L_0x0076:
            if (r3 == 0) goto L_0x0085
            android.graphics.Xfermode r3 = r12.f     // Catch: all -> 0x00c3
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$g r11 = new com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$g     // Catch: all -> 0x00c3
            r5 = r11
            r8 = r12
            r9 = r13
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: all -> 0x00c3
            r12.p(r3, r11)     // Catch: all -> 0x00c3
        L_0x0085:
            if (r4 == 0) goto L_0x00ba
            android.graphics.Rect r2 = r2.b     // Catch: all -> 0x00c3
            android.text.TextPaint r3 = r12.u     // Catch: all -> 0x00c3
            r13.drawRect(r2, r3)     // Catch: all -> 0x00c3
            int r2 = r13.getWidth()     // Catch: all -> 0x00c3
            float r2 = (float) r2
            android.graphics.RectF r3 = r12.y
            float r4 = r3.left     // Catch: all -> 0x00c3
            float r6 = r2 * r4
            int r2 = r13.getHeight()     // Catch: all -> 0x00c3
            float r2 = (float) r2     // Catch: all -> 0x00c3
            float r4 = r3.top     // Catch: all -> 0x00c3
            float r7 = r2 * r4
            int r2 = r13.getWidth()     // Catch: all -> 0x00c3
            float r2 = (float) r2     // Catch: all -> 0x00c3
            float r4 = r3.right     // Catch: all -> 0x00c3
            float r8 = r2 * r4
            int r2 = r13.getHeight()     // Catch: all -> 0x00c3
            float r2 = (float) r2     // Catch: all -> 0x00c3
            float r3 = r3.bottom     // Catch: all -> 0x00c3
            float r9 = r2 * r3
            android.text.TextPaint r10 = r12.v     // Catch: all -> 0x00c3
            r5 = r13
            r5.drawRect(r6, r7, r8, r9, r10)     // Catch: all -> 0x00c3
        L_0x00ba:
            if (r0 <= 0) goto L_0x00bf
            r13.restoreToCount(r0)     // Catch: all -> 0x00c3
        L_0x00bf:
            r13.restoreToCount(r1)
            return
        L_0x00c3:
            r12 = move-exception
            r13.restoreToCount(r1)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.draw(android.graphics.Canvas):void");
    }

    public final void e(Bitmap bitmap, Canvas canvas) {
        Paint paint = (Paint) ((ThreadLocal) this.A.getValue()).get();
        qv5 qv5 = this.r;
        if (paint == null) {
            paint = qv5.a();
        }
        canvas.drawBitmap(bitmap, qv5.b, qv5.c, paint);
    }

    public final boolean g() {
        int i2;
        Bitmap bitmap;
        Rect rect = this.p.b;
        jmb jmb = this.o;
        int coerceAtLeast = RangesKt.coerceAtLeast(this.i << jmb.b, 0);
        int i3 = jmb.b;
        IntProgression step = RangesKt.step(RangesKt.until(rect.top, rect.bottom), coerceAtLeast);
        int first = step.getFirst();
        int last = step.getLast();
        int step2 = step.getStep();
        if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
            while (true) {
                IntProgression step3 = RangesKt.step(RangesKt.until(rect.left, rect.right), coerceAtLeast);
                int first2 = step3.getFirst();
                int last2 = step3.getLast();
                int step4 = step3.getStep();
                if ((step4 > 0 && first2 <= last2) || (step4 < 0 && last2 <= first2)) {
                    while (true) {
                        j7m j7m = this.q;
                        j7m.getClass();
                        i2 = step2;
                        LongSparseArray<n8m> longSparseArray = j7m.f5794a;
                        n8m n8m = longSparseArray.get(((((long) first) | (((long) first2) << 16)) << 16) | ((long) i3));
                        if (n8m != null) {
                            bitmap = n8m.f;
                        } else {
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            if (first2 == last2) {
                                break;
                            }
                            first2 += step4;
                            step2 = i2;
                        } else {
                            return false;
                        }
                    }
                } else {
                    i2 = step2;
                }
                if (first == last) {
                    break;
                }
                first += i2;
                step2 = i2;
            }
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        boolean z;
        if (this.z % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.m;
        }
        return this.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        boolean z;
        if (this.z % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.l;
        }
        return this.m;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.n;
    }

    public final void h() {
        float f2;
        boolean z;
        int intrinsicWidth = getIntrinsicWidth();
        int intrinsicHeight = getIntrinsicHeight();
        Rect rect = this.x;
        int coerceAtMost = RangesKt.coerceAtMost(rect.width(), getIntrinsicWidth());
        float f3 = (float) intrinsicWidth;
        float f4 = (float) intrinsicHeight;
        float f5 = (float) coerceAtMost;
        float coerceAtMost2 = (float) RangesKt.coerceAtMost(rect.height(), getIntrinsicHeight());
        if (f3 / f4 < f5 / coerceAtMost2) {
            f2 = f5 / f3;
        } else {
            f2 = coerceAtMost2 / f4;
        }
        n85.b(this.d, new i(this, f2));
        jmb jmb = this.o;
        if (jmb.f5956a == f2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            jmb.f5956a = 1.0f / f2;
            jmb.a(this.h, getIntrinsicWidth(), getIntrinsicHeight(), this.s, this.c);
        }
    }

    public void j(Bitmap bitmap, Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(bitmap, "tileBitmap");
    }

    public final void k() {
        n85.b(this.d, new m(this));
        j7m j7m = this.q;
        LongSparseArray<n8m> longSparseArray = j7m.f5794a;
        int size = longSparseArray.size();
        int i2 = 0;
        while (true) {
            c7m c7m = this.w;
            if (i2 < size) {
                longSparseArray.keyAt(i2);
                n8m valueAt = longSparseArray.valueAt(i2);
                if (valueAt != null) {
                    c7m.k(valueAt);
                }
                i2++;
            } else {
                j7m.f5794a.clear();
                c7m.release();
                return;
            }
        }
    }

    public final void l(int i2) {
        if (this.h != i2) {
            this.h = i2;
            jmb jmb = this.o;
            int i3 = jmb.c;
            int i4 = jmb.d;
            jmb.a(i2, getIntrinsicWidth(), getIntrinsicHeight(), this.s, this.c);
            if (jmb.c != i3 || jmb.d != i4) {
                n85.b(this.d, a.INSTANCE);
                i();
            }
        }
    }

    public final void m(int i2) {
        n85.b(this.d, new b(this, i2));
        int i3 = i2 % 360;
        if (this.z != i3) {
            this.z = i3;
            h();
            i();
            int i4 = this.z;
            int i5 = this.l;
            int i6 = this.m;
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Matrix matrix = this.r.d;
            matrix.reset();
            matrix.postRotate((float) i4, ((float) i5) * 0.5f, ((float) i6) * 0.5f);
            matrix.postTranslate(((float) (intrinsicWidth - i5)) * 0.5f, ((float) (intrinsicHeight - i6)) * 0.5f);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0066 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n(android.graphics.RectF r11) {
        /*
            r10 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.oplus.aiunit.vision.ing r0 = com.oplus.aiunit.vision.n85.f7485a
            boolean r0 = r0.b
            java.lang.String r1 = r10.d
            if (r0 == 0) goto L_0x0016
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$c r0 = new com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$c
            r0.<init>(r10, r11)
            com.oplus.aiunit.vision.n85.e(r1, r0)
        L_0x0016:
            float r0 = r11.left
            r2 = 0
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            float r3 = r11.top
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r2)
            float r4 = r11.right
            r5 = 1065353216(0x3f800000, float:1.0)
            float r4 = kotlin.ranges.RangesKt.coerceAtMost(r4, r5)
            float r11 = r11.bottom
            float r11 = kotlin.ranges.RangesKt.coerceAtMost(r11, r5)
            android.graphics.RectF r6 = r10.y
            float r7 = r6.left
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r8 = 0
            r9 = 1
            if (r7 != 0) goto L_0x003d
            r7 = r9
            goto L_0x003e
        L_0x003d:
            r7 = r8
        L_0x003e:
            if (r7 == 0) goto L_0x0063
            float r7 = r6.top
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0048
            r7 = r9
            goto L_0x0049
        L_0x0048:
            r7 = r8
        L_0x0049:
            if (r7 == 0) goto L_0x0063
            float r7 = r6.right
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 != 0) goto L_0x0053
            r7 = r9
            goto L_0x0054
        L_0x0053:
            r7 = r8
        L_0x0054:
            if (r7 == 0) goto L_0x0063
            float r7 = r6.bottom
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x005e
            r7 = r9
            goto L_0x005f
        L_0x005e:
            r7 = r8
        L_0x005f:
            if (r7 == 0) goto L_0x0063
            r7 = r9
            goto L_0x0064
        L_0x0063:
            r7 = r8
        L_0x0064:
            if (r7 == 0) goto L_0x0067
            return
        L_0x0067:
            r6.set(r0, r3, r4, r11)
            float r11 = r6.left
            float r11 = r11 - r2
            float r11 = java.lang.Math.abs(r11)
            float r0 = r6.top
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            float r2 = r6.right
            float r2 = r2 - r5
            float r2 = java.lang.Math.abs(r2)
            float r3 = r6.bottom
            float r3 = r3 - r5
            float r3 = java.lang.Math.abs(r3)
            r4 = 1035489772(0x3db851ec, float:0.09)
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x00a5
            int r11 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x00a5
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x00a5
            int r11 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x00a5
            boolean r11 = r10.b
            if (r11 == 0) goto L_0x00a2
            com.oplus.aiunit.vision.y7m r11 = com.oplus.aiunit.vision.y7m.INSTANCE
            com.oplus.aiunit.vision.n85.b(r1, r11)
        L_0x00a2:
            r10.s = r9
            goto L_0x00a7
        L_0x00a5:
            r10.s = r8
        L_0x00a7:
            r10.h()
            r10.i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.n(android.graphics.RectF):void");
    }

    public final void o(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "value");
        if (n85.f7485a.b) {
            n85.e(this.d, new d(this, rect));
        }
        Rect rect2 = this.x;
        if (!Intrinsics.areEqual(rect2, rect)) {
            rect2.set(rect.left, rect.top, rect.right, rect.bottom);
            h();
            i();
        }
    }

    public final void p(Xfermode xfermode, Function0<Unit> function0) {
        if (xfermode == null) {
            function0.invoke();
            return;
        }
        qv5 qv5 = this.r;
        Xfermode xfermode2 = qv5.a().getXfermode();
        qv5.a().setXfermode(xfermode);
        function0.invoke();
        qv5.a().setXfermode(xfermode2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.r.a().setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.r.a().setColorFilter(colorFilter);
    }
}
