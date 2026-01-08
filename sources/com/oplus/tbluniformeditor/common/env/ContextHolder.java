package com.oplus.tbluniformeditor.common.env;

import android.content.Context;
import androidx.annotation.NonNull;

/* loaded from: classes12.dex */
public enum ContextHolder {
    INSTANCE;
    
    private Context mAppContext;

    @NonNull
    public Context getContext() {
        return this.mAppContext;
    }

    public void setContext(@NonNull Context context) {
        this.mAppContext = context;
    }
}
