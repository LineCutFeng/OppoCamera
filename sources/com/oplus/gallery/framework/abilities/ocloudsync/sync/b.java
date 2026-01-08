package com.oplus.gallery.framework.abilities.ocloudsync.sync;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.bu8;
import com.oplus.aiunit.vision.cg3;
import com.oplus.aiunit.vision.cu8;
import com.oplus.aiunit.vision.fu8;
import com.oplus.aiunit.vision.g2l;
import com.oplus.aiunit.vision.gu8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lnl;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.rml;
import com.oplus.aiunit.vision.tr3;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.cloudkitlib.util.CloudDebugUtil;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.framework.abilities.basecloudability.base.EnvConfig;
import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionManager.kt */
/* loaded from: classes9.dex */
public final class b extends BaseConditionManager {
    public static final EnvConfig x;
    public final Context w;

    static {
        EnvConfig envConfig;
        h.z.getClass();
        if (h.B) {
            envConfig = EnvConfig.PROCESS_TEST;
        } else {
            envConfig = EnvConfig.RELEASE;
        }
        x = envConfig;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = context;
    }

    @Override // com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager
    public final BaseConditionManager.a e() {
        Context context = this.w;
        if (!tr3.c(context) || !tr3.b(context)) {
            return new BaseConditionManager.a(BaseConditionManager.TemperatureLimitPriority.HIGH, true);
        }
        return super.e();
    }

    @Override // com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager
    @WorkerThread
    public final void f(boolean z) {
        if (z) {
            kg8.e("ConditionManager", "handleSpeedLimit setIOSpeedLimiter", null);
            a.a().setIOSpeedLimiter(0.5d, 250.0d, 100.0d);
            return;
        }
        kg8.e("ConditionManager", "handleSpeedLimit cancelIOSpeedLimiter", null);
        a.a().cancelIOSpeedLimiter();
    }

    @Override // com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager
    @WorkerThread
    public final void i() {
        kg8.e("ConditionManager", "[onStateChange] mobileDataEnable: " + this.e + "  wifiDataEnable: " + this.f + " powerSaveEnable: " + this.g + " lowBattery: " + this.h + " littleLowBatteryNotCharging: " + this.i + " temperatureState: " + this.k + "  externalAppForegroundLimitSpeed: " + this.c + " externalAppForegroundStopSync: " + this.d, null);
        h.z.getClass();
        h a2 = h.c.a();
        int i = -1;
        for (Pair pair : CollectionsKt.listOfNotNull((Object[]) new Pair[]{a2.f14205a, a2.b, a2.c})) {
            if (((lnl) pair.getSecond()).c != 0) {
                if (i == -1) {
                    i = ((Number) pair.getFirst()).intValue();
                } else {
                    i |= ((Number) pair.getFirst()).intValue();
                }
            }
        }
        if (i != -1) {
            kg8.c("GallerySyncManager", 3, bu8.INSTANCE);
            a2.l(i);
        } else {
            kg8.c("GallerySyncManager", 3, cu8.INSTANCE);
        }
        kg8.c("GallerySyncManager", 3, fu8.INSTANCE);
        if (a2.s != -1) {
            lnl a3 = a2.w.a(a2.s);
            kg8.c("GallerySyncManager", 3, new gu8(a3));
            if (!a3.b) {
                Iterator<T> it = a2.p.iterator();
                while (it.hasNext()) {
                    ((com.oplus.cloudkitlib.metadata.a) it.next()).z(Integer.valueOf(a3.c));
                }
            }
        }
        FileTransferTaskManager fileTransferTaskManager = a2.t;
        if (fileTransferTaskManager.f13272a == EnvConfig.PROCESS_TEST) {
            kg8.b("FileTransferTaskManager", 3, "[stopTransferIfNeed]");
        }
        synchronized (fileTransferTaskManager.k) {
            for (Map.Entry entry : fileTransferTaskManager.e.entrySet()) {
                FileTransferTaskManager.d dVar = (FileTransferTaskManager.d) entry.getValue();
                lnl a4 = fileTransferTaskManager.c.a(dVar.e);
                if (!a4.b) {
                    if (fileTransferTaskManager.f13272a == EnvConfig.PROCESS_TEST) {
                        kg8.b("FileTransferTaskManager", 3, "[stopTransferIfNeed] stopTransferFile  " + que.b.a(dVar.b.getFilePath()) + ' ');
                    }
                    fileTransferTaskManager.l(dVar, cg3.a(dVar.b), 2, a4.c);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final lnl m(int i) {
        boolean z;
        lnl n = n(i);
        if (!n.b) {
            return n;
        }
        if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, rml.f9538a)) {
            kg8.K("ConditionManager", "checkAllowToSyncFile, isStorageEnough=false", null);
            return new lnl(false, 1004);
        } else if (g2l.d(i, 1024) || !h()) {
            Boolean bool = this.d;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                kg8.K("ConditionManager", "checkAllowToSyncFile, thirdAppFrontFullScreenAndInteractive=true", null);
                return new lnl(false, 111);
            } else if (g2l.d(i, 16) || (!this.g && !CloudDebugUtil.d(x, 104))) {
                if (!g2l.d(i, 4)) {
                    if (!Intrinsics.areEqual(this.h, bool2)) {
                        EnvConfig envConfig = x;
                        if (!CloudDebugUtil.d(envConfig, 105)) {
                            if (Intrinsics.areEqual(this.i, bool2) || CloudDebugUtil.d(envConfig, 106)) {
                                kg8.K("ConditionManager", "checkAllowToSyncFile, littleLowBatteryNotCharging=true", null);
                                return new lnl(false, 106);
                            }
                        }
                    }
                    kg8.K("ConditionManager", "checkAllowToSyncFile, lowBattery=true", null);
                    return new lnl(false, 105);
                }
                boolean z2 = true;
                if (!g2l.d(i, 2)) {
                    BaseConditionManager.TemperatureState temperatureState = this.k;
                    if (temperatureState == null || temperatureState.getAllow()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int i2 = 107;
                    if (z || CloudDebugUtil.d(x, 107)) {
                        kg8.K("ConditionManager", "checkAllowToSyncFile, isTemperatureAllowRun=false", null);
                        BaseConditionManager.TemperatureState temperatureState2 = this.k;
                        if (temperatureState2 == null || !temperatureState2.getShowTipsWhenNotAllow()) {
                            z2 = false;
                        }
                        if (!z2) {
                            i2 = 114;
                        }
                        return new lnl(false, i2);
                    }
                }
                return new lnl(true, 0);
            } else {
                kg8.K("ConditionManager", "checkAllowToSyncFile, isPowerSaveMode=true", null);
                return new lnl(false, 104);
            }
        } else {
            kg8.K("ConditionManager", "checkAllowToSyncFile, isInDisallowSyncScene=true", null);
            return new lnl(false, 113);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0054  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.lnl n(int r8) {
        /*
        // Method dump skipped, instructions count: 272
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.ocloudsync.sync.b.n(int):com.oplus.aiunit.vision.lnl");
    }
}
