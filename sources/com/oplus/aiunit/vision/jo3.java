package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudPageHelper.kt */
/* loaded from: classes9.dex */
public final class jo3 extends Lambda implements Function1<AccountManager.a, Unit> {
    final /* synthetic */ WeakReference<Activity> $activityRef;
    final /* synthetic */ CloudSyncOpenEntrance $entrance;
    final /* synthetic */ Function0<Unit> $isSuccessCallback;
    final /* synthetic */ boolean $open;
    final /* synthetic */ boolean $showCloseConfirmDialog;
    final /* synthetic */ Function0<Unit> $stopLoadingCallback;

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ WeakReference<Activity> $activityRef;
        final /* synthetic */ CloudSyncOpenEntrance $entrance;
        final /* synthetic */ Function0<Unit> $isSuccessCallback;
        final /* synthetic */ boolean $open;
        final /* synthetic */ boolean $showCloseConfirmDialog;
        final /* synthetic */ Function0<Unit> $stopLoadingCallback;

        /* compiled from: CloudPageHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.jo3$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0275a extends Lambda implements Function0<Unit> {
            public static final C0275a INSTANCE = new C0275a();

            /* compiled from: CloudPageHelper.kt */
            @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAppSettingAlbumSyncSwitch$2$1$1$1$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.jo3$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0276a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;

                public C0276a(Continuation<? super C0276a> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0276a(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        mtb mtb = do3.d;
                        if (mtb != null) {
                            Intrinsics.checkNotNull(mtb);
                            mtb.b();
                            do3.d = null;
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0276a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public C0275a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0276a(null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(WeakReference<Activity> weakReference, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
            super(0);
            this.$activityRef = weakReference;
            this.$open = z;
            this.$entrance = cloudSyncOpenEntrance;
            this.$showCloseConfirmDialog = z2;
            this.$isSuccessCallback = function0;
            this.$stopLoadingCallback = function02;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Activity activity = this.$activityRef.get();
            if (activity != null) {
                do3.b(this.$open, activity, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, C0275a.INSTANCE);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jo3(WeakReference<Activity> weakReference, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$activityRef = weakReference;
        this.$open = z;
        this.$entrance = cloudSyncOpenEntrance;
        this.$showCloseConfirmDialog = z2;
        this.$isSuccessCallback = function0;
        this.$stopLoadingCallback = function02;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AccountManager.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(AccountManager.a aVar) {
        Activity activity;
        boolean z = false;
        if (aVar != null && aVar.f14174a) {
            z = true;
        }
        if (z && (activity = this.$activityRef.get()) != null) {
            boolean z2 = this.$open;
            es.a(activity, z2, new a(this.$activityRef, z2, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback));
        }
    }
}
