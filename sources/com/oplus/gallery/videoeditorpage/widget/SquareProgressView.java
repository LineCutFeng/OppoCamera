package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SquareProgressView.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001R*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/SquareProgressView;", "Landroid/view/View;", "", "value", com.baidu.mapauto.auth.net.a.b, Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getDrawProgress", "()F", "setDrawProgress", "(F)V", "drawProgress", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SquareProgressView extends View {

    /* renamed from: a  reason: collision with root package name */
    public float f15902a;
    public final boolean b;
    public final Paint c;
    public final Paint d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;
    public final int j;
    public final Path k;
    public final PathMeasure l;

    /* compiled from: SquareProgressView.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ IllegalArgumentException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(IllegalArgumentException illegalArgumentException) {
            super(0);
            this.$e = illegalArgumentException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] Illegal argument: " + this.$e.getMessage();
        }
    }

    /* compiled from: SquareProgressView.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Resources.NotFoundException $e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Resources.NotFoundException notFoundException) {
            super(0);
            this.$e = notFoundException;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[init] Resource not found: " + this.$e.getMessage();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressView(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getDrawProgress() {
        return this.f15902a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.f15902a;
        if (f <= 100.0f && f >= 0.0f) {
            super.onDraw(canvas);
            canvas.drawPath(this.k, this.c);
            PathMeasure pathMeasure = this.l;
            float length = pathMeasure.getLength();
            float f2 = this.f;
            float width = ((float) getWidth()) - (f2 * 2.0f);
            float height = ((float) getHeight()) - (f2 * 2.0f);
            float f3 = (width / 2.0f) + (((length - (width * 2.0f)) - (height * 2.0f)) / 4.0f) + height;
            float f4 = (this.f15902a * length) / 100.0f;
            boolean z = this.b;
            Paint paint = this.d;
            if (z) {
                Path path = new Path();
                pathMeasure.getSegment(f3 - f4, f3, path, true);
                canvas.drawPath(path, paint);
                if (f4 > f3) {
                    Path path2 = new Path();
                    pathMeasure.getSegment(length - (f4 - f3), length, path2, true);
                    canvas.drawPath(path2, paint);
                    return;
                }
                return;
            }
            Path path3 = new Path();
            pathMeasure.getSegment(f3, f3 + f4, path3, true);
            canvas.drawPath(path3, paint);
            if (f4 > length - f3) {
                Path path4 = new Path();
                pathMeasure.getSegment(0.0f, (f4 - length) + f3, path4, true);
                canvas.drawPath(path4, paint);
            }
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Path path = this.k;
        path.reset();
        float f = this.h;
        float f2 = this.h;
        float f3 = this.e;
        path.addRoundRect(f, f, ((float) getWidth()) - f2, ((float) getHeight()) - f2, f3, f3, Path.Direction.CW);
        this.l.setPath(path, false);
    }

    public final void setDrawProgress(float f) {
        if (this.f15902a < f) {
            this.f15902a = f;
            invalidate();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SquareProgressView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:19:0x000e */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: android.content.Context */
    /* JADX DEBUG: Multi-variable search result rejected for r8v2, resolved type: android.content.res.TypedArray */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: android.graphics.Paint */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.util.AttributeSet] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object, android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SquareProgressView(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10) {
        /*
            r6 = this;
            java.lang.String r0 = "SquareProgressView"
            r1 = r10 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0008
            r8 = r2
        L_0x0008:
            r1 = 4
            r10 = r10 & r1
            r3 = 0
            if (r10 == 0) goto L_0x000e
            r9 = r3
        L_0x000e:
            java.lang.String r10 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r10)
            r6.<init>(r7, r8, r9, r3)
            boolean r10 = com.oplus.gallery.foundation.util.systemcore.ResourceUtils.e(r7)
            r6.b = r10
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            r6.c = r10
            android.graphics.Paint r10 = new android.graphics.Paint
            r10.<init>()
            r6.d = r10
            android.graphics.Path r10 = new android.graphics.Path
            r10.<init>()
            r6.k = r10
            android.graphics.PathMeasure r10 = new android.graphics.PathMeasure
            r10.<init>()
            r6.l = r10
            int[] r10 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressView
            android.content.res.TypedArray r8 = r7.obtainStyledAttributes(r8, r10, r9, r3)
            java.lang.String r9 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            r9 = 3
            int r10 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressView_progressLineRadius     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            android.content.res.Resources r3 = r6.getResources()     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r4 = com.oplus.gallery.videoeditorpage.R$dimen.videoeditor_save_video_layout_radius     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            float r3 = r3.getDimension(r4)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            float r10 = r8.getDimension(r10, r3)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            r6.e = r10     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r3 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressView_progressLineWidth     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            android.content.res.Resources r4 = r6.getResources()     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r5 = com.oplus.gallery.videoeditorpage.R$dimen.videoeditor_save_video_progress_width     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            float r4 = r4.getDimension(r5)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            float r3 = r8.getDimension(r3, r4)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            r6.g = r3     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            r6.h = r3     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            float r10 = r10 + r3
            r6.f = r10     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r10 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressView_progressLineBgColor     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            android.content.res.Resources r3 = r6.getResources()     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r4 = com.oplus.gallery.videoeditorpage.R$color.videoeditor_save_progress_bg_color     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r3 = r3.getColor(r4, r2)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r10 = r8.getColor(r10, r3)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            r6.i = r10     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r10 = com.oplus.gallery.videoeditorpage.R$styleable.SquareProgressView_progressLineColor     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r7 = com.oplus.aiunit.vision.e0m.a(r7)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            int r7 = r8.getColor(r10, r7)     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            r6.j = r7     // Catch: IllegalArgumentException -> 0x009b, NotFoundException -> 0x0091, all -> 0x008f
            goto L_0x00a4
        L_0x008f:
            r6 = move-exception
            goto L_0x00d5
        L_0x0091:
            r7 = move-exception
            com.oplus.gallery.videoeditorpage.widget.SquareProgressView$b r10 = new com.oplus.gallery.videoeditorpage.widget.SquareProgressView$b     // Catch: all -> 0x008f
            r10.<init>(r7)     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.kg8.s(r0, r9, r2, r10, r1)     // Catch: all -> 0x008f
            goto L_0x00a4
        L_0x009b:
            r7 = move-exception
            com.oplus.gallery.videoeditorpage.widget.SquareProgressView$a r10 = new com.oplus.gallery.videoeditorpage.widget.SquareProgressView$a     // Catch: all -> 0x008f
            r10.<init>(r7)     // Catch: all -> 0x008f
            com.oplus.aiunit.vision.kg8.s(r0, r9, r2, r10, r1)     // Catch: all -> 0x008f
        L_0x00a4:
            r8.recycle()
            int r7 = r6.i
            android.graphics.Paint r8 = r6.c
            r8.setColor(r7)
            float r7 = r6.g
            r8.setStrokeWidth(r7)
            r9 = 1
            r8.setAntiAlias(r9)
            r8.setDither(r9)
            android.graphics.Paint$Style r10 = android.graphics.Paint.Style.STROKE
            r8.setStyle(r10)
            int r8 = r6.j
            android.graphics.Paint r6 = r6.d
            r6.setColor(r8)
            r6.setStrokeWidth(r7)
            r6.setAntiAlias(r9)
            r6.setDither(r9)
            android.graphics.Paint$Style r7 = android.graphics.Paint.Style.STROKE
            r6.setStyle(r7)
            return
        L_0x00d5:
            r8.recycle()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.SquareProgressView.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
