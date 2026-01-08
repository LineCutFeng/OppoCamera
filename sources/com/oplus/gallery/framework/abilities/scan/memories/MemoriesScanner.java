package com.oplus.gallery.framework.abilities.scan.memories;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.aej;
import com.oplus.aiunit.vision.an8;
import com.oplus.aiunit.vision.at8;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.ga5;
import com.oplus.aiunit.vision.j35;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ovc;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.sej;
import com.oplus.aiunit.vision.svc;
import com.oplus.aiunit.vision.tjb;
import com.oplus.aiunit.vision.u6j;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.v3d;
import com.oplus.aiunit.vision.vej;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.vm8;
import com.oplus.aiunit.vision.yfa;
import com.oplus.aiunit.vision.zhb;
import com.oplus.aiunit.vision.zn4;
import com.oplus.gallery.business_lib.api.IVideoEditorDM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class MemoriesScanner extends vm8 {
    private static final String CURRENT_SCAN_MEMORIES = "current_scan_memories";
    private static final int MEMORIES_SCAN_ALL = 1;
    private static final String MEMORIES_SCAN_COUNT = "memories_scan_count";
    private static final int MEMORIES_SCAN_SINGLE = 2;
    private static final String SCENE_NAME = "MemoriesScanner";
    private static final String SCENE_SCANNER_INVALID_TYPE = "MemoriesScanner_InvalidType";
    private static final String SCENE_SCANNER_NETWORK_DISCONNECT = "MemoriesScanner_NetworkDisconnect";
    private static final String TAG = "GalleryScan.MemoriesScanner";
    private Memories mCurrentScanMemories;
    private int mMemoriesScanCountNotInCharging = 0;
    private int mMemoriesScanCount = 0;

    public MemoriesScanner(Context context) {
        super(context);
    }

    private boolean addScanCountIfNoCharging() {
        this.mMemoriesScanCount++;
        if (qz1.c(false)) {
            return true;
        }
        an8.v(this.mContext);
        int c = zn4.c(this.mContext, "memories_scan_count_24h", 0) + 1;
        this.mMemoriesScanCountNotInCharging = c;
        zn4.f(this.mContext, "memories_scan_count_24h", c);
        return false;
    }

    private boolean isLowPowerConsumptionStopScan() {
        Throwable th;
        Cursor cursor;
        Exception e;
        if (!isCloudAllowLowConsumptionScan()) {
            kg8.b(TAG, 3, "inLowPowerConsumptionScan cloud disable");
            return false;
        } else if (qz1.c(false)) {
            kg8.b(TAG, 3, "inLowPowerConsumptionScan battery charging");
            return false;
        } else {
            Cursor cursor2 = null;
            try {
                try {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 3;
                    aVar.f = new String[]{"type", "taken"};
                    aVar.m = new e93();
                    cursor = (Cursor) j35.b.c(aVar.b());
                    if (cursor != null) {
                        try {
                            if (cursor.getCount() > 0) {
                                kg8.d("MemoriesProviderHelper", "hasMemoriesCreated count =" + cursor.getCount());
                                yfa.a(cursor);
                                return true;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            cursor2 = cursor;
                            kg8.I("MemoriesProviderHelper", "hasMemoriesCreated exception:" + e);
                            yfa.a(cursor2);
                            kg8.d("MemoriesProviderHelper", "no memories data");
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            yfa.a(cursor);
                            throw th;
                        }
                    }
                    yfa.a(cursor);
                } catch (Exception e3) {
                    e = e3;
                }
                kg8.d("MemoriesProviderHelper", "no memories data");
                return false;
            } catch (Throwable th3) {
                th = th3;
                cursor = cursor2;
            }
        }
    }

    private void recodeScanInfoIfNeed() {
        if (at8.i) {
            int c = zn4.c(this.mContext, "memories_scan_count_all", 0) + 1;
            zn4.f(this.mContext, "memories_scan_count_all", c);
            at8.b(this.mContext, TAG, (long) this.mMemoriesScanCountNotInCharging, (long) c);
        }
    }

    private void setLastMemoriesCreatedGroupType(int i) {
        Context context = this.mContext;
        boolean z = svc.f10098a;
        r8j.j(context, null, "pref_last_memories_created_group_type_key", i);
    }

    private void setLastMemoriesCreatedTime() {
        Context context = this.mContext;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = svc.f10098a;
        r8j.k(context, null, "pref_last_memories_created_time_key", currentTimeMillis);
    }

    private void trackMemoriesScan(v3d v3d, boolean z) {
        int reasonType = getReasonType(false, this.mMemoriesScanCountNotInCharging, 10);
        long endNativeHeapSize = getEndNativeHeapSize(v3d);
        HashMap hashMap = new HashMap();
        synchronized (this) {
            Memories memories = this.mCurrentScanMemories;
            if (memories != null) {
                hashMap.put(CURRENT_SCAN_MEMORIES, memories.getMemoriesName());
            }
        }
        hashMap.put(MEMORIES_SCAN_COUNT, String.valueOf(this.mMemoriesScanCount));
        hashMap.put("is_monitor", String.valueOf(z));
        vej generateScanTrackItem = generateScanTrackItem(SCENE_NAME, endNativeHeapSize, reasonType, hashMap);
        kg8.b(TAG, 3, "trackMemoriesScan, recordItem = " + generateScanTrackItem.toString());
        sej.b(generateScanTrackItem);
    }

    private void trackStopMemoriesScan(int i) {
        markConditionsOnStartScan();
        vej generateScanTrackItem = generateScanTrackItem(SCENE_NAME, getEndNativeHeapSize(null), i, null);
        kg8.b(TAG, 3, "trackStopMemoriesScan, recordItem = " + generateScanTrackItem.toString());
        sej.b(generateScanTrackItem);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public int getScanType() {
        return 64;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public String getSceneName() {
        return SCENE_NAME;
    }

    @Override // com.oplus.aiunit.vision.vm8
    public void onInterrupt(int i) {
        super.onInterrupt(i);
        kg8.G(3, TAG, "onInterrupt");
        synchronized (this) {
            Memories memories = this.mCurrentScanMemories;
            if (memories != null) {
                memories.interrupt();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vm8, com.oplus.aiunit.vision.rda
    public void onMonitorRecord(@NonNull v3d v3d, boolean z) {
        super.onMonitorRecord(v3d, z);
        markConditionsOnStartScan();
        kg8.b(TAG, 3, "onMonitorRecord, event = " + v3d + ", reachThreshold = " + z);
        trackMemoriesScan(v3d, true);
    }

    @Override // com.oplus.aiunit.vision.vm8
    public void onScan(int i, aej aej) {
        char c;
        boolean z;
        int i2;
        Memories next;
        kg8.G(3, TAG, "onScan, start memory scan triggerType =" + i);
        super.onScan(i, aej);
        if (!vid.d()) {
            sej.d(this.mContext, i, SCENE_SCANNER_NETWORK_DISCONNECT);
        } else if (isLowPowerConsumptionStopScan()) {
            trackStopMemoriesScan(8);
            kg8.b(TAG, 3, "onScan, run in low power consumption mode, no need to scan");
        } else {
            Context context = this.mContext;
            boolean z2 = svc.f10098a;
            long e = r8j.e(context, null, "pref_last_memories_created_time_key", -1);
            int i3 = -1;
            if (e == -1) {
                c = 1;
            } else if (ovc.b(e, System.currentTimeMillis()) > 0) {
                c = 2;
            } else {
                c = 65535;
            }
            if (c == 65535) {
                kg8.b(TAG, 3, "onScan, less than two days ,return lastMemoriesCreatedTime =" + uam.j(e));
                sej.d(this.mContext, i, SCENE_SCANNER_INVALID_TYPE);
                return;
            }
            if (c == 1) {
                z = true;
            } else {
                z = false;
            }
            this.mIsFirstScan = z;
            ArrayList<Memories> allMemories = MemoriesFactory.INSTANCE.getAllMemories();
            markConditionsOnStartScan();
            boolean c2 = qz1.c(false);
            this.mMemoriesScanCountNotInCharging = zn4.c(this.mContext, "memories_scan_count_24h", 0);
            if (allMemories == null || allMemories.isEmpty()) {
                i2 = 0;
            } else {
                if (!zhb.g) {
                    kg8.b(TAG, 3, "onScan, label dictionary is not loaded, firstly load it!");
                    tjb.f().j(this.mContext, false);
                }
                Iterator<Memories> it = allMemories.iterator();
                i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    next = it.next();
                    if (isCancel() || isInterrupt() || !an8.m(this.mMemoriesScanCountNotInCharging, 10) || !an8.h(this.mContext, false, this.mCanScanWhenGalleryRunOnTop)) {
                        break;
                    } else if (i3 == next.getMemoriesGroupType()) {
                        kg8.b(TAG, 3, "onScan, same group type ,continue memory =" + next);
                    } else {
                        synchronized (this) {
                            this.mCurrentScanMemories = next;
                        }
                        if (next.doScan(i)) {
                            kg8.b(TAG, 3, "onScan, create memories success  =" + next);
                            i3 = next.getMemoriesGroupType();
                            i2++;
                            setLastMemoriesCreatedTime();
                            setLastMemoriesCreatedGroupType(next.getMemoriesGroupType());
                            if (addScanCountIfNoCharging() || c2) {
                                c2 = true;
                            } else {
                                c2 = false;
                            }
                            recodeScanInfoIfNeed();
                            if (!this.mIsFirstScan) {
                                synchronized (this) {
                                    this.mCurrentScanMemories = null;
                                }
                                break;
                            }
                        } else {
                            kg8.b(TAG, 3, "onScan, no memeries: " + next);
                        }
                        synchronized (this) {
                            this.mCurrentScanMemories = null;
                        }
                    }
                }
                kg8.b(TAG, 3, "onScan, not ready to continue so break " + next);
            }
            trackMemoriesScan(null, false);
            if (i2 <= 0) {
                kg8.b(TAG, 3, "onScan: createMemorySize is 0");
            }
            updateLastScanTime();
            kg8.w(TAG, 3, "onScan start auto download in Wifi");
            ((IVideoEditorDM) u6j.b.b(IVideoEditorDM.class, ga5.f4494a)).a();
            kg8.w(TAG, 3, "onScan, memory scan end");
        }
    }

    @Override // com.oplus.aiunit.vision.vm8
    public boolean runTaskIsNeedCharging() {
        return false;
    }
}
