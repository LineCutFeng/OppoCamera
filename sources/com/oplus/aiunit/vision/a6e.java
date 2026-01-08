package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveVM$submitCoverToPipeline$1$2", f = "OliveVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class a6e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ w3e $bean;
    final /* synthetic */ ColorSpace[] $colorSpaceArray;
    final /* synthetic */ Bitmap.Config[] $formatArray;
    final /* synthetic */ Function0<Unit> $onRenderEnd;
    final /* synthetic */ int[] $outputHeightIntArray;
    final /* synthetic */ int[] $outputWidthIntArray;
    final /* synthetic */ r52 $overlayGainMapTexture;
    final /* synthetic */ r52 $overlayTexture;
    int label;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function0<Unit> $onRenderEnd;
        final /* synthetic */ r52 $overlayGainMapTexture;
        final /* synthetic */ r52 $overlayTexture;
        final /* synthetic */ h this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, Function0<Unit> function0, r52 r52, r52 r522) {
            super(0);
            this.this$0 = hVar;
            this.$onRenderEnd = function0;
            this.$overlayTexture = r52;
            this.$overlayGainMapTexture = r522;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$0(r52 r52, r52 r522) {
            Intrinsics.checkNotNullParameter(r52, "$overlayTexture");
            r52.a();
            if (r522 != null) {
                r522.a();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            h hVar = this.this$0;
            hVar.O = false;
            hVar.f9810a.B(new jao(1, this.$overlayTexture, this.$overlayGainMapTexture));
            this.this$0.K(true);
            Function0<Unit> function0 = this.$onRenderEnd;
            if (function0 != null) {
                function0.invoke();
            }
            h hVar2 = this.this$0;
            if (hVar2.p) {
                hVar2.p = false;
                if (!hVar2.q) {
                    hVar2.K(false);
                    return;
                }
                xpa xpa = hVar2.c;
                if (xpa != null) {
                    han.e(xpa, "OperatingVM/Action", new qde(R$id.editor_id_text_action_done, "olive edit call done action again"));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a6e(w3e w3e, h hVar, r52 r52, r52 r522, int[] iArr, int[] iArr2, ColorSpace[] colorSpaceArr, Bitmap.Config[] configArr, Function0<Unit> function0, Continuation<? super a6e> continuation) {
        super(2, continuation);
        this.$bean = w3e;
        this.this$0 = hVar;
        this.$overlayTexture = r52;
        this.$overlayGainMapTexture = r522;
        this.$outputWidthIntArray = iArr;
        this.$outputHeightIntArray = iArr2;
        this.$colorSpaceArray = colorSpaceArr;
        this.$formatArray = configArr;
        this.$onRenderEnd = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a6e(this.$bean, this.this$0, this.$overlayTexture, this.$overlayGainMapTexture, this.$outputWidthIntArray, this.$outputHeightIntArray, this.$colorSpaceArray, this.$formatArray, this.$onRenderEnd, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            if (r0 != 0) goto L_0x0062
            kotlin.ResultKt.throwOnFailure(r11)
            com.oplus.aiunit.vision.w3e r11 = r10.$bean
            com.oplus.gallery.standard_lib.codec.drawable.HdrImageType r0 = r11.E
            r1 = 0
            if (r0 == 0) goto L_0x0020
            com.oplus.gallery.photoeditor.editingvvm.olive.h r2 = r10.this$0
            java.lang.Object r11 = r11.D
            if (r11 == 0) goto L_0x0020
            com.oplus.gallery.photoeditor.editingvvm.EditingVM r2 = r2.f9810a
            com.oplus.aiunit.vision.a0k r2 = r2.b
            java.util.Map r11 = r2.n(r0, r11)
            goto L_0x0021
        L_0x0020:
            r11 = r1
        L_0x0021:
            com.oplus.gallery.photoeditor.editingvvm.olive.h r0 = r10.this$0
            com.oplus.aiunit.vision.w3e r2 = r10.$bean
            com.oplus.aiunit.vision.l0e r3 = new com.oplus.aiunit.vision.l0e
            java.lang.Object r4 = r2.D
            com.oplus.gallery.standard_lib.codec.drawable.HdrImageType r2 = r2.E
            r5 = 1151(0x47f, float:1.613E-42)
            r3.<init>(r11, r4, r2, r5)
            com.oplus.aiunit.vision.r52 r11 = r10.$overlayTexture
            int r4 = r11.getTextureId()
            com.oplus.aiunit.vision.r52 r11 = r10.$overlayGainMapTexture
            if (r11 == 0) goto L_0x0042
            int r11 = r11.getTextureId()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r11)
        L_0x0042:
            r5 = r1
            int[] r6 = r10.$outputWidthIntArray
            int[] r7 = r10.$outputHeightIntArray
            android.graphics.ColorSpace[] r8 = r10.$colorSpaceArray
            android.graphics.Bitmap$Config[] r9 = r10.$formatArray
            com.oplus.aiunit.vision.l0e r11 = com.oplus.aiunit.vision.l0e.o(r3, r4, r5, r6, r7, r8, r9)
            com.oplus.aiunit.vision.a6e$a r1 = new com.oplus.aiunit.vision.a6e$a
            com.oplus.gallery.photoeditor.editingvvm.olive.h r2 = r10.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r10.$onRenderEnd
            com.oplus.aiunit.vision.r52 r4 = r10.$overlayTexture
            com.oplus.aiunit.vision.r52 r10 = r10.$overlayGainMapTexture
            r1.<init>(r2, r3, r4, r10)
            com.oplus.aiunit.vision.s96.e(r0, r11, r1)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L_0x0062:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.a6e.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a6e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
