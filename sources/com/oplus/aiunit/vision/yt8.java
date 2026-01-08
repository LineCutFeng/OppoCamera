package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.business_lib.cloud.TransferPriority;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GallerySyncManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.GallerySyncManager$downloadForegroundFiles$2", f = "GallerySyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class yt8 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransferPriority $priority;
    final /* synthetic */ List<MediaIOFile<us5>> $resultList;
    int label;
    final /* synthetic */ h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yt8(h hVar, TransferPriority transferPriority, List<MediaIOFile<us5>> list, Continuation<? super yt8> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$priority = transferPriority;
        this.$resultList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yt8(this.this$0, this.$priority, this.$resultList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = LongBgTaskQuotaManager.f13303a;
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            LongBgTaskQuotaManager.a(context, "GallerySyncManager.downloadForegroundFiles");
            this.this$0.o.e(1054, this.$priority, this.$resultList);
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context2 = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            LongBgTaskQuotaManager.d(context2, "GallerySyncManager.downloadForegroundFiles");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((yt8) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
