package com.oplus.tbluniformeditor.plugins.mosaic.provider;

import androidx.annotation.NonNull;
import com.google.auto.service.AutoService;
import com.oplus.aiunit.vision.fu;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider;
import java.io.File;

@AutoService({IPluginMetaProvider.class})
/* loaded from: classes3.dex */
public class MosaicPluginMetaProvider implements IPluginMetaProvider {
    private static final String ASSET_PATH;

    static {
        StringBuilder sb = new StringBuilder("tbluniformeditor");
        String str = File.separator;
        ASSET_PATH = fu.a(sb, str, "plugin", str, "plugin_mosaic_config.xml");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider
    @NonNull
    public IPluginInfo getPluginInfo() {
        return new IPluginInfo() { // from class: com.oplus.tbluniformeditor.plugins.mosaic.provider.MosaicPluginMetaProvider.1
            @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
            public String getPluginAssetPath() {
                return MosaicPluginMetaProvider.ASSET_PATH;
            }

            @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
            public String getPluginName() {
                return Consts.PLUGIN_NAME;
            }
        };
    }
}
