package com.oplus.tbluniformeditor.plugins.beauty.provider;

import androidx.annotation.NonNull;
import com.google.auto.service.AutoService;
import com.oplus.aiunit.vision.fu;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider;
import java.io.File;

@AutoService({IPluginMetaProvider.class})
/* loaded from: classes2.dex */
public class BeautyPluginMetaProvider implements IPluginMetaProvider {
    private static final String ASSET_PATH;
    private static final String PLUGIN_NAME = "beauty_plugin";

    static {
        StringBuilder sb = new StringBuilder("tbluniformeditor");
        String str = File.separator;
        ASSET_PATH = fu.a(sb, str, "plugin", str, "plugin_beauty_config.xml");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider
    @NonNull
    public IPluginInfo getPluginInfo() {
        return new IPluginInfo() { // from class: com.oplus.tbluniformeditor.plugins.beauty.provider.BeautyPluginMetaProvider.1
            @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
            public String getPluginAssetPath() {
                return BeautyPluginMetaProvider.ASSET_PATH;
            }

            @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
            public String getPluginName() {
                return BeautyPluginMetaProvider.PLUGIN_NAME;
            }
        };
    }
}
