package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.gallery.business_lib.util.ShareUtils;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DirectShareViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.DirectShareViewModel$updateDirectShareInfo$1", f = "DirectShareViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class uj5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $forceReloadMediaObject;
    int label;
    final /* synthetic */ tj5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uj5(tj5 tj5, boolean z, Continuation<? super uj5> continuation) {
        super(2, continuation);
        this.this$0 = tj5;
        this.$forceReloadMediaObject = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uj5(this.this$0, this.$forceReloadMediaObject, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Intent j = ShareUtils.j(this.this$0.f10369a.getSelectedItems(), this.$forceReloadMediaObject);
            tj5 tj5 = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                list = Result.m99constructorimpl(tj5.c.e(tj5.d, j));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                list = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(list);
            if (r1 != null) {
                kg8.l("DirectShareViewModel", 3, "updateDirectShareInfo error " + r1.getMessage(), null);
            }
            List emptyList = CollectionsKt.emptyList();
            if (Result.m105isFailureimpl(list)) {
                list = emptyList;
            }
            this.this$0.f10369a.O = j;
            this.this$0.e(new kwi(j, (List) list, null, null));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uj5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
