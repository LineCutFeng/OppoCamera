package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.pool.inst.PluginHelper;

/* loaded from: classes3.dex */
public abstract class PluginInstanceManager {
    public static final Creator CREATOR = new Creator() { // from class: com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginInstanceManager.1
        @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginInstanceManager.Creator
        public IPluginFuncDelegate createPlugin(@NonNull PluginContext pluginContext) {
            return PluginHelper.createPlugin(pluginContext);
        }
    };

    /* loaded from: classes3.dex */
    public interface Creator {
        IPluginFuncDelegate createPlugin(@NonNull PluginContext pluginContext);
    }
}
