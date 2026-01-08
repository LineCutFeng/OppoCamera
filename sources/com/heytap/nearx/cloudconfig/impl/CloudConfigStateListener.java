package com.heytap.nearx.cloudconfig.impl;

import com.heytap.nearx.cloudconfig.api.IConfigStateListener;
import com.heytap.nearx.cloudconfig.api.IFilePath;
import com.heytap.nearx.cloudconfig.bean.ConfigData;
import com.heytap.nearx.cloudconfig.bean.ConfigTrace;
import com.heytap.nearx.cloudconfig.datasource.DataSourceManager;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j0c;
import com.oplus.channel.client.utils.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CloudConfigStateListener.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b3\u00104J\f\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002J\f\u0010\u0005\u001a\u00020\u0003*\u00020\u0002H\u0002J\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\u0006\u001a\u00020\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0001H\u0016J\u0014\u0010\r\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00020\u00020\fJ\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016J\u0016\u0010\u0012\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\u0016\u0010\u0013\u001a\u00020\u00032\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J \u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0015H\u0016J \u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J(\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J*\u0010 \u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0002H\u0016R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010#8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0014\u0010+\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/CloudConfigStateListener;", "Lcom/heytap/nearx/cloudconfig/api/IConfigStateListener;", "", "", "out", "w", "configId", "Lcom/heytap/nearx/cloudconfig/bean/ConfigTrace;", "kotlin.jvm.PlatformType", "trace", "stateListener", "addConfigStateListener", "", "checkingList", "configIdList", "onConfigBuild", "Lcom/heytap/nearx/cloudconfig/bean/ConfigData;", "configList", "onHardCodeLoaded", "onCacheConfigLoaded", "onConfigVersionChecking", "", "configType", "version", "onConfigNewVersion", "step", "onConfigLoading", "path", "onConfigUpdated", "currentStep", "", "e", "onConfigLoadFailed", "networkType", "onNetStateChanged", "Ljava/util/concurrent/CopyOnWriteArrayList;", "buildConfigList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/ConcurrentHashMap;", "configMap", "Ljava/util/concurrent/ConcurrentHashMap;", "stateListeners", "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", Constants.METHOD_CALLBACK, "Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "<init>", "(Lcom/heytap/nearx/cloudconfig/datasource/DataSourceManager;Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;Lcom/oplus/aiunit/vision/j0c;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class CloudConfigStateListener implements IConfigStateListener {
    private final DataSourceManager callback;
    private final DirConfig dirConfig;
    private final j0c logger;
    private final CopyOnWriteArrayList<String> buildConfigList = new CopyOnWriteArrayList<>();
    private final ConcurrentHashMap<String, ConfigTrace> configMap = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<IConfigStateListener> stateListeners = new CopyOnWriteArrayList<>();

    public CloudConfigStateListener(DataSourceManager dataSourceManager, DirConfig dirConfig, j0c j0c) {
        Intrinsics.checkParameterIsNotNull(dataSourceManager, Constants.METHOD_CALLBACK);
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        this.callback = dataSourceManager;
        this.dirConfig = dirConfig;
        this.logger = j0c;
    }

    private final void out(String str) {
        j0c.b(this.logger, "ConfigState", str, null, 12);
    }

    private final void w(String str) {
        this.logger.k("ConfigState", str, null, new Object[0]);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void addConfigStateListener(IConfigStateListener iConfigStateListener) {
        Intrinsics.checkParameterIsNotNull(iConfigStateListener, "stateListener");
        if (!this.stateListeners.contains(iConfigStateListener)) {
            this.stateListeners.add(iConfigStateListener);
        }
    }

    public final List<String> checkingList() {
        boolean z;
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return this.buildConfigList;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
        Set<String> keySet = this.configMap.keySet();
        Intrinsics.checkExpressionValueIsNotNull(keySet, "configMap.keys");
        ArrayList arrayList = new ArrayList();
        for (Object obj : keySet) {
            if (!this.buildConfigList.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.plus((Collection) copyOnWriteArrayList, (Iterable) arrayList);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onCacheConfigLoaded(List<ConfigData> list) {
        Intrinsics.checkParameterIsNotNull(list, "configList");
        out("onConfig cached .. " + list);
        for (ConfigData configData : list) {
            this.dirConfig.updateConfigVersion$com_heytap_nearx_cloudconfig(configData.getConfigId(), configData.getConfigVersion());
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), false, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 464, null));
                out("new Trace[" + configData.getConfigId() + "] is create when onCacheConfigLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                if (configTrace == null) {
                    Intrinsics.throwNpe();
                }
                ConfigTrace configTrace2 = configTrace;
                configTrace2.setConfigType(configData.getConfigType());
                configTrace2.setConfigVersion(configData.getConfigVersion());
                configTrace2.setPreload(this.buildConfigList.contains(configData.getConfigId()));
                Intrinsics.checkExpressionValueIsNotNull(configTrace, "configMap[it.configId]!!…nfigId)\n                }");
            }
            ConfigTrace configTrace3 = this.configMap.get(configData.getConfigId());
            if (configTrace3 != null) {
                configTrace3.setConfigPath(IFilePath.DefaultImpls.filePath$default(configTrace3.getDirConfig(), configData.getConfigId(), configData.getConfigVersion(), configData.getConfigType(), null, 8, null));
                configTrace3.changeState(1);
            }
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onCacheConfigLoaded(list);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigBuild(List<String> list) {
        Intrinsics.checkParameterIsNotNull(list, "configIdList");
        out("onConfigBuild and preload.. " + list);
        if (!list.isEmpty()) {
            synchronized (this.buildConfigList) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = this.buildConfigList;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (true ^ this.buildConfigList.contains((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ConfigTrace configTrace = this.configMap.get((String) it.next());
                    if (configTrace != null) {
                        configTrace.setPreload(true);
                    }
                }
                CollectionsKt__MutableCollectionsKt.addAll(copyOnWriteArrayList, arrayList);
                Unit unit = Unit.INSTANCE;
            }
            for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
                iConfigStateListener.onConfigBuild(list);
            }
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigLoadFailed(int i, String str, int i2, Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        w("onConfig loading failed.. [" + str + ", " + i + "] -> " + i2 + "(message:" + th + ')');
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.setCurrStep(i2);
            configTrace.changeState(200);
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onConfigLoadFailed(i, str, i2, th);
        }
        DataSourceManager dataSourceManager = this.callback;
        if (th == null) {
            th = new IllegalStateException(bic.a("download failed, current step is ", i2));
        }
        dataSourceManager.onFailure(th);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigLoading(int i, String str, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (this.configMap.get(str) == null) {
            this.configMap.put(str, new ConfigTrace(this.dirConfig, str, 0, 0, false, false, 0, 0, null, 508, null));
            out("new Trace[" + str + "] is create when onConfigLoading....");
        }
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.setCurrStep(i2);
            configTrace.changeState(40);
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onConfigLoading(i, str, i2);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigNewVersion(int i, String str, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (this.configMap.get(str) == null) {
            this.configMap.put(str, new ConfigTrace(this.dirConfig, str, 0, 0, false, false, 0, 0, null, 508, null));
            out("new Trace[" + str + "] is create when onConfigNewVersion....");
        }
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.setConfigType(i);
            configTrace.changeState(20);
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onConfigNewVersion(i, str, i2);
        }
        this.callback.callOnConfigChecked$com_heytap_nearx_cloudconfig(str, i, i2);
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigUpdated(int i, String str, int i2, String str2) {
        boolean z;
        String str3;
        String str4;
        int i3;
        int i4;
        Intrinsics.checkParameterIsNotNull(str, "configId");
        Intrinsics.checkParameterIsNotNull(str2, "path");
        out("onConfigUpdated .. [" + str + ", " + i + ", " + i2 + "] -> " + str2);
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.dirConfig.updateConfigVersion$com_heytap_nearx_cloudconfig(str, i2);
        }
        if (this.configMap.get(str) == null) {
            str3 = str2;
            this.configMap.put(str, new ConfigTrace(this.dirConfig, str, 0, 0, false, false, 0, 0, null, 508, null));
            out("new Trace[" + str + "] is create when onConfigUpdated....");
        } else {
            str3 = str2;
        }
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.setConfigType(i);
            configTrace.setConfigPath(str3);
            i3 = i2;
            str4 = str3;
            configTrace.setConfigVersion(i3);
            if (i3 > 0) {
                i4 = 101;
            } else {
                i4 = -8;
            }
            configTrace.changeState(i4);
        } else {
            i3 = i2;
            str4 = str3;
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onConfigUpdated(i, str, i3, str4);
        }
        this.callback.onResult(new ConfigData(str, i, i3));
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onConfigVersionChecking(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        if (this.configMap.get(str) == null) {
            this.configMap.put(str, new ConfigTrace(this.dirConfig, str, 0, 0, false, this.buildConfigList.contains(str), 0, 0, null, 476, null));
            out("new Trace[" + str + "] is create when onConfigVersionChecking....");
        }
        ConfigTrace configTrace = this.configMap.get(str);
        if (configTrace != null) {
            configTrace.changeState(10);
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onConfigVersionChecking(str);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onHardCodeLoaded(List<ConfigData> list) {
        Intrinsics.checkParameterIsNotNull(list, "configList");
        out("on hardcoded Configs copied and preload.. " + list);
        for (ConfigData configData : list) {
            if (this.configMap.get(configData.getConfigId()) == null) {
                this.configMap.put(configData.getConfigId(), new ConfigTrace(this.dirConfig, configData.getConfigId(), configData.getConfigType(), configData.getConfigVersion(), true, this.buildConfigList.contains(configData.getConfigId()), 0, 0, null, 448, null));
                out("new Trace[" + configData.getConfigId() + "] is create when onHardCodeLoaded....");
            } else {
                ConfigTrace configTrace = this.configMap.get(configData.getConfigId());
                if (configTrace == null) {
                    Intrinsics.throwNpe();
                }
                ConfigTrace configTrace2 = configTrace;
                configTrace2.setConfigType(configData.getConfigType());
                configTrace2.setConfigVersion(configData.getConfigVersion());
                configTrace2.setHardcode(true);
                configTrace2.setPreload(this.buildConfigList.contains(configData.getConfigId()));
                Intrinsics.checkExpressionValueIsNotNull(configTrace, "configMap[it.configId]!!…nfigId)\n                }");
            }
        }
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onHardCodeLoaded(list);
        }
    }

    @Override // com.heytap.nearx.cloudconfig.api.IConfigStateListener
    public void onNetStateChanged(String str) {
        Intrinsics.checkParameterIsNotNull(str, "networkType");
        for (IConfigStateListener iConfigStateListener : CollectionsKt.toList(this.stateListeners)) {
            iConfigStateListener.onNetStateChanged(str);
        }
    }

    public final ConfigTrace trace(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        ConcurrentHashMap<String, ConfigTrace> concurrentHashMap = this.configMap;
        ConfigTrace configTrace = concurrentHashMap.get(str);
        if (configTrace == null) {
            configTrace = new ConfigTrace(this.dirConfig, str, 0, 0, false, false, 0, 0, null, 508, null);
            out(if3.a("new Trace[", str, "] is created."));
            ConfigTrace putIfAbsent = concurrentHashMap.putIfAbsent(str, configTrace);
            if (putIfAbsent != null) {
                configTrace = putIfAbsent;
            }
        }
        return configTrace;
    }
}
