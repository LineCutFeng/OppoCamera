package com.oplus.gallery.cloudsyncpage;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.smb;
import com.oplus.aiunit.vision.wid;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CloudSyncModule.kt */
/* loaded from: classes8.dex */
public final class a extends smb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncModule f13753a;

    /* compiled from: CloudSyncModule.kt */
    /* renamed from: com.oplus.gallery.cloudsyncpage.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0704a extends Lambda implements Function0<String> {
        public static final C0704a INSTANCE = new C0704a();

        public C0704a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onBackground";
        }
    }

    /* compiled from: CloudSyncModule.kt */
    @DebugMetadata(c = "com.oplus.gallery.cloudsyncpage.CloudSyncModule$onAppCreated$1$1$onBackground$2", f = "CloudSyncModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e01.c().S();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CloudSyncModule.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onForeground";
        }
    }

    /* compiled from: CloudSyncModule.kt */
    @DebugMetadata(c = "com.oplus.gallery.cloudsyncpage.CloudSyncModule$onAppCreated$1$1$onForeground$2", f = "CloudSyncModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                e01.c().S();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CloudSyncModule.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Activity $activity;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Activity activity) {
            super(0);
            this.$activity = activity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onStarted: " + this.$activity;
        }
    }

    /* compiled from: CloudSyncModule.kt */
    @DebugMetadata(c = "com.oplus.gallery.cloudsyncpage.CloudSyncModule$onAppCreated$1$1$onStarted$2", f = "CloudSyncModule.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;
        final /* synthetic */ CloudSyncModule this$0;

        /* compiled from: CloudSyncModule.kt */
        /* renamed from: com.oplus.gallery.cloudsyncpage.a$f$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0705a extends Lambda implements Function0<String> {
            public static final C0705a INSTANCE = new C0705a();

            public C0705a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onStarted delay";
            }
        }

        /* compiled from: CloudSyncModule.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ ICloudSyncProxyDM $this_apply;
            final /* synthetic */ CloudSyncModule this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(ICloudSyncProxyDM iCloudSyncProxyDM, CloudSyncModule cloudSyncModule) {
                super(0);
                this.$this_apply = iCloudSyncProxyDM;
                this.this$0 = cloudSyncModule;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$this_apply.P0();
                ICloudSyncProxyDM iCloudSyncProxyDM = this.$this_apply;
                Context applicationContext = this.this$0.f15340a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                iCloudSyncProxyDM.s0(applicationContext);
                if (!bq4.e("is_region_cn", false, 6)) {
                    this.$this_apply.x();
                    this.$this_apply.q0(CloudSyncChannelType.OPLUS_CHANNEL).W();
                    return;
                }
                ICloudSyncProxyDM iCloudSyncProxyDM2 = this.$this_apply;
                Context applicationContext2 = this.this$0.f15340a.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                iCloudSyncProxyDM2.v0(applicationContext2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Activity activity, CloudSyncModule cloudSyncModule, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.this$0 = cloudSyncModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.$activity, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kg8.c("CloudSyncModule", 3, C0705a.INSTANCE);
            ICloudSyncProxyDM c = e01.c();
            Activity activity = this.$activity;
            CloudSyncModule cloudSyncModule = this.this$0;
            c.Q();
            c.W0();
            c.a1((AppCompatActivity) activity);
            wid.f11707a.b(new b(c, cloudSyncModule));
            c.q0(CloudSyncChannelType.OPLUS_CHANNEL).T0(cloudSyncModule.b);
            c.q0(CloudSyncChannelType.GOOGLE_CHANNEL).T0(cloudSyncModule.b);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(CloudSyncModule cloudSyncModule) {
        this.f13753a = cloudSyncModule;
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void f(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(activity, "activity");
        kg8.c("CloudSyncModule", 3, new e(activity));
        if ((activity instanceof BaseActivity) && ((BaseActivity) activity).R() == BaseActivity.PageType.MAIN) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) activity), Dispatchers.getIO(), null, new f(activity, this.f13753a, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void g() {
        kg8.c("CloudSyncModule", 3, c.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d(null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
    public final void h() {
        kg8.c("CloudSyncModule", 3, C0704a.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(null), 2, null);
    }
}
