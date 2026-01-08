package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumMainViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel$onSharedAlbumChange$1", f = "SharedAlbumMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumMainViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumMainViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumMainViewModel$onSharedAlbumChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1855#2,2:166\n*S KotlinDebug\n*F\n+ 1 SharedAlbumMainViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumMainViewModel$onSharedAlbumChange$1\n*L\n120#1:166,2\n*E\n"})
/* loaded from: classes10.dex */
public final class vdk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SharedAlbumResponse $album;
    int label;
    final /* synthetic */ SharedAlbumMainViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vdk(SharedAlbumMainViewModel sharedAlbumMainViewModel, SharedAlbumResponse sharedAlbumResponse, Continuation<? super vdk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumMainViewModel;
        this.$album = sharedAlbumResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vdk(this.this$0, this.$album, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList<ibe> E = this.this$0.E();
            SharedAlbumResponse sharedAlbumResponse = this.$album;
            for (ibe ibe : E) {
                ibe.q1(sharedAlbumResponse);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vdk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
