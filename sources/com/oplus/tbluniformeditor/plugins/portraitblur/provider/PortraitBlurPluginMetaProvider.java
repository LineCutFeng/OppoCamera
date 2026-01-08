package com.oplus.tbluniformeditor.plugins.portraitblur.provider;

import androidx.annotation.NonNull;
import com.google.auto.service.AutoService;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginInfo;
import com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider;

@AutoService({IPluginMetaProvider.class})
/* loaded from: classes3.dex */
public class PortraitBlurPluginMetaProvider implements IPluginMetaProvider {
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.register.IPluginMetaProvider
    @NonNull
    public IPluginInfo getPluginInfo() {
        return new PortraitBlurIPluginInfo();
    }
}
