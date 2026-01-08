package com.oplus.gallery.framework.abilities.scan.manager;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import androidx.media3.common.C;
import com.heytap.addon.app.OplusWhiteListManager;
import com.oplus.aiunit.vision.aej;
import com.oplus.aiunit.vision.am2;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.aql;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bja;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.byj;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.eud;
import com.oplus.aiunit.vision.f26;
import com.oplus.aiunit.vision.feb;
import com.oplus.aiunit.vision.fp7;
import com.oplus.aiunit.vision.g2f;
import com.oplus.aiunit.vision.geb;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.ij8;
import com.oplus.aiunit.vision.iw9;
import com.oplus.aiunit.vision.iwc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.m2d;
import com.oplus.aiunit.vision.mie;
import com.oplus.aiunit.vision.mq;
import com.oplus.aiunit.vision.ncd;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.o4f;
import com.oplus.aiunit.vision.ogh;
import com.oplus.aiunit.vision.os8;
import com.oplus.aiunit.vision.p0n;
import com.oplus.aiunit.vision.pl9;
import com.oplus.aiunit.vision.pmc;
import com.oplus.aiunit.vision.pnn;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rjb;
import com.oplus.aiunit.vision.s28;
import com.oplus.aiunit.vision.sej;
import com.oplus.aiunit.vision.sj8;
import com.oplus.aiunit.vision.skh;
import com.oplus.aiunit.vision.st3;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.uej;
import com.oplus.aiunit.vision.uul;
import com.oplus.aiunit.vision.vf1;
import com.oplus.aiunit.vision.vfl;
import com.oplus.aiunit.vision.vl3;
import com.oplus.aiunit.vision.vm8;
import com.oplus.aiunit.vision.wwm;
import com.oplus.aiunit.vision.xc2;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.ynm;
import com.oplus.aiunit.vision.yud;
import com.oplus.aiunit.vision.z33;
import com.oplus.aiunit.vision.z7l;
import com.oplus.aiunit.vision.z7o;
import com.oplus.aiunit.vision.zc2;
import com.oplus.aiunit.vision.zm8;
import com.oplus.aiunit.vision.znd;
import com.oplus.aiunit.vision.zt4;
import com.oplus.breakpad.BreakpadManager;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.abilities.scan.memories.MemoriesScanner;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.standard_lib.scheduler.JobServiceIdPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes9.dex */
public enum GalleryScanSyncTaskManager {
    INSTANCE;
    
    private static final int DELAY_FORCE_STOP_GALLERY;
    private static final int FIRST_SCAN_TYPE;
    private static final Set<Integer> FOREGROUND_TRIGGER_WHITELIST;
    private static final int IMAGE_ONCE_SCAN_COUNT;
    private static final int LOOP;
    private static final int LOOP_SCAN_TYPE;
    private static final ArrayList<String> OTHER_SCANNERS;
    private static final String SCANNER_THREAD_NAME;
    private static final int SCANNER_THREAD_PRIPORTY;
    private static final ArrayList<aej> SCAN_CONFIGS;
    private static final String SCENE_CREATE_SCANNER_EMPTY;
    private static final String SCENE_OVER_MEMORY_SIZE;
    private static final String SCENE_RUN_SCANNER_DISABLE;
    private static final String SCENE_RUN_SCANNER_EXCEPTION;
    private static final String SCENE_SCANNER_RUNNING;
    private static final String SCENE_WRONG_SCANNER_TYPE;
    private static final String TAG;
    private static final int VIDEO_ONCE_SCAN_COUNT;
    private os8 mGalleryScanProgressCollector;
    private boolean mNeedRescan;
    private aej mScanConfig;
    private ArrayList<vm8> mScanners;
    private long mStartNativeHeapFreeSize;
    private Handler mWorkHandler;
    private int mScanType = -1;
    private volatile int mScanProgress = -1;
    private boolean mCanScanWhenGalleryRunOnTop = false;
    private final Context mContext = zt4.f13129a;

    /* loaded from: classes9.dex */
    public class a extends ArrayList<String> {
        public a() {
            add((String) y11.f.f.getValue());
        }
    }

    /* loaded from: classes9.dex */
    public class b extends ArrayList<aej> {
        public b() {
            aej aej = new aej(GalleryScanSyncTaskManager.FIRST_SCAN_TYPE, GalleryScanSyncTaskManager.IMAGE_ONCE_SCAN_COUNT, GalleryScanSyncTaskManager.VIDEO_ONCE_SCAN_COUNT, false);
            aej aej2 = new aej(GalleryScanSyncTaskManager.LOOP_SCAN_TYPE, GalleryScanSyncTaskManager.IMAGE_ONCE_SCAN_COUNT, GalleryScanSyncTaskManager.VIDEO_ONCE_SCAN_COUNT, false);
            aej aej3 = new aej();
            add(aej);
            for (int i = 0; i < 3; i++) {
                add(aej2);
            }
            add(aej3);
        }
    }

    /* loaded from: classes9.dex */
    public static class c extends z7l<GalleryScanSyncTaskManager> {
        public c(GalleryScanSyncTaskManager galleryScanSyncTaskManager, Looper looper) {
            super(galleryScanSyncTaskManager, looper);
        }

        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, GalleryScanSyncTaskManager galleryScanSyncTaskManager) {
            GalleryScanSyncTaskManager galleryScanSyncTaskManager2 = galleryScanSyncTaskManager;
            if (message.what == 1) {
                Object obj = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.a(zt4.f13129a, "GalleryScan.GalleryScanSyncTaskManager->WorkHandler.handleMessage");
                galleryScanSyncTaskManager2.handleScanMsg(message.arg1, message.arg2);
                LongBgTaskQuotaManager.d(zt4.f13129a, "GalleryScan.GalleryScanSyncTaskManager->WorkHandler.handleMessage");
            }
        }
    }

    static {
        Integer num;
        int i;
        int i2;
        int i3;
        int i4 = 0;
        Object e = an8.e("int_image_once_scan_count");
        Integer num2 = null;
        if (e instanceof Integer) {
            num = (Integer) e;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i <= 0) {
            i2 = 500;
        } else {
            i2 = i;
        }
        kg8.b("GalleryScan.GalleryScanMonitor", 3, cfi.a("getCloudImageOnceScanCount, cloudValue = ", i, ", return result = ", i2));
        IMAGE_ONCE_SCAN_COUNT = i2;
        Object e2 = an8.e("int_video_once_scan_count");
        if (e2 instanceof Integer) {
            num2 = (Integer) e2;
        }
        if (num2 != null) {
            i4 = num2.intValue();
        }
        if (i4 <= 0) {
            i3 = 62;
        } else {
            i3 = i4;
        }
        kg8.b("GalleryScan.GalleryScanMonitor", 3, cfi.a("getCloudVideoOnceScanCount, cloudValue = ", i4, ", return result = ", i3));
        VIDEO_ONCE_SCAN_COUNT = i3;
        OTHER_SCANNERS = new a();
        SCAN_CONFIGS = new b();
        FOREGROUND_TRIGGER_WHITELIST = Set.of(3);
    }

    GalleryScanSyncTaskManager() {
        HandlerThread handlerThread = new HandlerThread(SCANNER_THREAD_NAME);
        handlerThread.setPriority(3);
        handlerThread.start();
        if (handlerThread.getLooper() != null) {
            this.mWorkHandler = new c(this, handlerThread.getLooper());
            initBreakPad();
            kg8.b(TAG, 3, "GalleryScanSyncTaskManager INSTANCE");
        }
    }

    private boolean checkOCRScanAuthorizedIfNeed() {
        h7a h7a = (h7a) ((GalleryApplication) this.mContext).a(h7a.class);
        if (h7a != null) {
            Boolean l6 = h7a.l6("feature_is_support_super_text_v2", false);
            h7a.close();
            if (Boolean.TRUE.equals(l6)) {
                kg8.b(TAG, 3, "checkOCRScanAuthorizedIfNeed, support super text v2");
                return true;
            }
        }
        kg8.b(TAG, 3, "checkOCRScanAuthorizedIfNeed, check super text v1");
        return isScanAuthorized("authorize_text_ocr_service");
    }

    private ArrayList<vm8> createScanners(int i) {
        ArrayList<vm8> arrayList;
        StringBuilder sb = new StringBuilder();
        int i2 = at8.f2072a;
        int i3 = i & i2;
        if (i3 != -1) {
            arrayList = new ArrayList<>();
            if ((i3 & 128) == 128) {
                arrayList.add(new pmc(this.mContext));
                sb.append("MEDIA_SCAN, ");
            }
            if ((i3 & 8192) == 8192) {
                arrayList.add(new znd(this.mContext));
                sb.append("O_CLOUD_SYNC_SCAN, ");
            }
            if ((i3 & 256) == 256) {
                arrayList.add(new m2d(this.mContext));
                sb.append("MODEL_DOWNLOAD_SCAN, ");
            }
            if ((i3 & 4) == 4) {
                arrayList.add(new rjb(this.mContext));
                sb.append("LABEL_SCAN, ");
            }
            if ((i3 & 8) == 8) {
                arrayList.add(new byj(this.mContext));
                sb.append("SENIOR_SELECT_SCAN, ");
            }
            if ((i3 & 16) == 16) {
                arrayList.add(new vf1(this.mContext));
                sb.append("AUTO_CROP_SCAN, ");
            }
            if ((i3 & 2097152) == 2097152 && isScanAuthorized("authorize_travel_scan") && bq4.b("feature_is_support_travel_classify")) {
                arrayList.add(new p0n(this.mContext));
                sb.append("TRAVEL_SCAN, ");
            }
            synchronized (this) {
                if ((i3 & 2) == 2) {
                    if (isScanAuthorized("authorize_face_scan")) {
                        arrayList.add(new fp7(this.mContext, this.mGalleryScanProgressCollector, this.mCanScanWhenGalleryRunOnTop));
                        sb.append("FACE_SCAN, ");
                    }
                }
            }
            if ((i3 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) == 33554432 && isScanAuthorized("authorize_travel_scan") && bq4.b("feature_is_support_travel_classify")) {
                arrayList.add(new wwm(this.mContext));
                sb.append("TRAVEL_COVER_SCAN, ");
            }
            if ((i3 & 4194304) == 4194304 && bq4.b("feature_is_support_pet_classify")) {
                arrayList.add(new o4f(this.mContext));
                sb.append("PET_SCAN, ");
            }
            if ((i3 & 8388608) == 8388608 && bq4.b("feature_is_support_pet_classify")) {
                arrayList.add(new g2f(this.mContext));
                sb.append("PERSON_PET_GROUP_SCAN, ");
            }
            if ((i3 & 1024) == 1024 && isSupportMultiModal()) {
                arrayList.add(new ncd(this.mContext));
                sb.append("MULTI_MODAL_SCAN, ");
            }
            if ((i3 & 32) == 32 && checkOCRScanAuthorizedIfNeed()) {
                arrayList.add(new yud(this.mContext));
                sb.append("OCR_SCAN, ");
            }
            if ((i3 & 262144) == 262144 && isSupportOcrEmbedding()) {
                arrayList.add(new eud(this.mContext));
                sb.append("OCR_EMBEDDING_SCAN, ");
            }
            if ((i3 & 16384) == 16384) {
                arrayList.add(new z7o(this.mContext));
                sb.append("createScanners: xqip cache will scan");
            }
            if ((i3 & 64) == 64) {
                arrayList.add(new MemoriesScanner(this.mContext));
                sb.append("MEMORIES_SCAN, ");
            }
            if ((i3 & 65536) == 65536) {
                arrayList.add(new f26(this.mContext));
                sb.append("EDIT_INFO_SCAN, ");
            }
            if ((i3 & 32768) == 32768) {
                arrayList.add(new s28(this.mContext));
                sb.append("FLAW_SCANNER, ");
            }
            if ((i3 & 131072) == 131072) {
                arrayList.add(new st3(this.mContext));
                sb.append("CLOUD_SYNC_SLIMMING_SCAN, ");
            }
            synchronized (this) {
                if ((i3 & 524288) == 524288) {
                    if (isScanAuthorized("authorize_face_scan")) {
                        arrayList.add(new pl9(this.mContext, this.mGalleryScanProgressCollector, this.mCanScanWhenGalleryRunOnTop));
                        sb.append("HD FACE_SCAN, ");
                    }
                }
            }
            if ((i3 & 1048576) == 1048576) {
                arrayList.add(new ogh(this.mContext));
                sb.append("POI_GRID_SCAN, ");
            }
            if ((i3 & 134217728) == 134217728 && bq4.b("feature_is_support_health_classify")) {
                arrayList.add(new iw9(this.mContext));
                sb.append("HEALTH_SCAN, ");
            }
            if ((16777216 & i3) == 16777216 && bq4.b("feature_is_support_study_classify")) {
                arrayList.add(new vfl(this.mContext));
                sb.append("STUDY_SCAN, ");
            }
            if ((67108864 & i3) == 67108864 && bq4.b("feature_is_support_caption")) {
                arrayList.add(new z33(this.mContext));
                sb.append("CAPTION_SCAN, ");
            }
        } else {
            arrayList = null;
        }
        if (bi8.f2380a) {
            kg8.b(TAG, 3, "createScanners: scanTypes:" + Integer.toBinaryString(i3) + ", SCAN_MODELS:" + Integer.toBinaryString(i2) + ", scanners: " + ((Object) sb));
        }
        return arrayList;
    }

    public void doMemoryCheckAndKill() {
        boolean z;
        boolean hasNoMessagesInHandler = hasNoMessagesInHandler();
        u4c.a("doMemoryCheck hasNoMessagesInHandler:", hasNoMessagesInHandler, TAG, 3);
        if (hasNoMessagesInHandler) {
            IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) this.mContext).a(IDownloadAbility.class);
            if (iDownloadAbility != null) {
                z = iDownloadAbility.T2();
            } else {
                z = true;
            }
            yfa.b(iDownloadAbility);
            if (!z) {
                kg8.G(3, TAG, "doMemoryCheck, isModelDownloadIdle, not kill gallery!");
                Object obj = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.d(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.doMemoryCheckAndKill");
                return;
            } else if (an8.u()) {
                kg8.G(3, TAG, "doMemoryCheck, user use phone, not kill gallery!");
                Object obj2 = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.d(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.doMemoryCheckAndKill");
                return;
            } else {
                boolean needKillGallery = needKillGallery(this.mStartNativeHeapFreeSize, Debug.getNativeHeapFreeSize());
                kg8.G(3, TAG, "doMemoryCheck, needKillGallery:" + needKillGallery);
                this.mStartNativeHeapFreeSize = 0;
                if (needKillGallery) {
                    kg8.G(3, TAG, "doMemoryCheck, nativeHeapFreeSize increase too much, we need kill gallery!");
                    sej.d(this.mContext, 2, SCENE_OVER_MEMORY_SIZE);
                    tt.a();
                }
            }
        }
        Object obj3 = LongBgTaskQuotaManager.f13303a;
        LongBgTaskQuotaManager.d(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.doMemoryCheckAndKill end");
    }

    public void handleScanMsg(int i, int i2) {
        Runnable runnable;
        Handler handler;
        this.mNeedRescan = false;
        long currentTimeMillis = System.currentTimeMillis();
        kg8.G(3, TAG, cfi.a("handleScanMsg triggerType =", i, ",scanType =", i2));
        if (isPackagesInStageProtectList(OTHER_SCANNERS)) {
            kg8.G(3, TAG, cfi.a("handleScanMsg is other scanner running, return. triggerType =", i, ", scanType =", i2));
            long currentTimeMillis2 = System.currentTimeMillis();
            int i3 = sej.f9878a;
            ynm.c(kom.b, "2006012011", "2006012", null, false, new uej(currentTimeMillis2, i), 12);
            notifyCollector(i2, 7, null);
            return;
        }
        ArrayList<vm8> createScanners = createScanners(i2);
        if (createScanners == null || createScanners.isEmpty()) {
            kg8.G(3, TAG, "handleScanMsg no support scanner so return");
            sej.d(this.mContext, i, SCENE_CREATE_SCANNER_EMPTY);
            notifyCollector(i2, 7, null);
            return;
        }
        synchronized (this) {
            try {
                this.mScanners = createScanners;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mScanType = -1;
        an8.f2001a = SystemClock.uptimeMillis();
        an8.e = SystemClock.uptimeMillis();
        an8.g(this.mContext);
        an8.v(this.mContext);
        an8.c = qz1.a(this.mContext);
        Context context = this.mContext;
        if (an8.s(context)) {
            kg8.b("GalleryScan.GalleryScanMonitor", 3, "refreshScanTaskStartTime, reset");
            long currentTimeMillis3 = System.currentTimeMillis();
            int i4 = at8.f2072a;
            r8j.k(context, null, "pref_scan_task_start_time_key", currentTimeMillis3);
            r8j.h(context, null, "pref_face_scan_went_well_key", false);
            r8j.h(context, null, "pref_label_scan_went_well_key", false);
        }
        Context context2 = this.mContext;
        Intrinsics.checkNotNullParameter(context2, "context");
        zm8 zm8 = new zm8(context2, new Handler(Looper.getMainLooper()));
        an8.h = zm8;
        ContentResolver contentResolver = context2.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.Global.getUriFor("deep_sleep_enter_ts"), false, zm8);
        }
        an8.b(context2);
        pnn.a(this.mContext, TAG);
        sj8 sj8 = new sj8();
        iwc iwc = new iwc();
        Intrinsics.checkNotNullParameter(iwc, "monitorStrategy");
        ArrayList arrayList = sj8.f9953a;
        if (!arrayList.contains(iwc)) {
            arrayList.add(iwc);
        }
        try {
            try {
                if (bq4.b("is_region_cn")) {
                    int jobId = JobServiceIdPool.GALLERY_SCAN_SERVICE.getJobId();
                    CopyOnWriteArrayList<feb> copyOnWriteArrayList = geb.f4549a;
                    synchronized (geb.class) {
                        try {
                            geb.a(jobId, 60000);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                skh.a(this.mContext);
                if (!createScanners.isEmpty()) {
                    sj8.a();
                }
                List<aej> arrayList2 = new ArrayList();
                synchronized (this) {
                    try {
                        if (isAllowForegroundTrigger(i)) {
                            aej aej = this.mScanConfig;
                            if (aej != null) {
                                arrayList2 = List.of(aej);
                            } else {
                                kg8.G(3, TAG, "triggerType is from front but mScanConfig is null , triggerType" + i);
                            }
                        } else {
                            arrayList2 = SCAN_CONFIGS;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                for (aej aej2 : arrayList2) {
                    kg8.b(TAG, 3, "handleScanMsg scanConfig:" + aej2 + ", triggerType:" + i);
                    Iterator<vm8> it = createScanners.iterator();
                    while (it.hasNext()) {
                        vm8 next = it.next();
                        Intrinsics.checkNotNullParameter(next, "listener");
                        ArrayList arrayList3 = iwc.b;
                        if (!arrayList3.contains(next)) {
                            arrayList3.add(next);
                        }
                        runScanTask(next, i, aej2);
                        Intrinsics.checkNotNullParameter(next, "listener");
                        iwc.b.remove(next);
                    }
                }
                synchronized (this) {
                    try {
                        this.mScanners = null;
                        this.mScanConfig = null;
                        this.mGalleryScanProgressCollector = null;
                        this.mCanScanWhenGalleryRunOnTop = false;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                Intrinsics.checkNotNullParameter(iwc, "monitorStrategy");
                sj8.f9953a.remove(iwc);
                sj8.b();
                this.mScanType = -1;
                pnn.b();
                skh.d(this.mContext);
                an8.x(this.mContext);
                geb.b(JobServiceIdPool.GALLERY_SCAN_SERVICE.getJobId());
                Object obj = LongBgTaskQuotaManager.f13303a;
                LongBgTaskQuotaManager.a(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.handleScanMsg post delayed");
                handler = this.mWorkHandler;
                runnable = new vl3(this, 3);
            } catch (Throwable th5) {
                synchronized (this) {
                    try {
                        this.mScanners = null;
                        this.mScanConfig = null;
                        this.mGalleryScanProgressCollector = null;
                        this.mCanScanWhenGalleryRunOnTop = false;
                        Intrinsics.checkNotNullParameter(iwc, "monitorStrategy");
                        sj8.f9953a.remove(iwc);
                        sj8.b();
                        this.mScanType = -1;
                        pnn.b();
                        skh.d(this.mContext);
                        an8.x(this.mContext);
                        geb.b(JobServiceIdPool.GALLERY_SCAN_SERVICE.getJobId());
                        Object obj2 = LongBgTaskQuotaManager.f13303a;
                        LongBgTaskQuotaManager.a(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.handleScanMsg post delayed");
                        this.mWorkHandler.postDelayed(new am2(this, 5), C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                        GalleryScanService.a(this.mContext, this.mNeedRescan);
                        throw th5;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
        } catch (Exception e) {
            sej.d(this.mContext, i, SCENE_RUN_SCANNER_EXCEPTION);
            notifyCollector(i2, 7, null);
            kg8.G(3, TAG, "handleScanMsg, e:" + e);
            synchronized (this) {
                try {
                    this.mScanners = null;
                    this.mScanConfig = null;
                    this.mGalleryScanProgressCollector = null;
                    this.mCanScanWhenGalleryRunOnTop = false;
                    Intrinsics.checkNotNullParameter(iwc, "monitorStrategy");
                    sj8.f9953a.remove(iwc);
                    sj8.b();
                    this.mScanType = -1;
                    pnn.b();
                    skh.d(this.mContext);
                    an8.x(this.mContext);
                    geb.b(JobServiceIdPool.GALLERY_SCAN_SERVICE.getJobId());
                    Object obj3 = LongBgTaskQuotaManager.f13303a;
                    LongBgTaskQuotaManager.a(this.mContext, "GalleryScan.GalleryScanSyncTaskManager.handleScanMsg post delayed");
                    handler = this.mWorkHandler;
                    runnable = new aql(this, 5);
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        }
        handler.postDelayed(runnable, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        GalleryScanService.a(this.mContext, this.mNeedRescan);
        kg8.G(3, TAG, "handleScanMsg, end. cost time=" + (System.currentTimeMillis() - currentTimeMillis));
    }

    private boolean hasNoMessagesInHandler() {
        Handler handler = this.mWorkHandler;
        if (handler == null || !handler.hasMessages(1)) {
            return true;
        }
        return false;
    }

    private void initBreakPad() {
        kg8.b(TAG, 3, "initBreakPad");
        zc2.f12928a.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job) null, 1, (Object) null)), null, null, new xc2(null), 3, null);
        Context context = this.mContext;
        int i = at8.f2072a;
        String str = context.getFilesDir().getAbsolutePath() + "/crash.cb";
        Intrinsics.checkNotNullParameter(str, "cachedFile");
        BreakpadManager.setCachedFile(str);
        BreakpadManager.setRename(false);
        kg8.b(TAG, 3, "initBreakPad end!");
    }

    private boolean isAllowForegroundTrigger(int i) {
        return FOREGROUND_TRIGGER_WHITELIST.contains(Integer.valueOf(i));
    }

    private boolean isPackagesInStageProtectList(ArrayList<String> arrayList) {
        kg8.b(TAG, 3, "isPackagesInStageProtectList, packageList = " + arrayList);
        try {
            Context context = this.mContext;
            Intrinsics.checkNotNullParameter(context, "context");
            Lazy lazy = LazyKt.lazy(new mie(context));
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullParameter(next, "packageName");
                ArrayList<String> stageProtectListFromPkg = ((OplusWhiteListManager) lazy.getValue()).getStageProtectListFromPkg(next, 0);
                kg8.b(TAG, 3, "isPackagesInStageProtectList, list = " + stageProtectListFromPkg);
                if (stageProtectListFromPkg != null && !stageProtectListFromPkg.isEmpty() && stageProtectListFromPkg.contains(next)) {
                    kg8.b(TAG, 3, "isPackagesInStageProtectList, return true, packageName = " + next);
                    return true;
                }
            }
        } catch (Exception e) {
            kg8.l(TAG, 3, "isPackagesInStageProtectList, error: ", e);
        }
        kg8.b(TAG, 3, "isPackagesInStageProtectList, return false");
        return false;
    }

    private boolean isScanAuthorized(String str) {
        bja bja = (bja) ((GalleryApplication) this.mContext).a(bja.class);
        if (bja == null) {
            return true;
        }
        Boolean A1 = bja.A1(str);
        yfa.b(bja);
        if (A1 != null) {
            return A1.booleanValue();
        }
        kg8.G(3, TAG, "isScanAuthorized, isPrivacyAuthorized == null,return false.");
        return false;
    }

    private Boolean isScanEnable(vm8 vm8) {
        if (!at8.e) {
            return Boolean.TRUE;
        }
        synchronized (this) {
            if (!an8.i(this.mContext, vm8.runTaskIsNeedCharging(), this.mCanScanWhenGalleryRunOnTop)) {
                kg8.G(3, TAG, "runScanTask, stop scanning because not allow start scan.");
                return Boolean.FALSE;
            } else if (!an8.k(this.mContext)) {
                kg8.G(3, TAG, "runScanTask, stop scanning because it has been scanning continuously for two hours without charging.");
                return Boolean.FALSE;
            } else {
                Boolean bool = Boolean.TRUE;
                if (bool.equals(an8.t(vm8.getLastScanTime())) && !this.mCanScanWhenGalleryRunOnTop) {
                    kg8.G(3, TAG, "runScanTask, stop scanning because last scanning has executed within one hour, we give up this scan to avoid endless loop!");
                    return Boolean.FALSE;
                } else if (!an8.r() || this.mCanScanWhenGalleryRunOnTop) {
                    return bool;
                } else {
                    kg8.G(3, TAG, "runScanTask, stop scanning because gallery app is in the foreground.");
                    this.mNeedRescan = true;
                    return Boolean.FALSE;
                }
            }
        }
    }

    private boolean isSupportMultiModal() {
        Context context = this.mContext;
        if (context instanceof GalleryApplication) {
            h7a h7a = (h7a) ((GalleryApplication) context).a(h7a.class);
            if (h7a != null) {
                Boolean l6 = h7a.l6("feature_is_support_multimodal", false);
                h7a.close();
                if (Boolean.TRUE.equals(l6)) {
                    kg8.b(TAG, 3, "isSupportMultiModal, is support");
                    return true;
                }
            }
            kg8.b(TAG, 3, "isSupportMultiModal, is not support");
        }
        return false;
    }

    private boolean isSupportOcrEmbedding() {
        Context context = this.mContext;
        if (context instanceof GalleryApplication) {
            h7a h7a = (h7a) ((GalleryApplication) context).a(h7a.class);
            if (h7a != null) {
                Boolean l6 = h7a.l6("feature_is_support_ocrembedding", false);
                h7a.close();
                if (Boolean.TRUE.equals(l6)) {
                    kg8.b(TAG, 3, "isSupportOcrEmbedding, is support");
                    return true;
                }
            }
            kg8.b(TAG, 3, "isSupportOcrEmbedding, is not support");
        }
        return false;
    }

    private boolean needKillGallery(long j, long j2) {
        StringBuilder a2 = gq.a("needKillGallery startNativeHeapSize:", j, ", endNativeHeapSize:");
        a2.append(j2);
        kg8.b(TAG, 3, a2.toString());
        if (nt.c() || j == 0 || j2 - j < 20971520) {
            return false;
        }
        return true;
    }

    private void notifyCollector(int i, int i2, Context context) {
        os8 os8 = this.mGalleryScanProgressCollector;
        if (os8 != null) {
            os8.b(i2, context, Integer.valueOf(i));
        }
    }

    private void runScanTask(vm8 vm8, int i, aej aej) {
        try {
            this.mScanType = vm8.getScanType();
            int i2 = aej.f1899a;
            kg8.b(TAG, 3, "runScanTask, start, triggerType=" + i + ", mScanType=" + this.mScanType + ", hex:" + Integer.toHexString(this.mScanType) + ", desc=" + vm8.getScanTypeDesc(this.mScanType) + ", configScanType=" + i2 + ", hex:" + Integer.toHexString(i2) + ", (mScanType & configScanType)=" + (this.mScanType & i2) + ", config=" + aej);
            int i3 = this.mScanType;
            if ((i3 & i2) != i3) {
                kg8.G(3, TAG, "runScanTask, current config no need run " + this.mScanType);
                sej.d(this.mContext, i, "WrongScannerType_" + vm8.getSceneName());
                notifyCollector(this.mScanType, 7, null);
                return;
            }
            int i4 = 1;
            if (!isScanEnable(vm8).booleanValue()) {
                kg8.G(3, TAG, "runScanTask isScanEnable = false");
                Context context = this.mContext;
                String str = "RunScannerDisable_" + vm8.getSceneName();
                long lastScanTime = vm8.getLastScanTime();
                int i5 = sej.f9878a;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(str, "scene");
                int c2 = an8.c();
                if (an8.p(context, false)) {
                    if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_START_LEVEL)) {
                        i4 = 4;
                    } else {
                        i4 = an8.f(0, c2, lastScanTime, context, true);
                    }
                }
                sej.c(context, str, i, i4);
                notifyCollector(vm8.getScanType(), -1, this.mContext);
                return;
            }
            if (this.mStartNativeHeapFreeSize == 0) {
                this.mStartNativeHeapFreeSize = Debug.getNativeHeapFreeSize();
            }
            long currentTimeMillis = System.currentTimeMillis();
            vm8.onScan(i, aej);
            if (vm8.isInterrupt()) {
                this.mNeedRescan = true;
            }
            kg8.b(TAG, 3, "runScanTask, end. cost time = " + (System.currentTimeMillis() - currentTimeMillis));
        } catch (Exception e) {
            sej.d(this.mContext, i, "RunScannerException_" + this.mScanType);
            kg8.l(TAG, 3, "runScanTask, e:" + e.getMessage(), null);
        }
    }

    private void sendScanMsg(int i, int i2) {
        if (this.mWorkHandler != null) {
            kg8.b(TAG, 3, cfi.a("sendScanMsg MSG_DATA_SCAN, triggerType:", i, ", scanType:", i2));
            this.mWorkHandler.removeMessages(1);
            Handler handler = this.mWorkHandler;
            handler.sendMessageDelayed(handler.obtainMessage(1, i, i2), 0);
        }
    }

    public void destroy() {
        Handler handler = this.mWorkHandler;
        if (handler != null) {
            handler.getLooper().quitSafely();
            this.mWorkHandler = null;
        }
    }

    public void doAllDataScan(int i) {
        StringBuilder a2 = be8.a("doAllDataScan, triggerType:", i, ", isScannerIdle:");
        a2.append(isScannerIdle());
        kg8.b(TAG, 3, a2.toString());
        if (isScannerIdle()) {
            mq.b("doAllDataScan, ALL_SCAN_TYPE, triggerType:", i, TAG, 3);
            sendScanMsg(i, vm8.ALL_SCAN_TYPE);
            return;
        }
        sej.d(this.mContext, i, SCENE_SCANNER_RUNNING);
        kg8.G(3, TAG, "doAllDataScan, scanner is not idle, triggerType:" + i + ", mScanType:" + this.mScanType);
    }

    public void doFaceDataScan(int i) {
        mq.b("doFaceDataScan, FACE_SCAN, triggerType:", i, TAG, 3);
        sendScanMsg(i, 2);
    }

    public void doFaceScan(int i, aej aej) {
        interruptScan(0);
        synchronized (this) {
            if (isAllowForegroundTrigger(i)) {
                this.mGalleryScanProgressCollector = new os8(Set.of(CollectorScanType.FACE, CollectorScanType.HD_FACE));
                this.mCanScanWhenGalleryRunOnTop = true;
                this.mScanConfig = aej;
            }
        }
        ij8.b(be8.a("doDataScan , triggerType:", i, " , scanConfigType = "), aej.f1899a, TAG, 3);
        sendScanMsg(i, aej.f1899a);
    }

    public int getScanProgress() {
        return this.mScanProgress;
    }

    public void interruptScan(int i) {
        synchronized (this) {
            if (!this.mCanScanWhenGalleryRunOnTop || 6 != i) {
                this.mScanType = -1;
                kg8.b(TAG, 3, "interruptScan reason:" + i);
                ArrayList<vm8> arrayList = this.mScanners;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<vm8> it = this.mScanners.iterator();
                    while (it.hasNext()) {
                        it.next().onInterrupt(i);
                    }
                    this.mNeedRescan = true;
                }
                return;
            }
            kg8.G(3, TAG, "interruptScan: not allow to interrupt when screen on, mCanScanWhenGalleryRunOnTop is true.");
        }
    }

    public boolean isScannerIdle() {
        if (this.mScanType == -1) {
            return true;
        }
        return false;
    }

    public void updateScanProgress(int i) {
        this.mScanProgress = i;
    }
}
