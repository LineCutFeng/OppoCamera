package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.gallery.business_lib.cloudsync.CloudSyncOpenEntrance;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudPageHelper.kt */
/* loaded from: classes9.dex */
public final class io3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ WeakReference<Activity> $activityRef;
    final /* synthetic */ CloudSyncOpenEntrance $entrance;
    final /* synthetic */ Function0<Unit> $isSuccessCallback;
    final /* synthetic */ boolean $open;
    final /* synthetic */ boolean $showCloseConfirmDialog;
    final /* synthetic */ Function0<Unit> $stopLoadingCallback;

    /* compiled from: CloudPageHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        public static final a INSTANCE = new a();

        /* compiled from: CloudPageHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudPageHelper$setAppSettingAlbumSyncSwitch$1$1$1$1", f = "CloudPageHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.io3$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0256a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public C0256a(Continuation<? super C0256a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0256a(continuation);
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
                return ((C0256a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0256a(null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public io3(WeakReference<Activity> weakReference, boolean z, CloudSyncOpenEntrance cloudSyncOpenEntrance, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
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
            do3.b(this.$open, activity, this.$entrance, this.$showCloseConfirmDialog, this.$isSuccessCallback, this.$stopLoadingCallback, a.INSTANCE);
        }
    }
}
