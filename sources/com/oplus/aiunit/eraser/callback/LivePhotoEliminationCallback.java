package com.oplus.aiunit.eraser.callback;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public interface LivePhotoEliminationCallback {

    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onFinished$default(LivePhotoEliminationCallback livePhotoEliminationCallback, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = null;
                }
                livePhotoEliminationCallback.onFinished(str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onFinished");
        }
    }

    boolean onDataAvailable(Bitmap bitmap, String str, int i, int i2);

    void onError(int i, String str);

    void onFinished(String str);

    boolean onStart(String str);

    void onStop();
}
