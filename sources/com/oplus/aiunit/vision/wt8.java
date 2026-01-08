package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.sync.MediaIOFile;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GallerySyncManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.GallerySyncManager$cancelUploadFiles$2", f = "GallerySyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class wt8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<MediaIOFile<o6n>> $list;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wt8(h hVar, List<MediaIOFile<o6n>> list, Continuation<? super wt8> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new wt8(this.this$0, this.$list, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.t.i(this.$list);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((wt8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
