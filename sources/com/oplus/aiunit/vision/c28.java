package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;

/* compiled from: FiveGridDrawable.kt */
/* loaded from: classes10.dex */
public final class c28 extends h6j {
    public final Drawable[] o;
    public final float p;
    public final float q;
    public final Drawable r;
    public final Drawable[][] s;

    /* compiled from: FiveGridDrawable.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Initialization failed, error: " + this.$it;
        }
    }

    public c28(Drawable[] drawableArr, Drawable drawable, float f, float f2, float f3) {
        super(null, drawable, 0.0f, f3, 0.0f, 0, DrawType.CENTER_CROP, PsExtractor.VIDEO_STREAM_MASK);
        Object obj;
        Drawable drawable2;
        this.o = drawableArr;
        this.p = f;
        this.q = f2;
        try {
            Result.Companion companion = Result.Companion;
            if (drawableArr != null) {
                drawable2 = (Drawable) ArraysKt.firstOrNull(drawableArr);
            } else {
                drawable2 = null;
            }
            this.r = drawable2;
            this.s = drawableArr != null ? new Drawable[][]{ArraysKt.sliceArray(drawableArr, new IntRange(1, 2)), ArraysKt.sliceArray(drawableArr, new IntRange(3, 4))} : null;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            kg8.s("MemoriesDrawable", 3, null, new a(r9), 4);
        }
    }

    @Override // com.oplus.aiunit.vision.h6j, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        if (this.o != null) {
            canvas.save();
            float f = (float) 2;
            float f2 = this.q;
            float a2 = mz4.a(f2, f, (float) getBounds().width(), f);
            wv5.b(canvas, this.r, a2, a2);
            Drawable[][] drawableArr = this.s;
            if (drawableArr != null) {
                float f3 = this.p;
                float f4 = (a2 - f3) / f;
                float f5 = a2 / f;
                canvas.translate(a2 + f2, 0.0f);
                for (Drawable[] drawableArr2 : drawableArr) {
                    canvas.save();
                    for (Drawable drawable : drawableArr2) {
                        wv5.b(canvas, drawable, f5, f4);
                        canvas.translate(f5 + f2, 0.0f);
                    }
                    canvas.restore();
                    canvas.translate(0.0f, f4 + f3);
                }
                canvas.restore();
            }
        }
    }
}
