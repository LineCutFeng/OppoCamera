package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.SizeF;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LnSDragShadowBuilder.kt */
@SourceDebugExtension({"SMAP\nLnSDragShadowBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LnSDragShadowBuilder.kt\ncom/oplus/gallery/business_lib/util/draganddrop/shadowbuilder/LnSDragShadowBuilder\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,187:1\n132#2,3:188\n*S KotlinDebug\n*F\n+ 1 LnSDragShadowBuilder.kt\ncom/oplus/gallery/business_lib/util/draganddrop/shadowbuilder/LnSDragShadowBuilder\n*L\n132#1:188,3\n*E\n"})
/* loaded from: classes8.dex */
public final class qpb extends View.DragShadowBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f9094a;
    public final PointF b;
    public float d;
    public a g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float c = 1.0f;
    public SizeF e = new SizeF(0.0f, 0.0f);
    public SizeF f = new SizeF(0.0f, 0.0f);
    public final Lazy l = LazyKt.lazy(spb.INSTANCE);

    /* compiled from: LnSDragShadowBuilder.kt */
    /* loaded from: classes8.dex */
    public interface a {
    }

    /* compiled from: LnSDragShadowBuilder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Point $outShadowSize;
        final /* synthetic */ Point $outShadowTouchPoint;
        final /* synthetic */ qpb this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Point point, Point point2, qpb qpb) {
            super(0);
            this.$outShadowSize = point;
            this.$outShadowTouchPoint = point2;
            this.this$0 = qpb;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[onProvideShadowMetrics] outShadowSize=");
            sb.append(this.$outShadowSize);
            sb.append(", touchPoint=");
            sb.append(this.$outShadowTouchPoint);
            sb.append(", bmp.w=");
            mqa.a(this.this$0.f9094a, sb, ", bmp.h=");
            rpb.a(this.this$0.f9094a, sb, ", canvasPointF=");
            sb.append(this.this$0.e);
            sb.append(" downRatioWithBitmap=");
            sb.append(this.this$0.b);
            sb.append(" scaleForShadow=");
            sb.append(this.this$0.d);
            sb.append(", tapRelativePosition=");
            sb.append(this.this$0.f);
            sb.append(" moveEventRelativeCanvasX=");
            sb.append(this.this$0.j);
            sb.append(" moveEventRelativeCanvasY=");
            sb.append(this.this$0.k);
            sb.append(" downEventRelativeCanvasX=");
            sb.append(this.this$0.h);
            sb.append(" downEventRelativeCanvasY=");
            sb.append(this.this$0.i);
            return sb.toString();
        }
    }

    public qpb(Bitmap bitmap, PointF pointF, float f) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(pointF, "downLocationRatio");
        this.f9094a = bitmap;
        this.b = pointF;
        this.d = f;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        Matrix matrix = new Matrix();
        float f = this.d;
        matrix.postScale(f, f);
        float f2 = this.h;
        Bitmap bitmap = this.f9094a;
        float width = ((float) bitmap.getWidth()) * this.d;
        PointF pointF = this.b;
        matrix.postTranslate(this.f.getWidth() + (f2 - (width * pointF.x)), this.f.getHeight() + (this.i - ((((float) bitmap.getHeight()) * this.d) * pointF.y)));
        Lazy lazy = this.l;
        ((Paint) lazy.getValue()).setAlpha((int) (this.c * ((float) 255)));
        canvas.drawBitmap(bitmap, matrix, (Paint) lazy.getValue());
        canvas.restore();
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        Intrinsics.checkNotNullParameter(point, "outShadowSize");
        Intrinsics.checkNotNullParameter(point2, "outShadowTouchPoint");
        a aVar = this.g;
        if (aVar != null) {
            rw2 rw2 = (rw2) aVar;
            Function1 function1 = (Function1) rw2.f9665a;
            qpb qpb = (qpb) rw2.b;
            Lazy<String> lazy = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.D;
            Intrinsics.checkNotNullParameter(function1, "$onPrepare");
            Intrinsics.checkNotNullParameter(qpb, "$shadowBuilder");
            function1.invoke(qpb);
        }
        point.set((int) this.e.getWidth(), (int) this.e.getHeight());
        point2.set((int) this.j, (int) this.k);
        if (bi8.G()) {
            kg8.i("LnSDragShadowBuilder", new b(point, point2, this), 2);
        }
    }
}
