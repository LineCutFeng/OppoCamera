package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.ty;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.aicomposition.Constant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiCompositionProxyImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$executeAlgo$1", f = "AiCompositionProxyImpl.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class wx extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $inputBitmap;
    final /* synthetic */ Function2<Bitmap, cz, Unit> $resultBlock;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ px this$0;

    /* compiled from: AiCompositionProxyImpl.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aicomposition.vm.editabilityhelper.aicomposition.AiCompositionProxyImpl$executeAlgo$1$compositionDeferred$1$1", f = "AiCompositionProxyImpl.kt", i = {}, l = {312}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super cz>, Object> {
        final /* synthetic */ d4a $it;
        int label;
        final /* synthetic */ px this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(px pxVar, d4a d4a, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = pxVar;
            this.$it = d4a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AvEffect avEffect;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                px pxVar = this.this$0;
                d4a d4a = this.$it;
                this.label = 1;
                pxVar.getClass();
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                long currentTimeMillis = System.currentTimeMillis();
                kg8.c("AiCompositionProxy", 3, new xx(currentTimeMillis));
                yx yxVar = new yx(cancellableContinuationImpl, currentTimeMillis);
                ty tyVar = pxVar.t;
                tyVar.getClass();
                Intrinsics.checkNotNullParameter(yxVar, Constants.METHOD_CALLBACK);
                tyVar.c = yxVar;
                if (d4a != null) {
                    avEffect = d4a.c();
                } else {
                    avEffect = null;
                }
                if (!Intrinsics.areEqual(avEffect, AvEffect.e.f14100a)) {
                    kg8.c("AiCompositionRequestObserver", 3, new zy(d4a));
                } else if (Intrinsics.areEqual(tyVar.b, d4a)) {
                    kg8.c("AiCompositionRequestObserver", 3, new az(d4a));
                } else {
                    kg8.c("AiCompositionRequestObserver", 3, new bz(d4a));
                    d4a d4a2 = tyVar.b;
                    ty.d dVar = tyVar.f10571a;
                    if (d4a2 != null) {
                        d4a2.h(Constant.AI_COMPOSITION_KEY_RESPONSE_RESULT, dVar);
                    }
                    tyVar.b = d4a;
                    if (d4a != null) {
                        d4a.e(Constant.AI_COMPOSITION_KEY_RESPONSE_RESULT, dVar);
                    }
                }
                obj = cancellableContinuationImpl.getResult();
                if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super cz> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.cz, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wx(px pxVar, Bitmap bitmap, Function2<? super Bitmap, ? super cz, Unit> function2, Continuation<? super wx> continuation) {
        super(2, continuation);
        this.this$0 = pxVar;
        this.$inputBitmap = bitmap;
        this.$resultBlock = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        wx wxVar = new wx(this.this$0, this.$inputBitmap, this.$resultBlock, continuation);
        wxVar.L$0 = obj;
        return wxVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:40:0x0116 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: kotlin.jvm.functions.Function2<android.graphics.Bitmap, com.oplus.aiunit.vision.cz, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.oplus.aiunit.vision.cz] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.Throwable] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0118  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 308
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wx.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wx) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
