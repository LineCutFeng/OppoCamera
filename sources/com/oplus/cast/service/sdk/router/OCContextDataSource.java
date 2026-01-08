package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.xt4;
import com.oplus.cast.service.sdk.IContextDataSource;
import com.oplus.cast.service.sdk.MediaSource;

/* loaded from: classes7.dex */
public class OCContextDataSource extends IContextDataSource.Stub {
    private static final String TAG = "OCContextDataSource";
    private xt4 mContextDataSource;

    @Override // com.oplus.cast.service.sdk.IContextDataSource
    public MediaSource getNextPhoto(MediaSource mediaSource, boolean z) {
        Log.e(TAG, "mContextDataSource is NULL");
        return null;
    }

    @Override // com.oplus.cast.service.sdk.IContextDataSource
    public MediaSource getPrevPhoto(MediaSource mediaSource, boolean z) {
        Log.e(TAG, "mContextDataSource is NULL");
        return null;
    }

    public void setContextDataSource(xt4 xt4) {
    }
}
