package com.oplus.gallery.framework.abilities.basecloudability.sync;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkRequest;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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

/* compiled from: SyncConditionService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/basecloudability/sync/SyncConditionService;", "Landroid/app/job/JobService;", "<init>", "()V", "c", "basecloudability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SyncConditionService extends JobService {
    public static final Lazy<JobScheduler> c = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<Boolean> d = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public JobParameters f14074a;
    public final SyncConditionService$receiver$1 b = new SyncConditionService$receiver$1(this);

    /* compiled from: SyncConditionService.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_product_light", false, 6));
        }
    }

    /* compiled from: SyncConditionService.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<JobScheduler> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final JobScheduler invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Object systemService = context.getSystemService("jobscheduler");
            if (systemService instanceof JobScheduler) {
                return (JobScheduler) systemService;
            }
            return null;
        }
    }

    /* compiled from: SyncConditionService.kt */
    /* loaded from: classes9.dex */
    public static final class c {
        public static void a(Context context) {
            Lazy<JobScheduler> lazy = SyncConditionService.c;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("com.oplus.gallery.cloudsync.sync.condition.job");
            intent.putExtra("wants_reschedule", false);
            LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
        }

        public static void b(Context context, boolean z, int i) {
            boolean z2;
            Lazy<JobScheduler> lazy = SyncConditionService.c;
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            Intrinsics.checkNotNullParameter(context, "context");
            if (bi8.i0() || bi8.h0() || SyncConditionService.d.getValue().booleanValue()) {
                kg8.c("SyncConditionService", 5, c.INSTANCE);
                return;
            }
            JobScheduler value = SyncConditionService.c.getValue();
            if (value != null) {
                ComponentName componentName = new ComponentName(context, SyncConditionService.class);
                JobServiceIdPool jobServiceIdPool = JobServiceIdPool.SYNC_CONDITION_SERVICE;
                JobInfo.Builder builder = new JobInfo.Builder(jobServiceIdPool.getJobId(), componentName);
                builder.setRequiredNetworkType(1);
                NetworkRequest.Builder addTransportType = new NetworkRequest.Builder().addTransportType(1);
                addTransportType.addCapability(12);
                addTransportType.addCapability(16);
                addTransportType.removeCapability(15);
                addTransportType.removeCapability(13);
                builder.setRequiredNetwork(addTransportType.build());
                if (z) {
                    builder.setRequiresCharging(true).setBackoffCriteria(28800000, 0);
                } else {
                    builder.setRequiresBatteryNotLow(true);
                }
                if (z2) {
                    builder.setMinimumLatency(300000).setOverrideDeadline(300000);
                }
                int schedule = value.schedule(builder.build());
                StringBuilder sb = new StringBuilder("[scheduleJob] jobId: ");
                sb.append(jobServiceIdPool.getJobId());
                sb.append(" requiresCharging: ");
                sb.append(z);
                sb.append(" resultState: ");
                d3c.a(sb, schedule, "SyncConditionService", null);
            }
        }
    }

    /* compiled from: SyncConditionService.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.SyncConditionService$onStartJob$1", f = "SyncConditionService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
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
                e01.c().z0();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        new c();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        kg8.e("SyncConditionService", "onCreate", null);
        LocalBroadcastManager.getInstance(this).registerReceiver(this.b, new IntentFilter("com.oplus.gallery.cloudsync.sync.condition.job"));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        kg8.e("SyncConditionService", "onDestroy", null);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.b);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Integer num;
        this.f14074a = jobParameters;
        StringBuilder sb = new StringBuilder("[onStartJob] jobId: ");
        if (jobParameters != null) {
            num = Integer.valueOf(jobParameters.getJobId());
        } else {
            num = null;
        }
        yn.c(sb, num, "SyncConditionService", null);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new d(null), 2, null);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        Integer num;
        StringBuilder sb = new StringBuilder("[onStopJob] jobId: ");
        if (jobParameters != null) {
            num = Integer.valueOf(jobParameters.getJobId());
        } else {
            num = null;
        }
        yn.c(sb, num, "SyncConditionService", null);
        return true;
    }
}
