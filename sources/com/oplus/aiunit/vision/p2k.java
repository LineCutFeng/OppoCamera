package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.cloudsync.CloudStorageSpaceInfo;
import com.oplus.gallery.settingpage.viewmodel.SettingViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SettingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.settingpage.viewmodel.SettingViewModel$loadCloudStorageInfoFromConfig$1", f = "SettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class p2k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SettingViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p2k(SettingViewModel settingViewModel, Continuation<? super p2k> continuation) {
        super(2, continuation);
        this.this$0 = settingViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p2k p2k = new p2k(this.this$0, continuation);
        p2k.L$0 = obj;
        return p2k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Unit unit = null;
            String i = bq4.i("cloud_storage_space_info", null);
            CloudStorageSpaceInfo.Companion.getClass();
            CloudStorageSpaceInfo a2 = CloudStorageSpaceInfo.b.a(i);
            if (a2 != null) {
                SettingViewModel settingViewModel = this.this$0;
                if (System.currentTimeMillis() - a2.getCacheTime() > 2592000000L) {
                    settingViewModel.f15411a.postValue((CloudStorageSpaceInfo) CloudStorageSpaceInfo.access$getDEFAULT$delegate$cp().getValue());
                    return Unit.INSTANCE;
                }
                settingViewModel.f15411a.postValue(a2);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this.this$0.f15411a.postValue((CloudStorageSpaceInfo) CloudStorageSpaceInfo.access$getDEFAULT$delegate$cp().getValue());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p2k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
