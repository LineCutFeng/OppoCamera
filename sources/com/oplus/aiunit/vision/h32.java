package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextPaint;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapDebugExt.kt */
/* loaded from: classes9.dex */
public final class h32 extends Lambda implements Function1<Canvas, Unit> {
    final /* synthetic */ TextPaint $paint;
    final /* synthetic */ float $size;
    final /* synthetic */ String $text;
    final /* synthetic */ Bitmap $this_addDebugText;
    final /* synthetic */ int $y;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h32(String str, int i, Bitmap bitmap, float f, TextPaint textPaint) {
        super(1);
        this.$text = str;
        this.$y = i;
        this.$this_addDebugText = bitmap;
        this.$size = f;
        this.$paint = textPaint;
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
        canvas.drawText(this.$text, 0.0f, (this.$size * 2.0f) + ((((float) this.$y) / 10.0f) * ((float) this.$this_addDebugText.getHeight())), this.$paint);
    }
}
