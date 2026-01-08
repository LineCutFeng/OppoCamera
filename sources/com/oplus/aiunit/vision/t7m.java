package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.core.graphics.Insets;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.random.Random;

/* compiled from: TileDecoder.kt */
/* loaded from: classes8.dex */
public final class t7m extends Lambda implements Function1<Canvas, Unit> {
    final /* synthetic */ n7m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7m(n7m n7m) {
        super(1);
        this.this$0 = n7m;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Canvas canvas) {
        invoke(canvas);
        return Unit.INSTANCE;
    }

    public final void invoke(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "it");
        Paint paint = new Paint();
        n7m n7m = this.this$0;
        Insets insets = n7m.c;
        int i = insets.left;
        int i2 = insets.top;
        int i3 = n7m.b;
        Rect rect = new Rect(i, i2, i + i3, i3 + i2);
        paint.setTextSize(60.0f);
        paint.setStrokeWidth(6.0f);
        paint.setColor(n7m.k[Random.Default.nextInt(0, 8)].intValue());
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(rect, paint);
    }
}
