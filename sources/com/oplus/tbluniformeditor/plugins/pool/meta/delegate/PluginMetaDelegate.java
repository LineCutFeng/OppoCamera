package com.oplus.tbluniformeditor.plugins.pool.meta.delegate;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.util.List;

/* loaded from: classes3.dex */
public class PluginMetaDelegate implements IPluginMetaDelegate {
    private final PluginConfig mDelegate;

    public PluginMetaDelegate(@NonNull PluginConfig pluginConfig) {
        this.mDelegate = pluginConfig;
    }

    @VisibleForTesting
    public String dumpMeta() {
        return this.mDelegate.getMeta().toString();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getCopyright() {
        return this.mDelegate.getMeta().getCopyright();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getCreator() {
        return this.mDelegate.getMeta().getCreator();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public String getDescription() {
        return this.mDelegate.getMeta().getDescription();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public List<String> getHDREditSchemes() {
        return this.mDelegate.getMeta().getHDREditSchemes();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public List<String> getHDRSchemes() {
        return this.mDelegate.getMeta().getHDRSchemes();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @NonNull
    public String getIdentifier() {
        return this.mDelegate.getMeta().getIdentifier();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    @NonNull
    public String getName() {
        return this.mDelegate.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public <T> IPluginMetaDelegate.Parameter<T> getParameter(@NonNull String str, @Nullable IPluginMetaDelegate.Parameter<T> parameter) {
        return this.mDelegate.getMeta().getParameter(str, parameter);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public List<IPluginMetaDelegate.Parameter<?>> getParameters() {
        return this.mDelegate.getMeta().getParameters();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public long getVersion() {
        return this.mDelegate.getMeta().getVersion();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate
    public boolean supportHDR() {
        return this.mDelegate.getMeta().supportHDR();
    }
}
