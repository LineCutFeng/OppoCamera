package com.oplus.tbluniformeditor.plugins.pool.export.meta;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.meta.impl.PluginMetaManagerImpl;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class PluginMetaManager {
    @WorkerThread
    public static PluginMetaManager getInstance(@NonNull Context context) {
        return PluginMetaManagerImpl.getInstance(context);
    }

    @WorkerThread
    public abstract boolean forceLoadPluginMetaByName(@NonNull String str);

    public abstract List<IPluginMetaDelegate> getAllPluginMeta();

    public abstract IPluginMetaDelegate getPluginMetaByName(@NonNull String str);

    public abstract boolean hasPluginMetaLoaded(@NonNull String str);

    @WorkerThread
    public abstract boolean loadPluginMetaByName(@NonNull String str);

    public abstract boolean registerPlugin(@NonNull IPluginInfo iPluginInfo);

    @WorkerThread
    public abstract boolean registerPlugin(@NonNull String str);
}
