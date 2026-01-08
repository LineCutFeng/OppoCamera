package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.AreaHost;
import com.heytap.nearx.cloudconfig.api.IConfigStateListener;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem;
import com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse;
import com.heytap.nearx.cloudconfig.bean.UpdateConfigItem;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.heytap.nearx.cloudconfig.observable.Scheduler;
import com.heytap.nearx.cloudconfig.retry.IRetryPolicy;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j0c;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.p6a;
import com.oplus.aiunit.vision.vdo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.index.IndexProtocol;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConfigsUpdateLogic.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00108\u001a\u000207\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010A\u001a\u00020@\u0012\u0006\u0010D\u001a\u00020C\u0012\u0006\u0010G\u001a\u00020F\u0012\u0006\u0010I\u001a\u00020\u0002\u0012\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bN\u0010OJ\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J&\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0002J&\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0002J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\rH\u0002J!\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u0018\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J\u0016\u0010\u001d\u001a\u00020\u000b*\u00020\u00012\b\b\u0002\u0010\u001c\u001a\u00020\u0002H\u0002J\u001e\u0010!\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002J$\u0010#\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007J\u001e\u0010%\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003J\u0006\u0010&\u001a\u00020\u000bR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030'8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010)R\u0014\u00102\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020@8\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006P"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/ConfigsUpdateLogic;", "", "", "", "configVersion", "Landroid/content/Context;", "context", "", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigItem;", "checkUpdateList", "productId", "", "doCheckUpdate", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "updateList", "", "loadAllUpdateSource", "config", "downloadConfig", "configId", "configType", "callOnItemUnavailable", "(Ljava/lang/String;Ljava/lang/Integer;)V", "callOnItemLoadingFailed", "updateConfigItem", "callOnItemExists", "configCacheVersion", "callOnItemDeleteAndEmergence", TriggerEvent.NOTIFICATION_TAG, "print", "willCheckList", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "response", "checkResponseConfigCode", "keyList", "requestUpdateConfigs", "version", "callConfigItemLoaded", IndexProtocol.METHOD_CLEAR, "Ljava/util/concurrent/CopyOnWriteArrayList;", "loadingList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "", "lock", "[B", "Ljava/util/concurrent/CopyOnWriteArraySet;", "isCheckingModuleList", "Ljava/util/concurrent/CopyOnWriteArraySet;", "networkChangeCodes", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "controller", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "stateListener", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "Lcom/oplus/aiunit/vision/p6a;", "httpClient", "Lcom/oplus/aiunit/vision/p6a;", "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", AreaHostServiceKt.AREA_HOST, "Lcom/heytap/nearx/cloudconfig/api/AreaHost;", "Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;", "iRetryPolicy", "Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;", "Lcom/heytap/nearx/cloudconfig/datasource/CheckUpdateRequest;", "checkUpdateRequest", "Lcom/heytap/nearx/cloudconfig/datasource/CheckUpdateRequest;", "signatureKey", "Ljava/lang/String;", "Lcom/heytap/nearx/cloudconfig/datasource/ILogic;", "iLogic", "Lcom/heytap/nearx/cloudconfig/datasource/ILogic;", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;Lcom/oplus/aiunit/vision/p6a;Lcom/heytap/nearx/cloudconfig/api/AreaHost;Lcom/heytap/nearx/cloudconfig/retry/IRetryPolicy;Lcom/heytap/nearx/cloudconfig/datasource/CheckUpdateRequest;Ljava/lang/String;Lcom/heytap/nearx/cloudconfig/datasource/ILogic;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class ConfigsUpdateLogic {
    private final AreaHost areaHost;
    private final CheckUpdateRequest checkUpdateRequest;
    private final CloudConfigCtrl controller;
    private final DirConfig dirConfig;
    private final p6a httpClient;
    private final ILogic iLogic;
    private final IRetryPolicy iRetryPolicy;
    private final j0c logger;
    private final String signatureKey;
    private final IConfigStateListener stateListener;
    private final CopyOnWriteArrayList<String> loadingList = new CopyOnWriteArrayList<>();
    private final byte[] lock = new byte[0];
    private final CopyOnWriteArraySet<String> isCheckingModuleList = new CopyOnWriteArraySet<>();
    private final CopyOnWriteArrayList<Integer> networkChangeCodes = new CopyOnWriteArrayList<>();

    public ConfigsUpdateLogic(DirConfig dirConfig, CloudConfigCtrl cloudConfigCtrl, IConfigStateListener iConfigStateListener, p6a p6a, AreaHost areaHost, IRetryPolicy iRetryPolicy, CheckUpdateRequest checkUpdateRequest, String str, ILogic iLogic) {
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "controller");
        Intrinsics.checkParameterIsNotNull(iConfigStateListener, "stateListener");
        Intrinsics.checkParameterIsNotNull(p6a, "httpClient");
        Intrinsics.checkParameterIsNotNull(areaHost, AreaHostServiceKt.AREA_HOST);
        Intrinsics.checkParameterIsNotNull(iRetryPolicy, "iRetryPolicy");
        Intrinsics.checkParameterIsNotNull(checkUpdateRequest, "checkUpdateRequest");
        Intrinsics.checkParameterIsNotNull(str, "signatureKey");
        Intrinsics.checkParameterIsNotNull(iLogic, "iLogic");
        this.dirConfig = dirConfig;
        this.controller = cloudConfigCtrl;
        this.stateListener = iConfigStateListener;
        this.httpClient = p6a;
        this.areaHost = areaHost;
        this.iRetryPolicy = iRetryPolicy;
        this.checkUpdateRequest = checkUpdateRequest;
        this.signatureKey = str;
        this.iLogic = iLogic;
        this.logger = cloudConfigCtrl.getLogger();
    }

    private final void callOnItemDeleteAndEmergence(UpdateConfigItem updateConfigItem, int i) {
        StringBuilder sb = new StringBuilder("后台已删除停用配置或者下发条件发生变更，配置项code [");
        String config_code = updateConfigItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        sb.append(config_code);
        sb.append("]，配置项Version [");
        sb.append(i);
        sb.append("]，请检查对应配置项是否正确！！");
        String sb2 = sb.toString();
        IConfigStateListener iConfigStateListener = this.stateListener;
        Integer type = updateConfigItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int intValue = type.intValue();
        String config_code2 = updateConfigItem.getConfig_code();
        if (config_code2 == null) {
            Intrinsics.throwNpe();
        }
        iConfigStateListener.onConfigLoadFailed(intValue, config_code2, -8, new IllegalArgumentException(sb2));
    }

    private final void callOnItemExists(UpdateConfigItem updateConfigItem) {
        IConfigStateListener iConfigStateListener = this.stateListener;
        Integer type = updateConfigItem.getType();
        if (type == null) {
            Intrinsics.throwNpe();
        }
        int intValue = type.intValue();
        String config_code = updateConfigItem.getConfig_code();
        if (config_code == null) {
            Intrinsics.throwNpe();
        }
        iConfigStateListener.onConfigLoadFailed(intValue, config_code, -5, new IllegalArgumentException("配置项已存在。"));
    }

    /* access modifiers changed from: private */
    public final void callOnItemLoadingFailed(List<CheckUpdateConfigItem> list) {
        this.iRetryPolicy.onCheckUpdateFailed(String.valueOf(System.currentTimeMillis()));
        for (CheckUpdateConfigItem checkUpdateConfigItem : list) {
            IConfigStateListener iConfigStateListener = this.stateListener;
            String config_code = checkUpdateConfigItem.getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            iConfigStateListener.onConfigLoadFailed(0, config_code, Const.STEP_CHECK_UPDATE_FAILED, new IllegalStateException("配置项 ：" + checkUpdateConfigItem.getConfig_code() + " 请求检查更新出错....."));
        }
    }

    private final void callOnItemUnavailable(String str, Integer num) {
        String a2 = if3.a("非法的产品id 或 配置项code [", str, "]，请检查配置后台对应配置项是否正确！！");
        int i = 0;
        this.logger.k("DataSource", a2, null, new Object[0]);
        IConfigStateListener iConfigStateListener = this.stateListener;
        if (num != null) {
            i = num.intValue();
        }
        if (str == null) {
            Intrinsics.throwNpe();
        }
        iConfigStateListener.onConfigLoadFailed(i, str, -2, new IllegalArgumentException(a2));
    }

    private final boolean checkResponseConfigCode(List<CheckUpdateConfigItem> list, CheckUpdateConfigResponse checkUpdateConfigResponse) {
        boolean z;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        List<UpdateConfigItem> item_list = checkUpdateConfigResponse.getItem_list();
        if (item_list == null || item_list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            for (UpdateConfigItem updateConfigItem : checkUpdateConfigResponse.getItem_list()) {
                String config_code = updateConfigItem.getConfig_code();
                if (config_code == null) {
                    Intrinsics.throwNpe();
                }
                copyOnWriteArrayList.add(config_code);
            }
            for (CheckUpdateConfigItem checkUpdateConfigItem : list) {
                if (!copyOnWriteArrayList.contains(checkUpdateConfigItem.getConfig_code())) {
                    IConfigStateListener iConfigStateListener = this.stateListener;
                    String config_code2 = checkUpdateConfigItem.getConfig_code();
                    if (config_code2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iConfigStateListener.onConfigLoadFailed(0, config_code2, -11, new IllegalStateException("response config_code:" + copyOnWriteArrayList + " no match request config_code:" + checkUpdateConfigItem.getConfig_code() + ", response data:" + checkUpdateConfigResponse.getItem_list()));
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public final int configVersion(String str) {
        return DirConfig.configVersion$com_heytap_nearx_cloudconfig$default(this.dirConfig, str, 0, 2, null);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0103 A[Catch: Exception -> 0x021c, TryCatch #2 {Exception -> 0x021c, blocks: (B:2:0x0000, B:3:0x0002, B:12:0x0033, B:19:0x0064, B:20:0x0065, B:22:0x0089, B:23:0x00a2, B:24:0x00b0, B:30:0x00d7, B:31:0x00d8, B:33:0x00de, B:36:0x00e6, B:38:0x00ee, B:40:0x00f7, B:46:0x0103, B:48:0x0109, B:50:0x010f, B:51:0x0112, B:53:0x0118, B:55:0x0122, B:57:0x012a, B:58:0x012d, B:59:0x0140, B:61:0x014c, B:62:0x0152, B:63:0x0157, B:65:0x015f, B:67:0x0167, B:68:0x0174, B:69:0x017b, B:70:0x0191, B:72:0x0197, B:74:0x01a4, B:75:0x01a7, B:80:0x01b2, B:81:0x01b6, B:82:0x01ba, B:84:0x01c0, B:86:0x01cc, B:87:0x01cf, B:88:0x01d7, B:90:0x01e7, B:92:0x01ed, B:93:0x01f3, B:25:0x00b1, B:26:0x00c0, B:28:0x00c6, B:29:0x00d4, B:4:0x0003, B:5:0x000e, B:7:0x0015, B:9:0x0029, B:10:0x002d, B:14:0x0035, B:15:0x0044, B:17:0x004a, B:18:0x0061), top: B:100:0x0000 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01d7 A[Catch: Exception -> 0x021c, TryCatch #2 {Exception -> 0x021c, blocks: (B:2:0x0000, B:3:0x0002, B:12:0x0033, B:19:0x0064, B:20:0x0065, B:22:0x0089, B:23:0x00a2, B:24:0x00b0, B:30:0x00d7, B:31:0x00d8, B:33:0x00de, B:36:0x00e6, B:38:0x00ee, B:40:0x00f7, B:46:0x0103, B:48:0x0109, B:50:0x010f, B:51:0x0112, B:53:0x0118, B:55:0x0122, B:57:0x012a, B:58:0x012d, B:59:0x0140, B:61:0x014c, B:62:0x0152, B:63:0x0157, B:65:0x015f, B:67:0x0167, B:68:0x0174, B:69:0x017b, B:70:0x0191, B:72:0x0197, B:74:0x01a4, B:75:0x01a7, B:80:0x01b2, B:81:0x01b6, B:82:0x01ba, B:84:0x01c0, B:86:0x01cc, B:87:0x01cf, B:88:0x01d7, B:90:0x01e7, B:92:0x01ed, B:93:0x01f3, B:25:0x00b1, B:26:0x00c0, B:28:0x00c6, B:29:0x00d4, B:4:0x0003, B:5:0x000e, B:7:0x0015, B:9:0x0029, B:10:0x002d, B:14:0x0035, B:15:0x0044, B:17:0x004a, B:18:0x0061), top: B:100:0x0000 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void doCheckUpdate(android.content.Context r9, java.util.List<com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigItem> r10, java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 567
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.datasource.ConfigsUpdateLogic.doCheckUpdate(android.content.Context, java.util.List, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02a9, code lost:
        r25.iLogic.recordCustomEvent(r26, r21, r20, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0372, code lost:
        if (r0 != null) goto L_0x02a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02a7, code lost:
        if (r0 != null) goto L_0x02a9;
     */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02e0  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x036a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean downloadConfig(android.content.Context r26, com.heytap.nearx.cloudconfig.bean.UpdateConfigItem r27) {
        /*
        // Method dump skipped, instructions count: 1057
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.nearx.cloudconfig.datasource.ConfigsUpdateLogic.downloadConfig(android.content.Context, com.heytap.nearx.cloudconfig.bean.UpdateConfigItem):boolean");
    }

    private final boolean loadAllUpdateSource(Context context, List<UpdateConfigItem> list, String str) {
        int i;
        boolean z = true;
        for (UpdateConfigItem updateConfigItem : list) {
            Integer version = updateConfigItem.getVersion();
            int i2 = 0;
            if (version != null) {
                i = version.intValue();
            } else {
                i = 0;
            }
            String config_code = updateConfigItem.getConfig_code();
            if (config_code == null) {
                Intrinsics.throwNpe();
            }
            int configVersion = configVersion(config_code);
            if (i > 0) {
                if (configVersion == i) {
                    callOnItemExists(updateConfigItem);
                } else if (configVersion > i) {
                    Integer type = updateConfigItem.getType();
                    if (type != null && type.intValue() == 3) {
                        callOnItemDeleteAndEmergence(updateConfigItem, configVersion);
                    } else {
                        callOnItemExists(updateConfigItem);
                    }
                } else {
                    print("start download ConfigItem: " + updateConfigItem, "Down[" + updateConfigItem.getConfig_code() + ']');
                    IConfigStateListener iConfigStateListener = this.stateListener;
                    Integer type2 = updateConfigItem.getType();
                    if (type2 == null) {
                        Intrinsics.throwNpe();
                    }
                    int intValue = type2.intValue();
                    String config_code2 = updateConfigItem.getConfig_code();
                    if (config_code2 == null) {
                        Intrinsics.throwNpe();
                    }
                    iConfigStateListener.onConfigNewVersion(intValue, config_code2, i);
                    synchronized (this.lock) {
                        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.loadingList;
                        String config_code3 = updateConfigItem.getConfig_code();
                        if (config_code3 == null) {
                            Intrinsics.throwNpe();
                        }
                        copyOnWriteArrayList.add(config_code3);
                        Unit unit = Unit.INSTANCE;
                    }
                    z &= downloadConfig(context, updateConfigItem);
                }
            } else if (i == -1) {
                Integer type3 = updateConfigItem.getType();
                if (type3 != null && type3.intValue() == 3) {
                    callOnItemDeleteAndEmergence(updateConfigItem, configVersion);
                } else {
                    String config_code4 = updateConfigItem.getConfig_code();
                    if (config_code4 == null) {
                        Intrinsics.throwNpe();
                    }
                    DirConfig dirConfig = this.dirConfig;
                    int configVersion2 = configVersion(config_code4);
                    Integer type4 = updateConfigItem.getType();
                    if (type4 == null) {
                        Intrinsics.throwNpe();
                    }
                    File file = new File(IFilePath.DefaultImpls.filePath$default(dirConfig, config_code4, configVersion2, type4.intValue(), null, 8, null));
                    if (file.exists()) {
                        DirConfig dirConfig2 = this.dirConfig;
                        Integer type5 = updateConfigItem.getType();
                        if (type5 == null) {
                            Intrinsics.throwNpe();
                        }
                        dirConfig2.clearConfig$com_heytap_nearx_cloudconfig(config_code4, type5.intValue(), file);
                        print("start delete local ConfigItem: " + file, "Clean");
                        IConfigStateListener iConfigStateListener2 = this.stateListener;
                        Integer type6 = updateConfigItem.getType();
                        if (type6 == null) {
                            Intrinsics.throwNpe();
                        }
                        int intValue2 = type6.intValue();
                        String config_code5 = updateConfigItem.getConfig_code();
                        if (config_code5 == null) {
                            Intrinsics.throwNpe();
                        }
                        String path = file.getPath();
                        Intrinsics.checkExpressionValueIsNotNull(path, "path");
                        iConfigStateListener2.onConfigUpdated(intValue2, config_code5, i, path);
                    } else {
                        print(lda.b("unavailable module was found ", config_code4), "Clean");
                        callOnItemDeleteAndEmergence(updateConfigItem, i);
                    }
                }
            } else if (i == -2) {
                String config_code6 = updateConfigItem.getConfig_code();
                if (config_code6 == null) {
                    Intrinsics.throwNpe();
                }
                callOnItemUnavailable(config_code6, updateConfigItem.getType());
            } else if (i == 0) {
                StringBuilder sb = new StringBuilder("后台已停用配置，配置项code [");
                String config_code7 = updateConfigItem.getConfig_code();
                if (config_code7 == null) {
                    Intrinsics.throwNpe();
                }
                String a2 = vdo.a(sb, config_code7, "]，请检查对应配置项是否正确！！");
                this.logger.k("DataSource", a2, null, new Object[0]);
                IConfigStateListener iConfigStateListener3 = this.stateListener;
                Integer type7 = updateConfigItem.getType();
                if (type7 != null) {
                    i2 = type7.intValue();
                }
                String config_code8 = updateConfigItem.getConfig_code();
                if (config_code8 == null) {
                    Intrinsics.throwNpe();
                }
                iConfigStateListener3.onConfigLoadFailed(i2, config_code8, -3, new IllegalArgumentException(a2));
            }
        }
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            this.controller.getDiscreteTimeManager$com_heytap_nearx_cloudconfig().updateLastCheckUpdateTimeWithSP(str + "-lastCheckUpdateTime", currentTimeMillis);
        }
        return z;
    }

    private final void print(Object obj, String str) {
        j0c.b(this.logger, str, String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void print$default(ConfigsUpdateLogic configsUpdateLogic, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "DataSource";
        }
        configsUpdateLogic.print(obj, str);
    }

    public final void callConfigItemLoaded(String str, int i, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        synchronized (this.lock) {
            if (this.loadingList.contains(str)) {
                this.loadingList.remove(str);
            }
        }
    }

    public final void clear() {
        this.loadingList.clear();
        this.isCheckingModuleList.clear();
    }

    public final boolean requestUpdateConfigs(Context context, String str, List<String> list) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Intrinsics.checkParameterIsNotNull(list, "keyList");
        Scheduler.Companion.executeIO(new Runnable(this, list, context, str) { // from class: com.heytap.nearx.cloudconfig.datasource.ConfigsUpdateLogic$requestUpdateConfigs$1
            final /* synthetic */ Context $context;
            final /* synthetic */ List $keyList;
            final /* synthetic */ String $productId;
            final /* synthetic */ ConfigsUpdateLogic this$0;

            {
                this.this$0 = r1;
                this.$keyList = r2;
                this.$context = r3;
                this.$productId = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                ArrayList arrayList = new ArrayList();
                Iterator it = this.$keyList.iterator();
                while (true) {
                    boolean z2 = false;
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str2 = (String) next;
                    if (str2 == null || str2.length() == 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    arrayList2.add(new CheckUpdateConfigItem(str3, Integer.valueOf(this.this$0.configVersion(str3)), null, 4, null));
                }
                String configUpdateUrl = this.this$0.areaHost.getConfigUpdateUrl();
                if (!(configUpdateUrl == null || configUpdateUrl.length() == 0)) {
                    z = false;
                }
                if (z) {
                    this.this$0.stateListener.onNetStateChanged(DeviceInfo.Companion.getNetworkType(this.$context));
                    this.this$0.callOnItemLoadingFailed(arrayList2);
                } else {
                    this.this$0.doCheckUpdate(this.$context, arrayList2, this.$productId);
                }
                this.this$0.controller.setTaskRunning$com_heytap_nearx_cloudconfig(new AtomicBoolean(false));
            }
        });
        return true;
    }
}
