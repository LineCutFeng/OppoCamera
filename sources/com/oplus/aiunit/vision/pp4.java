package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ConcurrentBitmapUtil.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.util.graphic.ConcurrentBitmapUtil$createBitmap$1$1", f = "ConcurrentBitmapUtil.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class pp4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ boolean $filter;
    final /* synthetic */ int $height;
    final /* synthetic */ Matrix $m;
    final /* synthetic */ Bitmap $source;
    final /* synthetic */ int $width;
    final /* synthetic */ int $x;
    final /* synthetic */ int $y;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pp4(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z, Continuation<? super pp4> continuation) {
        super(2, continuation);
        this.$source = bitmap;
        this.$x = i;
        this.$y = i2;
        this.$width = i3;
        this.$height = i4;
        this.$m = matrix;
        this.$filter = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pp4(this.$source, this.$x, this.$y, this.$width, this.$height, this.$m, this.$filter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$source;
            int i2 = this.$x;
            int i3 = this.$y;
            int i4 = this.$width;
            int i5 = this.$height;
            Matrix matrix = this.$m;
            boolean z = this.$filter;
            this.label = 1;
            obj = op4.a(bitmap, i2, i3, i4, i5, matrix, z, this);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((pp4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
