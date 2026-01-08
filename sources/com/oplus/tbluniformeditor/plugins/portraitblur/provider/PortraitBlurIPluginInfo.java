package com.oplus.tbluniformeditor.plugins.portraitblur.provider;

import com.oplus.aiunit.vision.fu;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import java.io.File;

/* loaded from: classes3.dex */
public class PortraitBlurIPluginInfo implements IPluginInfo {
    private static final String ASSET_PATH;
    private static final String PLUGIN_NAME = "portrait_blur_plugin";

    static {
        StringBuilder sb = new StringBuilder("tbluniformeditor");
        String str = File.separator;
        ASSET_PATH = fu.a(sb, str, "plugin", str, "plugin_portraitblur_config.xml");
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
    public String getPluginAssetPath() {
        return ASSET_PATH;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo
    public String getPluginName() {
        return PLUGIN_NAME;
    }
}
