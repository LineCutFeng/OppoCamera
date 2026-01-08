package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PickedAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel$loadMemoriesData$1", f = "PickedAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a4h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $entrance;
    int label;
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a4h(PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, Continuation<? super a4h> continuation) {
        super(2, continuation);
        this.this$0 = pickedAlbumSetViewModel;
        this.$entrance = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a4h(this.this$0, this.$entrance, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PickedAlbumSetViewModel.C(this.this$0, "/Memories/MemoriesAlbumSet", PickedAlbumSetType.MEMORIES, this.$entrance);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a4h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
