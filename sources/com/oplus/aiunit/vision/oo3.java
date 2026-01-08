package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CloudPageHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$showStorageUpgradeDialog$1", f = "CloudPageHelper.kt", i = {}, l = {967}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class oo3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FragmentActivity $activity;
    final /* synthetic */ String $fromTrack;
    final /* synthetic */ CloudUpgradeDialogFromType $fromType;
    final /* synthetic */ Function0<Unit> $onSuccess;
    final /* synthetic */ Integer $uploadingCount;
    int label;

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "showStorageUpgradeDialog result:" + this.$it;
        }
    }

    /* compiled from: CloudPageHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$showStorageUpgradeDialog$1$uploadCount$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Integer $uploadingCount;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num, FragmentActivity fragmentActivity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$uploadingCount = num;
            this.$activity = fragmentActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$uploadingCount, this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            lnl second;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                h.z.getClass();
                Pair<Integer, lnl> pair = h.c.a().b;
                int i2 = 0;
                if (pair == null || (second = pair.getSecond()) == null) {
                    i = 0;
                } else {
                    i = second.c;
                }
                if (i == 1003) {
                    Integer num = this.$uploadingCount;
                    if (num == null) {
                        p6n p = vs3.p(this.$activity);
                        num = Boxing.boxInt(p.e + p.f);
                    }
                    i2 = num.intValue();
                }
                return Boxing.boxInt(i2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(CloudUpgradeDialogFromType cloudUpgradeDialogFromType, FragmentActivity fragmentActivity, String str, Integer num, Function0<Unit> function0, Continuation<? super oo3> continuation) {
        super(2, continuation);
        this.$fromType = cloudUpgradeDialogFromType;
        this.$activity = fragmentActivity;
        this.$fromTrack = str;
        this.$uploadingCount = num;
        this.$onSuccess = function0;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Function0 function0, boolean z) {
        kg8.i("CloudPageHelper", new a(z), 2);
        if (z) {
            if (function0 != null) {
                function0.invoke();
            }
            h.z.getClass();
            h.c.a().l(0);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new oo3(this.$fromType, this.$activity, this.$fromTrack, this.$uploadingCount, this.$onSuccess, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0094  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0019
            if (r1 != r3) goto L_0x0011
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x003a
        L_0x0011:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0019:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType r8 = r7.$fromType
            boolean r8 = r8.getShowTips()
            if (r8 == 0) goto L_0x0061
            kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()
            com.oplus.aiunit.vision.oo3$b r1 = new com.oplus.aiunit.vision.oo3$b
            java.lang.Integer r5 = r7.$uploadingCount
            androidx.fragment.app.FragmentActivity r6 = r7.$activity
            r1.<init>(r5, r6, r4)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r7)
            if (r8 != r0) goto L_0x003a
            return r0
        L_0x003a:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r8 <= 0) goto L_0x0057
            androidx.fragment.app.FragmentActivity r0 = r7.$activity
            int r1 = com.oplus.gallery.framework.abilities.ocloudsync.R$string.cloudsync_space_not_enough_with_upload_file_count_text
            java.lang.Integer r5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.String r5 = com.oplus.aiunit.vision.xxb.b(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r0 = r0.getString(r1, r5)
            goto L_0x0058
        L_0x0057:
            r0 = r4
        L_0x0058:
            java.lang.String r1 = "showStorageUpgradeDialog uploadCount："
            java.lang.String r5 = "CloudPageHelper"
            com.oplus.aiunit.vision.mq.b(r1, r8, r5, r2)
            goto L_0x0062
        L_0x0061:
            r0 = r4
        L_0x0062:
            com.oplus.aiunit.vision.ow3 r8 = new com.oplus.aiunit.vision.ow3
            r8.<init>()
            java.lang.String r1 = r7.$fromTrack
            r8.c = r1
            r8.d = r0
            com.oplus.gallery.business_lib.cloudsync.CloudUpgradeDialogFromType r0 = r7.$fromType
            boolean r0 = r0.isRecommend()
            r8.b = r0
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.$onSuccess
            com.oplus.aiunit.vision.hok r1 = new com.oplus.aiunit.vision.hok
            r1.<init>(r0, r2)
            r8.f8252a = r1
            androidx.fragment.app.FragmentActivity r0 = r7.$activity
            com.oplus.aiunit.vision.af3.a(r3)
            com.heytap.cloudkit.libpay.coui.panel.CloudBottomSheetDialogFragment r1 = new com.heytap.cloudkit.libpay.coui.panel.CloudBottomSheetDialogFragment
            r1.<init>()
            boolean r2 = r8.b
            if (r2 == 0) goto L_0x0094
            com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment r2 = new com.heytap.cloudkit.libpay.upgrade.ui.CloudPayRecommendedPanelFragment
            r2.<init>()
            r1.e = r2
            goto L_0x00aa
        L_0x0094:
            int r2 = com.heytap.cloudkit.libpay.upgrade.ui.CloudMorePayPanelFragment.s
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r5 = "key_from_third_app"
            r2.putBoolean(r5, r3)
            com.heytap.cloudkit.libpay.upgrade.ui.CloudMorePayPanelFragment r3 = new com.heytap.cloudkit.libpay.upgrade.ui.CloudMorePayPanelFragment
            r3.<init>()
            r3.setArguments(r2)
            r1.e = r3
        L_0x00aa:
            androidx.lifecycle.ViewModelProvider r2 = new androidx.lifecycle.ViewModelProvider
            r2.<init>(r0)
            java.lang.Class<com.heytap.cloudkit.libpay.upgrade.viewmodel.BizContentViewModel> r3 = com.heytap.cloudkit.libpay.upgrade.viewmodel.BizContentViewModel.class
            androidx.lifecycle.ViewModel r2 = r2.get(r3)
            com.heytap.cloudkit.libpay.upgrade.viewmodel.BizContentViewModel r2 = (com.heytap.cloudkit.libpay.upgrade.viewmodel.BizContentViewModel) r2
            java.lang.String r3 = r8.c
            r2.b = r3
            java.lang.String r3 = r8.d
            r2.f1521a = r3
            androidx.lifecycle.ViewModelProvider r2 = new androidx.lifecycle.ViewModelProvider
            r2.<init>(r0)
            java.lang.Class<com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel> r3 = com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel.class
            androidx.lifecycle.ViewModel r2 = r2.get(r3)
            com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel r2 = (com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayViewModel) r2
            com.heytap.cloudkit.libcommon.livedata.UnPeekLiveData<java.lang.Boolean> r2 = r2.f1524a
            com.oplus.aiunit.vision.nw3 r3 = new com.oplus.aiunit.vision.nw3
            r5 = 0
            r3.<init>(r8, r5)
            r2.observe(r0, r3)
            androidx.fragment.app.FragmentActivity r7 = r7.$activity
            androidx.fragment.app.FragmentManager r7 = r7.getSupportFragmentManager()
            r1.show(r7, r4)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.oo3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((oo3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
