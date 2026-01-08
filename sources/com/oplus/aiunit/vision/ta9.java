package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl$startExpOptimized$5", f = "GroupPhotoAbilityImpl.kt", i = {}, l = {891}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class ta9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $baseBitmap;
    final /* synthetic */ og8 $canceller;
    final /* synthetic */ ua9 $expressionResultCallback;
    final /* synthetic */ Map<String, Bitmap> $extendBitmapList;
    final /* synthetic */ ykh $faceClusterResult;
    final /* synthetic */ long $start;
    int label;
    final /* synthetic */ q99 this$0;

    /* compiled from: GroupPhotoAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$start = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("<startExpOptimized> cost time=");
            long j = this.$start;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ta9(q99 q99, Bitmap bitmap, Map<String, Bitmap> map, ykh ykh, ua9 ua9, og8 og8, long j, Continuation<? super ta9> continuation) {
        super(2, continuation);
        this.this$0 = q99;
        this.$baseBitmap = bitmap;
        this.$extendBitmapList = map;
        this.$faceClusterResult = ykh;
        this.$expressionResultCallback = ua9;
        this.$canceller = og8;
        this.$start = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ta9(this.this$0, this.$baseBitmap, this.$extendBitmapList, this.$faceClusterResult, this.$expressionResultCallback, this.$canceller, this.$start, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            aba e3 = this.this$0.e3();
            Bitmap bitmap = this.$baseBitmap;
            Map<String, Bitmap> map = this.$extendBitmapList;
            ykh ykh = this.$faceClusterResult;
            ua9 ua9 = this.$expressionResultCallback;
            og8 og8 = this.$canceller;
            this.label = 1;
            if (e3.a(bitmap, map, ykh, ua9, og8, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kg8.c("GroupPhotoAbilityImpl", 5, new a(this.$start));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ta9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
