package com.oplus.tbluniformeditor.plugins.pool.export.inst;

import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.pool.export.meta.IPluginMetaDelegate;

/* loaded from: classes3.dex */
public class PluginContext {
    private final Context mApplicationContext;
    private final IPluginMetaDelegate mMetaDelegate;

    /* loaded from: classes3.dex */
    public static class Builder {
        private Context mApplicationContext;
        private IPluginMetaDelegate mMetaDelegate;

        public PluginContext build() {
            return new PluginContext(this.mApplicationContext, this.mMetaDelegate);
        }

        public Builder setApplicationContext(@NonNull Context context) {
            this.mApplicationContext = context;
            return this;
        }

        public Builder setPluginMetaDelegate(@NonNull IPluginMetaDelegate iPluginMetaDelegate) {
            this.mMetaDelegate = iPluginMetaDelegate;
            return this;
        }
    }

    public Context getContext() {
        return this.mApplicationContext;
    }

    public IPluginMetaDelegate getMeta() {
        return this.mMetaDelegate;
    }

    private PluginContext(@NonNull Context context, @NonNull IPluginMetaDelegate iPluginMetaDelegate) {
        this.mApplicationContext = context;
        this.mMetaDelegate = iPluginMetaDelegate;
    }
}
