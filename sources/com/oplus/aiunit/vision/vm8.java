package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Debug;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.j2l;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.foundation.taskscheduling.monitor.MonitorEventName;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.abilities.scan.manager.CollectorScanType;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: GalleryScan.java */
/* loaded from: classes9.dex */
public abstract class vm8 implements rda {
    public static final int ALL_SCAN_TYPE = 268433406;
    protected static final int AUTO_CROP_SCAN = 16;
    protected static final int CAPTION_SCAN = 67108864;
    protected static final int CLOUD_SYNC_SLIMMING_SCAN = 131072;
    private static final String DESC_AUTO_CROP_SCAN = "AUTO_CROP_SCAN";
    private static final String DESC_CAPTION_SCAN = "CAPTION_SCAN";
    private static final String DESC_CLOUD_SYNC_SLIMMING_SCAN = "CLOUD_SYNC_SLIMMING_SCAN";
    private static final String DESC_DMP_SYNC_SCAN = "DMP_SYNC_SCAN";
    private static final String DESC_DOCUMENT_SCAN = "DOCUMENT_SCAN";
    private static final String DESC_EDIT_INFO_SCAN = "EDIT_INFO_SCAN";
    private static final String DESC_FACE_SCAN = "FACE_SCAN";
    private static final String DESC_FLAW_SCANNER = "FLAW_SCANNER";
    private static final String DESC_HD_FACE_SCAN = "HD_FACE_SCAN";
    private static final String DESC_HEALTH_SCAN = "HEALTH_SCAN";
    private static final String DESC_HIGHLIGHT_SCAN = "HIGHLIGHT_SCAN";
    private static final String DESC_INVALID = "INVALID";
    private static final String DESC_LABEL_SCAN = "LABEL_SCAN";
    private static final String DESC_MEDIA_SCAN = "MEDIA_SCAN";
    private static final String DESC_MEMORIES_SCAN = "MEMORIES_SCAN";
    private static final String DESC_MODEL_DOWNLOAD_SCAN = "MODEL_DOWNLOAD_SCAN";
    private static final String DESC_MULTI_MODAL_SCAN = "MULTI_MODAL_SCAN";
    private static final String DESC_OCR_EMBEDDING_SCAN = "OCR_EMBEDDING_SCAN ";
    private static final String DESC_OCR_SCAN = "OCR_SCAN ";
    private static final String DESC_O_CLOUD_SYNC_SCAN = "O_CLOUD_SYNC_SCAN";
    private static final String DESC_PET_SCAN = "PET_SCAN";
    private static final String DESC_POI_SCAN = "POI_SCAN ";
    private static final String DESC_SENIOR_SELECT_SCAN = "SENIOR_SELECT_SCAN";
    private static final String DESC_STUDY_SCAN = "STUDY_SCAN";
    private static final String DESC_TRAVEL_COVER_SCAN = "TRAVEL_COVER_SCANNER";
    private static final String DESC_TRAVEL_SCAN = "TRAVEL_SCAN";
    private static final String DESC_XQIP_CACHE_SCAN = "XQIP_CACHE_SCAN";
    protected static final int DMP_SYNC_SCAN = 4096;
    @Deprecated
    protected static final int DOCUMENT_SCAN = 2048;
    protected static final int EDIT_INFO_SCAN = 65536;
    public static final int FACE_AND_HD_FACE_SCAN_TYPE = 524290;
    protected static final int FACE_SCAN = 2;
    protected static final int FLAW_SCANNER = 32768;
    protected static final int HD_FACE_SCAN = 524288;
    protected static final int HEALTH_SCAN = 134217728;
    protected static final int HIGHLIGHT_SCAN = 512;
    protected static final int INVALID = -1;
    protected static final String IS_MONITOR = "is_monitor";
    private static final long KILL_PROCESS_DELAY = 30000;
    protected static final int LABEL_SCAN = 4;
    protected static final int MEDIA_SCAN = 128;
    protected static final int MEMORIES_SCAN = 64;
    protected static final int MODEL_DOWNLOAD_SCAN = 256;
    protected static final int MULTIPLE_3 = 3;
    protected static final int MULTI_MODAL_SCAN = 1024;
    protected static final int OCR_EMBEDDING_SCAN = 262144;
    protected static final int OCR_SCAN = 32;
    protected static final int O_CLOUD_SYNC_SCAN = 8192;
    protected static final int PERSON_PET_GROUP_SCAN = 8388608;
    protected static final int PET_SCAN = 4194304;
    protected static final int POI_SCAN = 1048576;
    private static final String PREF_LAST_SCAN_TIME_KEY_SUFFIX = "_last_scan_time_key";
    private static final String PREF_PREFIX = "pref_scan_type_";
    private static final String PREF_SCAN_COUNT_24h_KEY_SUFFIX = "_scan_count_24h";
    protected static final String SCAN_FORMAT_COUNT = "scan_format_count";
    protected static final int SCAN_WENT_WELL_COST_TIME = 3600000;
    protected static final int SENIOR_SELECT_SCAN = 8;
    protected static final int SLEEP_TIME_EACH_BACH = 5000;
    protected static final int STUDY_SCAN = 16777216;
    private static final String TAG = "GalleryScan";
    protected static final int TRAVEL_COVER_SCANNER = 33554432;
    protected static final int TRAVEL_SCAN = 2097152;
    private static final int VIDEO_MAX_TIME = 600;
    private static final int VIDEO_MIN_TIME = 2;
    protected static final int XQIP_CACHE_SCAN = 16384;
    protected int mAllCount;
    protected Context mContext;
    protected os8 mGalleryScanProgressCollector;
    private boolean mIsCancel;
    protected boolean mIsFirstScan;
    protected int mNewCount;
    protected int mRemainedNewCount;
    protected aej mScanConfig;
    protected int mScanTriggerType;
    protected float mStartScanBattery;
    protected float mStartScanTemperature;
    protected int mUpdateCount;
    protected Map<String, Integer> mScanFormatCount = new HashMap();
    protected long mStartScanTime = -1;
    protected long mStartNativeHeapSize = -1;
    protected int mScanImageCount = 0;
    protected int mScanVideoCount = 0;
    protected boolean mCanScanWhenGalleryRunOnTop = false;
    protected int mScanCountNotInCharging = 0;
    private int mInterruptReason = 0;
    protected long mStartTime = System.currentTimeMillis();

    public vm8(Context context) {
        this.mContext = context;
    }

    public static String getScanTypeDesc(int i) {
        switch (i) {
            case 2:
                return DESC_FACE_SCAN;
            case 4:
                return DESC_LABEL_SCAN;
            case 8:
                return DESC_SENIOR_SELECT_SCAN;
            case 16:
                return DESC_AUTO_CROP_SCAN;
            case 32:
                return DESC_OCR_SCAN;
            case 64:
                return DESC_MEMORIES_SCAN;
            case 128:
                return DESC_MEDIA_SCAN;
            case 256:
                return DESC_MODEL_DOWNLOAD_SCAN;
            case 512:
                return DESC_HIGHLIGHT_SCAN;
            case 1024:
                return DESC_MULTI_MODAL_SCAN;
            case 2048:
                return DESC_DOCUMENT_SCAN;
            case 4096:
                return DESC_DMP_SYNC_SCAN;
            case 8192:
                return DESC_O_CLOUD_SYNC_SCAN;
            case 16384:
                return DESC_XQIP_CACHE_SCAN;
            case 32768:
                return DESC_FLAW_SCANNER;
            case 65536:
                return DESC_EDIT_INFO_SCAN;
            case 131072:
                return DESC_CLOUD_SYNC_SLIMMING_SCAN;
            case 262144:
                return DESC_OCR_EMBEDDING_SCAN;
            case 524288:
                return DESC_HD_FACE_SCAN;
            case 1048576:
                return DESC_POI_SCAN;
            case 2097152:
                return DESC_TRAVEL_SCAN;
            case 4194304:
                return DESC_PET_SCAN;
            case 16777216:
                return DESC_STUDY_SCAN;
            case 33554432:
                return DESC_TRAVEL_COVER_SCAN;
            case 67108864:
                return DESC_CAPTION_SCAN;
            case 134217728:
                return DESC_HEALTH_SCAN;
            default:
                return DESC_INVALID;
        }
    }

    private boolean isMemoryEvent(v3d v3d) {
        if (v3d != null) {
            return MonitorEventName.MEMORY.equals(v3d.f11086a);
        }
        return false;
    }

    public void addScanCountIfNoCharging(String str, int i) {
        if (!qz1.c(false)) {
            int i2 = this.mScanCountNotInCharging + i;
            this.mScanCountNotInCharging = i2;
            zn4.f(this.mContext, str, i2);
            an8.v(this.mContext);
        }
    }

    public void bindSmallCore() {
        if (at8.e && !an8.q()) {
            ovd.d().a();
        }
    }

    public void calculateScanFormatCount(qlc qlc) {
        int i;
        Integer num = this.mScanFormatCount.get(qlc.H());
        if (num == null) {
            i = 0;
        } else {
            i = num.intValue();
        }
        this.mScanFormatCount.put(qlc.H(), Integer.valueOf(Integer.valueOf(i).intValue() + 1));
    }

    public void completedScan(int i) {
        CollectorScanType a2;
        os8 os8 = this.mGalleryScanProgressCollector;
        if (os8 != null && this.mCanScanWhenGalleryRunOnTop && (a2 = os8.a(i)) != null) {
            LinkedHashMap linkedHashMap = os8.f8202a;
            qej qej = (qej) linkedHashMap.get(a2);
            if (qej != null) {
                boolean z = true;
                qej.c = true;
                kg8.c("GalleryScan.GalleryScanProgressCollector", 3, new ms8(a2));
                Collection values = linkedHashMap.values();
                if (!(values instanceof Collection) || !values.isEmpty()) {
                    Iterator it = values.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((qej) it.next()).c) {
                                z = false;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
                if (z) {
                    kg8.c("GalleryScan.GalleryScanProgressCollector", 3, js8.INSTANCE);
                    ((IScanDM) os8.b.getValue()).S(-1);
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    context.sendBroadcast(new Intent("com.oplus.gallery.photoeditor.background_scan_success_action"));
                }
            }
        }
    }

    public vej generateScanTrackItem(String str, long j, int i, Map<String, String> map) {
        return new vej(str, this.mStartScanTime, System.currentTimeMillis(), this.mStartScanBattery, qz1.a(this.mContext), this.mIsFirstScan, this.mScanTriggerType, this.mScanImageCount, this.mScanVideoCount, this.mStartScanTemperature, uul.a(), this.mStartNativeHeapSize, j, i, qz1.c(false), an8.q(), map);
    }

    public long getEndNativeHeapSize(v3d v3d) {
        if (isMemoryEvent(v3d)) {
            return ((Long) v3d.b).longValue();
        }
        return Debug.getNativeHeapSize();
    }

    public long getLastScanTime() {
        Context context = this.mContext;
        String spKeyOfLastScanTime = getSpKeyOfLastScanTime();
        int i = at8.f2072a;
        return r8j.e(context, null, spKeyOfLastScanTime, -1);
    }

    public int getReasonType(boolean z, int i, int i2) {
        if (isInterrupt()) {
            return this.mInterruptReason;
        }
        Context context = this.mContext;
        if (!an8.n(context, z)) {
            return 1;
        }
        if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_LEVEL)) {
            return 4;
        }
        return an8.f(i, i2, -1, context, false);
    }

    public abstract int getScanType();

    public abstract String getSceneName();

    @VisibleForTesting
    public String getSpKeyOfLastScanTime() {
        return PREF_PREFIX + getScanType() + PREF_LAST_SCAN_TIME_KEY_SUFFIX;
    }

    public Bitmap getThumbnail(qlc qlc) {
        return getThumbnail(qlc, false);
    }

    public boolean isAllowContinueScan(int i, int i2, boolean z) {
        return !isCancel() && !isInterrupt() && an8.m(i, i2) && an8.m(this.mScanImageCount, this.mScanConfig.b) && an8.m(this.mScanVideoCount, this.mScanConfig.c) && an8.h(this.mContext, z, this.mCanScanWhenGalleryRunOnTop);
    }

    public boolean isCancel() {
        return this.mIsCancel;
    }

    public boolean isCloudAllowLowConsumptionScan() {
        po3.f8587a.getClass();
        Object b = po3.b("module_photo_scan", "boolean_low_power_consumption_enable", "1", "group_public");
        kg8.e(TAG, "isCloudAllowLowConsumptionScan " + b, null);
        if (b == null || !((Boolean) b).booleanValue()) {
            return false;
        }
        return true;
    }

    public boolean isInterrupt() {
        if (this.mInterruptReason != 0) {
            return true;
        }
        return false;
    }

    public boolean isScanWentWell() {
        return true;
    }

    public boolean isVideoAllowScan(lxb lxb) {
        if (!an8.h(this.mContext, true, this.mCanScanWhenGalleryRunOnTop) || !isVideoDurationSupportScan(lxb) || this.mCanScanWhenGalleryRunOnTop) {
            return false;
        }
        return true;
    }

    public boolean isVideoDurationSupportScan(lxb lxb) {
        int i = lxb.u;
        if (i < 2 || i > 600) {
            return false;
        }
        return true;
    }

    public void markConditionsOnStartScan() {
        this.mStartScanTime = System.currentTimeMillis();
        this.mStartScanBattery = qz1.a(this.mContext);
        this.mStartScanTemperature = uul.a();
        this.mStartNativeHeapSize = Debug.getNativeHeapSize();
    }

    public void onCancel() {
        this.mIsCancel = true;
    }

    public void onInterrupt(int i) {
        this.mInterruptReason = i;
    }

    public void onInterruptScan(int i, int i2) {
        os8 os8 = this.mGalleryScanProgressCollector;
        if (os8 != null && this.mCanScanWhenGalleryRunOnTop) {
            os8.b(i2, this.mContext, Integer.valueOf(i));
        }
    }

    @Override // com.oplus.aiunit.vision.rda
    public void onMonitorRecord(@NonNull v3d v3d, boolean z) {
        if (z) {
            Context context = this.mContext;
            float f = an8.c;
            Intrinsics.checkNotNullParameter(context, "context");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new bn8(30000, context, null), 3, null);
        }
    }

    public void onScan(int i, aej aej) {
        this.mScanTriggerType = i;
        this.mScanConfig = aej;
        this.mScanVideoCount = 0;
        this.mScanImageCount = 0;
        bindSmallCore();
    }

    public void readScanCountNotInCharging(String str) {
        this.mScanCountNotInCharging = zn4.c(this.mContext, str, 0);
    }

    public abstract boolean runTaskIsNeedCharging();

    public void sleep(int i) {
        try {
            Thread.sleep((long) i);
        } catch (InterruptedException e) {
            kg8.o(TAG, "sleep", e);
        }
    }

    public void updateLastScanTime() {
        if (!isInterrupt() && this.mScanConfig.d) {
            Context context = this.mContext;
            String spKeyOfLastScanTime = getSpKeyOfLastScanTime();
            long currentTimeMillis = System.currentTimeMillis();
            int i = at8.f2072a;
            r8j.k(context, null, spKeyOfLastScanTime, currentTimeMillis);
        }
    }

    public void updateProgress(int i) {
        float f;
        if (this.mGalleryScanProgressCollector != null && this.mCanScanWhenGalleryRunOnTop) {
            int min = Math.min(this.mAllCount, this.mScanConfig.b);
            int min2 = Math.min(this.mScanImageCount, min);
            if (!isInterrupt()) {
                os8 os8 = this.mGalleryScanProgressCollector;
                os8.getClass();
                CollectorScanType a2 = os8.a(i);
                if (a2 != null) {
                    LinkedHashMap linkedHashMap = os8.f8202a;
                    qej qej = (qej) linkedHashMap.get(a2);
                    if (qej != null) {
                        qej.f8958a = min;
                        qej.b = min2;
                        kg8.c("GalleryScan.GalleryScanProgressCollector", 3, new ps8(min, min2, a2));
                        float f2 = 0.0f;
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            CollectorScanType collectorScanType = (CollectorScanType) entry.getKey();
                            qej qej2 = (qej) entry.getValue();
                            int i2 = qej2.f8958a;
                            int i3 = qej2.b;
                            if (i2 > 0) {
                                f = ((float) i3) / ((float) i2);
                            } else {
                                f = 0.0f;
                            }
                            f2 += collectorScanType.getWeight() * f;
                        }
                        int roundToInt = MathKt.roundToInt(f2 * ((float) 100));
                        kg8.c("GalleryScan.GalleryScanProgressCollector", 3, new ks8(roundToInt));
                        Intent intent = new Intent("com.oplus.gallery.photoeditor.background_scan_loading_action");
                        intent.putExtra("scan_progress", roundToInt);
                        ((IScanDM) os8.b.getValue()).S(roundToInt);
                        Context context = zt4.f13129a;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context = null;
                        }
                        context.sendBroadcast(intent);
                    }
                }
            }
        }
    }

    public Bitmap getThumbnail(qlc qlc, boolean z) {
        sy4 sy4;
        dka dka = (dka) ((GalleryApplication) this.mContext.getApplicationContext()).a(dka.class);
        sxi b = txi.b(qlc);
        int b2 = z ? m6m.b() : 1;
        if (z) {
            sy4 = tjd.f10378a;
        } else {
            sy4 = j93.f5809a;
        }
        rxi rxi = new rxi(b2, -1, -1, sy4, yu2.f.b, j2l.c.b);
        if (!(dka == null || b == null)) {
            try {
                pxa<Bitmap> I = dka.I(b, rxi, null, null);
                if (I != null) {
                    return I.f8733a;
                }
            } finally {
                dka.close();
            }
        }
        return null;
    }

    public boolean isAllowContinueScan(int i) {
        return isAllowContinueScan(this.mScanCountNotInCharging, i);
    }

    public boolean isAllowContinueScan(int i, int i2) {
        return isAllowContinueScan(i, i2, false);
    }
}
