package com.oplus.supertext.core.view.supertext.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import com.oplus.aiunit.vision.gn9;
import com.oplus.aiunit.vision.jpl;
import com.oplus.supertext.core.view.supertext.SuperTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HandlerView.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/supertext/core/view/supertext/view/HandlerView;", "Landroid/view/View;", "ostatic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes5.dex */
public final class HandlerView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final gn9 f16026a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final Paint h;
    public boolean g = true;
    public final Matrix i = new Matrix();
    public final Path j = new Path();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerView(Context context, SuperTextView.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f16026a = aVar;
        Paint paint = new Paint(5);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(jpl.c(255, context));
        this.h = paint;
        setForceDarkAllowed(false);
    }

    public final void a() {
        Path path = this.j;
        path.reset();
        float f = this.e;
        float f2 = (float) 2;
        float f3 = this.f;
        path.addCircle(f / f2, f3 / f2, Math.min(f, f3) / f2, Path.Direction.CW);
        if (this.g) {
            float f4 = this.e;
            path.addRect(f4 / f2, 0.0f, f4, this.f / f2, Path.Direction.CW);
            return;
        }
        path.addRect(0.0f, 0.0f, this.e / f2, this.f / f2, Path.Direction.CW);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.setMatrix(this.i);
        canvas.drawPath(this.j, this.h);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.e = (float) getMeasuredWidth();
        float measuredHeight = (float) getMeasuredHeight();
        this.f = measuredHeight;
        this.i.setScale(0.4f, 0.4f, this.e / 2.0f, measuredHeight / 2.0f);
        a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0011, code lost:
        if (r1 != 3) goto L_0x0065;
     */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 == 0) goto L_0x0065
            int r1 = r7.getActionMasked()
            com.oplus.aiunit.vision.gn9 r2 = r6.f16026a
            if (r1 == 0) goto L_0x0054
            if (r1 == r0) goto L_0x004e
            r3 = 2
            if (r1 == r3) goto L_0x0014
            r6 = 3
            if (r1 == r6) goto L_0x004e
            goto L_0x0065
        L_0x0014:
            float r1 = r7.getRawX()
            float r4 = r6.c
            float r1 = r1 - r4
            r6.b = r1
            float r1 = r7.getRawY()
            float r4 = r6.d
            float r1 = r1 - r4
            if (r2 == 0) goto L_0x0065
            float r4 = r6.b
            int[] r3 = new int[r3]
            r6.getLocationOnScreen(r3)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            r6.getGlobalVisibleRect(r5)
            r6 = 0
            r6 = r3[r6]
            r3 = r3[r0]
            r5.offsetTo(r6, r3)
            float r6 = r7.getRawX()
            int r6 = (int) r6
            float r7 = r7.getRawY()
            int r7 = (int) r7
            r5.contains(r6, r7)
            r2.a(r4, r1)
            goto L_0x0065
        L_0x004e:
            if (r2 == 0) goto L_0x0065
            r2.b()
            goto L_0x0065
        L_0x0054:
            float r1 = r7.getRawX()
            r6.c = r1
            float r7 = r7.getRawY()
            r6.d = r7
            if (r2 == 0) goto L_0x0065
            r2.c()
        L_0x0065:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.supertext.core.view.supertext.view.HandlerView.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
