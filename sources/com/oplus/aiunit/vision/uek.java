package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumPushProcessor.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.push.SharedAlbumPushProcessor$onAlbumChange$1", f = "SharedAlbumPushProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class uek extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SharedAlbumResponse $album;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uek(SharedAlbumResponse sharedAlbumResponse, Continuation<? super uek> continuation) {
        super(2, continuation);
        this.$album = sharedAlbumResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uek(this.$album, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            new ConcurrentLinkedQueue();
            String albumId = this.$album.getAlbumId();
            Intrinsics.checkNotNull(albumId);
            String albumName = this.$album.getAlbumName();
            Intrinsics.checkNotNull(albumName);
            Intrinsics.checkNotNullParameter(albumId, "albumId");
            Intrinsics.checkNotNullParameter(albumName, "title");
            h6n.a aVar = new h6n.a();
            aVar.f6623a = 0;
            aVar.b = 28;
            aVar.f = new ts8(albumName, 1);
            aVar.g = gc7.a("_id = '", albumId, '\'');
            aVar.a().a();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uek) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
