package com.oplus.aiunit.vision;

import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AssetsPrebuildViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.assetsprebuild.AssetsPrebuildViewModel$trimDisposeds$2$1$1$1", f = "AssetsPrebuildViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class k91 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ File $it;
    int label;
    final /* synthetic */ v81 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k91(File file, v81 v81, Continuation<? super k91> continuation) {
        super(2, continuation);
        this.$it = file;
        this.this$0 = v81;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new k91(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String absolutePath = this.$it.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            if (StringsKt__StringsKt.contains$default(absolutePath, "transcode", false, 2, (Object) null)) {
                this.this$0.e.invoke(TemporaryFileCategory.Transcode, this.$it);
            } else {
                String absolutePath2 = this.$it.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                if (StringsKt__StringsKt.contains$default(absolutePath2, "extract", false, 2, (Object) null)) {
                    this.this$0.e.invoke(TemporaryFileCategory.Extract, this.$it);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((k91) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
