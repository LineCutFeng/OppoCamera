package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: FrameWatermarkEngineImpl.kt */
@SourceDebugExtension({"SMAP\nFrameWatermarkEngineImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameWatermarkEngineImpl.kt\ncom/oplus/gallery/framework/abilities/watermark/processor/hassel/FrameWatermarkEngineImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,266:1\n1#2:267\n*E\n"})
/* loaded from: classes9.dex */
public abstract class ub8 implements dqa, cqa {

    /* renamed from: a  reason: collision with root package name */
    public float f10738a;
    public Context b;
    public final Lazy c = LazyKt.lazy(a.INSTANCE);

    /* compiled from: FrameWatermarkEngineImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<CountDownLatch> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final CountDownLatch invoke() {
            return new CountDownLatch(1);
        }
    }

    @Override // com.oplus.aiunit.vision.dqa
    public pqn a(Context context, Bitmap bitmap, int i, SpringFestivalStyle springFestivalStyle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        pqn pqn = new pqn(false, WatermarkCode.DRAW_BACKGROUND, null, null, bitmap, null, null, 108);
        if (bitmap.isRecycled()) {
            kg8.o("FrameWatermarkEngineImpl", "[addWatermarkBackground] srcBitmap is recycled.", null);
            pqn.c = "[hassel] srcBitmap is recycled";
            return pqn;
        }
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.b = context;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (float) width;
        float f2 = (float) height;
        float watermarkRealScale = getWatermarkRealScale(f, f2);
        float watermarkHeight = getWatermarkHeight(context, watermarkRealScale);
        this.f10738a = watermarkHeight;
        int roundToInt = MathKt.roundToInt(watermarkHeight + f2);
        StringBuilder a2 = bl2.a("[addWatermarkBackground] width: ", width, ", height: ", height, " realScale: ");
        a2.append(watermarkRealScale);
        a2.append(", watermarkHeight:");
        a2.append(this.f10738a);
        a2.append(", watermarkBgBmpHeight:");
        a2.append(roundToInt);
        kg8.e("FrameWatermarkEngineImpl", a2.toString(), null);
        Bitmap j = w52.j(width, roundToInt, bitmap.getConfig());
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null) {
            w52.I(j, colorSpace, "create new bitmap");
        }
        Canvas canvas = new Canvas(j);
        canvas.save();
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, f, f2), (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i);
        canvas.drawRect(new Rect(0, height, width, roundToInt), paint);
        canvas.restore();
        kg8.e("FrameWatermarkEngineImpl", "[addWatermarkBackground], onPreCreate, newBmp width: " + j.getWidth() + ", newBmp height: " + j.getHeight(), null);
        pqn.f8620a = true;
        pqn.e = j;
        return pqn;
    }

    @Override // com.oplus.aiunit.vision.dqa
    public final pqn c(Bitmap bitmap, jsn jsn, boolean z) {
        Object obj;
        Lazy lazy = this.c;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
        pqn pqn = new pqn(false, WatermarkCode.DRAW_CONTENT, null, null, bitmap, null, null, 108);
        if (bitmap.isRecycled()) {
            kg8.o("FrameWatermarkEngineImpl", "[addWatermarkContent] srcBitmap is recycled.", null);
            pqn.c = "[hassel] srcBitmap is recycled";
            return pqn;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        atomicBoolean.set(false);
        new Handler(d().getMainLooper()).post(new Runnable(bitmap, this, jsn, atomicBoolean) { // from class: com.oplus.aiunit.vision.tb8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Bitmap f10275a;
            public final /* synthetic */ ub8 b;
            public final /* synthetic */ jsn c;
            public final /* synthetic */ AtomicBoolean d;

            {
                this.f10275a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap2 = this.f10275a;
                Intrinsics.checkNotNullParameter(bitmap2, "$srcBitmap");
                ub8 ub8 = this.b;
                Intrinsics.checkNotNullParameter(ub8, "this$0");
                jsn jsn2 = this.c;
                Intrinsics.checkNotNullParameter(jsn2, "$watermarkInfo");
                AtomicBoolean atomicBoolean2 = this.d;
                Intrinsics.checkNotNullParameter(atomicBoolean2, "$hasFinished");
                int width = bitmap2.getWidth();
                int height = bitmap2.getHeight();
                float watermarkRealScale = ub8.getWatermarkRealScale((float) width, ((float) height) - ub8.f10738a);
                StringBuilder a2 = bl2.a("[addWatermark] width: ", width, ", height: ", height, ", realScale: ");
                a2.append(watermarkRealScale);
                kg8.e("FrameWatermarkEngineImpl", a2.toString(), null);
                if (!bitmap2.isMutable()) {
                    bitmap2 = bitmap2.copy(a42.f(bitmap2), true);
                }
                Canvas canvas = new Canvas(bitmap2);
                canvas.save();
                rpn rpn = jsn2.f6031a;
                ub8.b(jsn2, watermarkRealScale, canvas, width, height);
                canvas.restore();
                atomicBoolean2.compareAndSet(false, true);
                ((CountDownLatch) ub8.c.getValue()).countDown();
            }
        });
        try {
            Result.Companion companion = Result.Companion;
            if (!atomicBoolean.get()) {
                ((CountDownLatch) lazy.getValue()).await();
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
        if (r12 != null) {
            kg8.o("FrameWatermarkEngineImpl", "[drawWatermarkContent] e: " + r12.getMessage(), null);
            ((CountDownLatch) lazy.getValue()).countDown();
        }
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), this.f10738a);
        pqn.f8620a = true;
        pqn.d = rectF;
        pqn.e = bitmap;
        return pqn;
    }

    public final Context d() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.dqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.pqn y(android.graphics.Bitmap r16, com.oplus.aiunit.vision.jsn r17, android.graphics.Bitmap r18) {
        /*
        // Method dump skipped, instructions count: 291
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ub8.y(android.graphics.Bitmap, com.oplus.aiunit.vision.jsn, android.graphics.Bitmap):com.oplus.aiunit.vision.pqn");
    }
}
