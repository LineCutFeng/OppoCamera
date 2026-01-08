package com.oplus.tbluniformeditor.plugins.pool.meta.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tbluniformeditor.common.env.ContextHolder;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider;
import com.oplus.tbluniformeditor.plugins.pool.meta.delegate.PluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class PluginMetaManagerImpl extends PluginMetaManager {
    private static final String TAG = e93.a("plugins:pool", "PluginMetaManagerImpl");
    private final Map<String, IPluginInfo> mDependencyPluginPool;
    private final Map<String, IPluginMetaDelegate> mPluginMetaPool;
    private final Map<String, PluginConfig> mRegisteredPluginConfigPool;

    /* loaded from: classes3.dex */
    public static class InstanceHolder {
        static PluginMetaManagerImpl sInstance = new PluginMetaManagerImpl();

        private InstanceHolder() {
        }
    }

    public static PluginMetaManager getInstance(@NonNull Context context) {
        ContextHolder.INSTANCE.setContext(context);
        return InstanceHolder.sInstance;
    }

    private boolean isValidPluginInfo(IPluginInfo iPluginInfo) {
        if (iPluginInfo == null || TextUtils.isEmpty(iPluginInfo.getPluginName()) || TextUtils.isEmpty(iPluginInfo.getPluginAssetPath())) {
            return false;
        }
        return true;
    }

    private boolean load(@NonNull String str, boolean z) {
        PluginConfig orDefault = this.mRegisteredPluginConfigPool.getOrDefault(str, null);
        if (orDefault == null) {
            String str2 = TAG;
            cj0.m(str2, "Plugin: " + str + " not registered to meta pool, operation not allowed!", null);
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str3 = TAG;
        cj0.c(str3, "Start load plugin: " + str);
        if (!orDefault.load(z)) {
            cj0.m(str3, "Plugin: " + str + " load failed.", null);
            return false;
        }
        if (!this.mPluginMetaPool.containsKey(str)) {
            this.mPluginMetaPool.put(str, new PluginMetaDelegate(orDefault));
        }
        StringBuilder a2 = yxh.a("End load plugin: ", str, ", time cost[ ");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        a2.append(" ].");
        cj0.c(str3, a2.toString());
        return true;
    }

    private void queryAllDependencyPlugin() {
        long currentTimeMillis = System.currentTimeMillis();
        String str = TAG;
        cj0.c(str, "Start query all dependency plugin.");
        Iterator it = ServiceLoader.load(IPluginMetaProvider.class).iterator();
        int i = 0;
        if (!it.hasNext()) {
            cj0.m(str, "Load algo plugin failed for default classloader in ServiceLoader.", null);
            cj0.m(str, "Try load plugin using a given classloader.", null);
            it = ServiceLoader.load(IPluginMetaProvider.class, IPluginMetaProvider.class.getClassLoader()).iterator();
            if (!it.hasNext()) {
                cj0.m(str, "Given classloader still failed, plz call register(IPluginInfo).", null);
            }
        }
        int i2 = 0;
        while (it.hasNext()) {
            IPluginInfo pluginInfo = ((IPluginMetaProvider) it.next()).getPluginInfo();
            if (TextUtils.isEmpty(pluginInfo.getPluginAssetPath()) || TextUtils.isEmpty(pluginInfo.getPluginName())) {
                cj0.m(TAG, "One plugin info check failed, skip it.", null);
                i2++;
            } else {
                cj0.c(TAG, "Load plugin name: " + pluginInfo.getPluginName() + ", config path: " + pluginInfo.getPluginAssetPath());
                i++;
                this.mDependencyPluginPool.putIfAbsent(pluginInfo.getPluginName(), pluginInfo);
            }
        }
        cj0.c(TAG, "End query all dependency plugin, time cost[" + (System.currentTimeMillis() - currentTimeMillis) + " ms], plugin count: " + i + ", invalid plugin count: " + i2);
    }

    private boolean register(@NonNull String str) {
        String str2 = TAG;
        cj0.k(str2, "Register plugin just for name.");
        if (this.mRegisteredPluginConfigPool.containsKey(str)) {
            cj0.c(str2, "Plugin: " + str + " has already registered.");
            return true;
        }
        IPluginInfo iPluginInfo = this.mDependencyPluginPool.get(str);
        if (iPluginInfo == null) {
            cj0.m(str2, "Plugin: " + str + " not exists, register not allowed!", null);
            return false;
        }
        this.mRegisteredPluginConfigPool.putIfAbsent(iPluginInfo.getPluginName(), new PluginConfig(iPluginInfo.getPluginAssetPath()));
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public boolean forceLoadPluginMetaByName(@NonNull String str) {
        return load(str, true);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public List<IPluginMetaDelegate> getAllPluginMeta() {
        return new ArrayList(this.mPluginMetaPool.values());
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public IPluginMetaDelegate getPluginMetaByName(@NonNull String str) {
        return this.mPluginMetaPool.get(str);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public boolean hasPluginMetaLoaded(@NonNull String str) {
        return this.mPluginMetaPool.containsKey(str);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public boolean loadPluginMetaByName(@NonNull String str) {
        return load(str, false);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public boolean registerPlugin(@NonNull String str) {
        return register(str);
    }

    private PluginMetaManagerImpl() {
        this.mPluginMetaPool = new ConcurrentHashMap();
        this.mRegisteredPluginConfigPool = new ConcurrentHashMap();
        this.mDependencyPluginPool = new ConcurrentHashMap();
        queryAllDependencyPlugin();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.PluginMetaManager
    public boolean registerPlugin(@NonNull IPluginInfo iPluginInfo) {
        return register(iPluginInfo);
    }

    private boolean register(@NonNull IPluginInfo iPluginInfo) {
        String str = TAG;
        cj0.k(str, "Register plugin for whole info.");
        if (!isValidPluginInfo(iPluginInfo)) {
            cj0.m(str, "Register invalid algo plugin is not allowed.", null);
            return false;
        }
        String pluginName = iPluginInfo.getPluginName();
        if (this.mRegisteredPluginConfigPool.containsKey(pluginName)) {
            cj0.c(str, "Plugin: " + pluginName + " has already registered.");
            return true;
        }
        this.mRegisteredPluginConfigPool.putIfAbsent(iPluginInfo.getPluginName(), new PluginConfig(iPluginInfo.getPluginAssetPath()));
        return true;
    }
}
