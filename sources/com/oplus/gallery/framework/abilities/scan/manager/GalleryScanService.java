package com.oplus.gallery.framework.abilities.scan.manager;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lcb;
import com.oplus.aiunit.vision.pnn;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.sej;
import com.oplus.aiunit.vision.tpi;
import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.videoeditor.requestconverter.utils.TextUtil;

/* loaded from: classes9.dex */
public class GalleryScanService extends JobService {

    /* renamed from: a  reason: collision with root package name */
    public JobParameters f14232a;
    public final a b = new a();

    /* loaded from: classes9.dex */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            GalleryScanService galleryScanService = GalleryScanService.this;
            JobParameters jobParameters = galleryScanService.f14232a;
            if (jobParameters != null) {
                galleryScanService.jobFinished(jobParameters, intent.getBooleanExtra("wantsReschedule.key", false));
            }
        }
    }

    public static void a(Context context, boolean z) {
        Intent intent = new Intent("com.oplus.gallery.framework.abilities.scan.job");
        intent.putExtra("wantsReschedule.key", z);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
        kg8.d("GalleryScan.GalleryScanService", "finishJob: jobId: " + JobServiceIdPool.GALLERY_SCAN_SERVICE.getJobId());
    }

    public static void b(Context context) {
        ComponentName componentName = new ComponentName(context, GalleryScanService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        JobServiceIdPool jobServiceIdPool = JobServiceIdPool.GALLERY_SCAN_SERVICE;
        JobInfo.Builder builder = new JobInfo.Builder(jobServiceIdPool.getJobId(), componentName);
        boolean z = at8.d;
        if (z) {
            builder.setMinimumLatency(25000).setOverrideDeadline(25000).setBackoffCriteria(SDKConfig.CWR_TIME, 0);
        } else {
            builder.setBackoffCriteria(TextUtil.ONE_HOUR, 0);
            lcb.a(builder);
        }
        JobInfo build = builder.build();
        if (jobScheduler != null) {
            int schedule = jobScheduler.schedule(build);
            StringBuilder sb = new StringBuilder("scheduleJob, jobId: ");
            sb.append(jobServiceIdPool.getJobId());
            sb.append(",realStatus: ");
            sb.append(schedule);
            sb.append(",testModel: ");
            al2.b(sb, z, "GalleryScan.GalleryScanService", 3);
            return;
        }
        sej.d(context, 2, "CreateJobScheduleToScan");
        kg8.b("GalleryScan.GalleryScanService", 3, "JobScheduler init failed.");
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        long currentTimeMillis = System.currentTimeMillis();
        qi8.d("GalleryScan.GalleryScanService.onCreate");
        try {
            LocalBroadcastManager.getInstance(this).registerReceiver(this.b, new IntentFilter("com.oplus.gallery.framework.abilities.scan.job"));
        } finally {
            qi8.g();
            kg8.K("GalleryScan.GalleryScanService", "onCreate, registerReceiver cost time=" + (System.currentTimeMillis() - currentTimeMillis), null);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        boolean z;
        StringBuilder sb = new StringBuilder("onDestroy, wakeLock isHeld:");
        PowerManager.WakeLock wakeLock = pnn.f8583a;
        if (wakeLock == null) {
            kg8.I("WakeLockUtil", "isHeld, wakeLock is null");
            z = false;
        } else {
            z = wakeLock.isHeld();
        }
        sb.append(z);
        kg8.K("GalleryScan.GalleryScanService", sb.toString(), null);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.b);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        kg8.d("GalleryScan.GalleryScanService", "onStartJob");
        tpi.b(this, null, false, "GalleryScan.GalleryScanService");
        kg8.d("GalleryScan.GalleryScanService", "JobParameters parameters onStartJob, jobId: " + jobParameters.getJobId());
        this.f14232a = jobParameters;
        if (an8.i(this, false, false)) {
            GalleryScanSyncTaskManager.INSTANCE.doAllDataScan(2);
            kg8.I("GalleryScan.GalleryScanService", "onStartJob, jobId: " + jobParameters.getJobId() + " is running");
        } else {
            sej.d(this, 2, "RunScanOnJobStart");
            kg8.I("GalleryScan.GalleryScanService", "onStartJob: jobId: " + jobParameters.getJobId() + " is not not allow. it will restart next time.");
            jobFinished(jobParameters, true);
        }
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        boolean z;
        if (jobParameters == null) {
            kg8.o("GalleryScan.GalleryScanService", "onStopJob, parameters is null!", null);
        } else {
            StringBuilder sb = new StringBuilder("onStopJob, jobId: ");
            sb.append(jobParameters.getJobId());
            sb.append(", reason:");
            sb.append(jobParameters.getStopReason());
            sb.append(", isHeld:");
            PowerManager.WakeLock wakeLock = pnn.f8583a;
            if (wakeLock == null) {
                kg8.I("WakeLockUtil", "isHeld, wakeLock is null");
                z = false;
            } else {
                z = wakeLock.isHeld();
            }
            sb.append(z);
            kg8.K("GalleryScan.GalleryScanService", sb.toString(), null);
        }
        return !an8.u();
    }
}
