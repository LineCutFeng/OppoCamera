package com.oplus.gallery.plugins.slowmotion.provider;

import androidx.annotation.NonNull;
import com.google.auto.service.AutoService;
import com.oplus.aiunit.vision.fu;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider;
import java.io.File;

@AutoService({IPluginMetaProvider.class})
/* loaded from: classes10.dex */
public class SlowMotionPluginMetaProvider implements IPluginMetaProvider {
    private static final String ASSET_PATH;
    private static final String PLUGIN_NAME = "slowmotion_plugin";

    /* loaded from: classes10.dex */
    public class a implements IPluginInfo {
        @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
        public final String getPluginAssetPath() {
            return SlowMotionPluginMetaProvider.ASSET_PATH;
        }

        @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
        public final String getPluginName() {
            return SlowMotionPluginMetaProvider.PLUGIN_NAME;
        }
    }

    static {
        StringBuilder sb = new StringBuilder("tbluniformeditor");
        String str = File.separator;
        ASSET_PATH = fu.a(sb, str, "plugin", str, "plugin_slowmotion_config.xml");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider
    @NonNull
    public IPluginInfo getPluginInfo() {
        return new a();
    }
}
