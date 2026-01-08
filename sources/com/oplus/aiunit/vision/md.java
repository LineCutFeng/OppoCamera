package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiEffectView;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIGraffitiSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$onPaintViewGenerateImage$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class md extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public md(AIGraffitiSection aIGraffitiSection, Continuation<? super md> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
    }

    public static final void invokeSuspend$lambda$1$lambda$0(AIGraffitiSection aIGraffitiSection, PaintView paintView) {
        doj doj = AIGraffitiSection.e0;
        aIGraffitiSection.u0(paintView);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new md(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        boolean z;
        Bitmap bitmap2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGraffitiBeanId aIGraffitiBeanId = AIGraffitiBeanId.GENERATE_BITMAP;
            AIGraffitiStatus aIGraffitiStatus = AIGraffitiStatus.STATUS_START;
            PaintView paintView = this.this$0.r;
            Unit unit = null;
            if (paintView != null) {
                bitmap = paintView.getCanvasBitmap();
            } else {
                bitmap = null;
            }
            AIGraffitiSection aIGraffitiSection = this.this$0;
            Bitmap bitmap3 = aIGraffitiSection.H;
            PaintView paintView2 = aIGraffitiSection.r;
            if (paintView2 != null) {
                z = paintView2.getUndoStatus();
            } else {
                z = false;
            }
            be beVar = new be(aIGraffitiBeanId, false, bitmap3, null, false, bitmap, z, aIGraffitiStatus, 0, 58358);
            AIGraffitiSection aIGraffitiSection2 = this.this$0;
            aIGraffitiSection2.getClass();
            Intrinsics.checkNotNullParameter(beVar, "bean");
            Bitmap bitmap4 = beVar.d;
            Bitmap bitmap5 = beVar.k;
            if (bitmap4 == null || bitmap5 == null) {
                bitmap2 = null;
            } else {
                bitmap2 = Bitmap.createBitmap(bitmap4.getWidth(), bitmap4.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmap2);
                canvas.drawBitmap(bitmap4, 0.0f, 0.0f, (Paint) null);
                canvas.drawBitmap(bitmap5, 0.0f, 0.0f, (Paint) null);
            }
            if (bitmap2 != null) {
                AIGraffitiEffectView aIGraffitiEffectView = aIGraffitiSection2.O;
                if (aIGraffitiEffectView != null) {
                    aIGraffitiEffectView.setImageBitmap(bitmap2);
                }
                AIGraffitiEffectView aIGraffitiEffectView2 = aIGraffitiSection2.O;
                if (aIGraffitiEffectView2 != null) {
                    kg8.e("AIGraffitiEffectView", "[startRecognizeAnimation]", null);
                    aIGraffitiEffectView2.I();
                    aIGraffitiEffectView2.D();
                    unit = Unit.INSTANCE;
                }
            }
            if (unit == null) {
                kg8.H("AIGraffitiSection", 3, ld.INSTANCE);
            }
            AIGraffitiSection aIGraffitiSection3 = this.this$0;
            PaintView paintView3 = aIGraffitiSection3.r;
            if (paintView3 != null) {
                Boxing.boxBoolean(paintView3.postDelayed(new t1c(3, aIGraffitiSection3, paintView3), 200));
            }
            gmd<Unit> gmd = this.this$0.D;
            if (gmd != null) {
                gmd.a(beVar);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((md) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
