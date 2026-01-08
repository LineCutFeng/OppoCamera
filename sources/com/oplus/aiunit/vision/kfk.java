package com.oplus.aiunit.vision;

import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumSettingViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumSettingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumSettingViewModel$deleteOrQuitAlbum$1", f = "SharedAlbumSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kfk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ boolean $isAlbumCreator;
    int label;
    final /* synthetic */ SharedAlbumSettingViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kfk(boolean z, String str, SharedAlbumSettingViewModel sharedAlbumSettingViewModel, Continuation<? super kfk> continuation) {
        super(2, continuation);
        this.$isAlbumCreator = z;
        this.$albumId = str;
        this.this$0 = sharedAlbumSettingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kfk(this.$isAlbumCreator, this.$albumId, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006e, code lost:
        if (r8.getFlag() == true) goto L_0x0072;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            if (r0 != 0) goto L_0x00db
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.$isAlbumCreator
            r0 = 0
            r1 = 100000(0x186a0, float:1.4013E-40)
            java.lang.String r2 = "SharedAlbumDeleteUseCase"
            r3 = 0
            java.lang.String r4 = "albumId"
            if (r8 == 0) goto L_0x003f
            java.lang.String r8 = r7.$albumId
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            java.lang.String r5 = com.oplus.aiunit.vision.xck.b
            com.oplus.aiunit.vision.xck r5 = com.oplus.aiunit.vision.xck.b.a()
            java.lang.Object r5 = r5.a()
            com.oplus.aiunit.vision.cma r5 = (com.oplus.aiunit.vision.cma) r5
            com.oplus.sharealbum.bean.DeleteSharedAlbumRequest r6 = new com.oplus.sharealbum.bean.DeleteSharedAlbumRequest
            r6.<init>(r8)
            com.oplus.aiunit.vision.xv2 r8 = r5.o(r6)
            com.oplus.sharealbum.net.ApiResponse r8 = com.oplus.aiunit.vision.k2c.a(r8)
            int r8 = r8.getCode()
            java.lang.String r5 = "deleteSharedAlbum code = "
            com.oplus.aiunit.vision.sum.a(r5, r8, r2, r0)
            goto L_0x007c
        L_0x003f:
            java.lang.String r8 = r7.$albumId
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            java.lang.String r5 = com.oplus.aiunit.vision.xck.b
            com.oplus.aiunit.vision.xck r5 = com.oplus.aiunit.vision.xck.b.a()
            java.lang.Object r5 = r5.a()
            com.oplus.aiunit.vision.cma r5 = (com.oplus.aiunit.vision.cma) r5
            com.oplus.sharealbum.bean.QuitSharedAlbumRequest r6 = new com.oplus.sharealbum.bean.QuitSharedAlbumRequest
            r6.<init>(r8)
            com.oplus.aiunit.vision.xv2 r8 = r5.j(r6)
            com.oplus.sharealbum.net.ApiResponse r8 = com.oplus.aiunit.vision.k2c.a(r8)
            int r5 = r8.getCode()
            java.lang.Object r8 = r8.getData()
            com.oplus.sharealbum.bean.ChangeSharedAlbumAttributeResponse r8 = (com.oplus.sharealbum.bean.ChangeSharedAlbumAttributeResponse) r8
            if (r8 == 0) goto L_0x0071
            boolean r8 = r8.getFlag()
            r6 = 1
            if (r8 != r6) goto L_0x0071
            goto L_0x0072
        L_0x0071:
            r6 = r3
        L_0x0072:
            if (r6 == 0) goto L_0x0076
            r8 = r1
            goto L_0x0077
        L_0x0076:
            r8 = r5
        L_0x0077:
            java.lang.String r5 = "quitSharedAlbum code = "
            com.oplus.aiunit.vision.sum.a(r5, r8, r2, r0)
        L_0x007c:
            com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumSettingViewModel r2 = r7.this$0
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r2 = r2.b
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            r2.postValue(r5)
            if (r8 != r1) goto L_0x00d8
            java.lang.String r8 = "SharedAlbumSettingViewModel"
            java.lang.String r1 = "deleteOrQuitAlbum delete database data"
            com.oplus.aiunit.vision.kg8.e(r8, r1, r0)
            java.util.concurrent.ConcurrentLinkedQueue r8 = new java.util.concurrent.ConcurrentLinkedQueue
            r8.<init>()
            java.lang.String r8 = r7.$albumId
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r4)
            com.oplus.aiunit.vision.ld5$a r1 = new com.oplus.aiunit.vision.ld5$a
            r1.<init>()
            r1.f6623a = r3
            r2 = 28
            r1.b = r2
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r4 = r1.e
            java.lang.String r5 = "no-notify"
            java.lang.String r6 = "1"
            r4.put(r5, r6)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "_id = '"
            r4.<init>(r5)
            r4.append(r8)
            r8 = 39
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            r1.f = r8
            com.oplus.aiunit.vision.ld5 r8 = new com.oplus.aiunit.vision.ld5
            r8.<init>(r1)
            r8.a()
            com.oplus.aiunit.vision.zdk r8 = new com.oplus.aiunit.vision.zdk
            r8.<init>()
            java.lang.String r7 = r7.$albumId
            com.oplus.aiunit.vision.zdk.a(r7)
            com.oplus.aiunit.vision.u7n.b(r0, r2, r3)
        L_0x00d8:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L_0x00db:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kfk.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kfk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
