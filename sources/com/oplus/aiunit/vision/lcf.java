package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mcf;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import com.oplus.gallery.business_lib.cloud.DownloadSpec;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoCloudSyncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.cloudsync.PhotoCloudSyncViewModel$AutoDownloadHelper$triggerDownloadOrigin$1$2", f = "PhotoCloudSyncViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class lcf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ mcf.a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lcf(mcf.a aVar, qlc qlc, Continuation<? super lcf> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lcf(this.this$0, this.$mediaItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoCloudSyncViewModel.AutoDownloadHelper.downloadFile");
            ICloudSyncDM iCloudSyncDM = this.this$0.b;
            int z = this.$mediaItem.z();
            String str = this.$mediaItem.G;
            Intrinsics.checkNotNullExpressionValue(str, "getCloudGlobalId(...)");
            String str2 = this.$mediaItem.H;
            Intrinsics.checkNotNullExpressionValue(str2, "getCloudFileId(...)");
            String w = this.$mediaItem.w();
            Intrinsics.checkNotNullExpressionValue(w, "getFilePath(...)");
            String str3 = this.$mediaItem.O;
            Intrinsics.checkNotNullExpressionValue(str3, "getFileMD5(...)");
            qlc qlc = this.$mediaItem;
            int i = qlc.Q;
            int i2 = qlc.R;
            int G = qlc.G();
            qlc qlc2 = this.$mediaItem;
            long j = qlc2.P;
            String H = qlc2.H();
            Intrinsics.checkNotNullExpressionValue(H, "getMimeType(...)");
            int F0 = iCloudSyncDM.F0(new rs5(z, str, str2, w, str3, i, i2, G, j, H, this.$mediaItem.S, DownloadSpec.ORIGIN, TransferPriority.HIGH));
            mcf.a aVar = this.this$0;
            qlc qlc3 = this.$mediaItem;
            ConcurrentHashMap<fue, Integer> concurrentHashMap = aVar.d;
            fue fue = qlc3.b;
            Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
            concurrentHashMap.put(fue, Boxing.boxInt(F0));
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lcf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
