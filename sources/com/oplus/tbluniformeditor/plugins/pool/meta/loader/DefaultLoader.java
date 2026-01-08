package com.oplus.tbluniformeditor.plugins.pool.meta.loader;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.env.ContextHolder;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class DefaultLoader implements ILoader {
    private static final String TAG = e93.a("plugins:pool", "DefaultLoader");

    @Override // com.oplus.tbluniformeditor.plugins.pool.meta.loader.ILoader
    public InputStream load(@NonNull String str) {
        try {
            return ContextHolder.INSTANCE.getContext().getAssets().open(str);
        } catch (IOException e) {
            cj0.f(TAG, "load config file failed!", e);
            return null;
        }
    }
}
