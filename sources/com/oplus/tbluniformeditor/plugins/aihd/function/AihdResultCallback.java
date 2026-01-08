package com.oplus.tbluniformeditor.plugins.aihd.function;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import kotlin.Metadata;

/* compiled from: AihdResultCallback.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J(\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH&¨\u0006\u000e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/function/AihdResultCallback;", "", "onCompleted", "", "optimizedBitmap", "Landroid/graphics/Bitmap;", "onLoadFailed", "errorCode", "", UploadParams.Response.REFUSED_TYPE, "message", "", "onProgressUpdate", "progress", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface AihdResultCallback {

    /* compiled from: AihdResultCallback.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onLoadFailed$default(AihdResultCallback aihdResultCallback, int i, int i2, String str, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 0;
                }
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                if ((i3 & 4) != 0) {
                    str = null;
                }
                aihdResultCallback.onLoadFailed(i, i2, str);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoadFailed");
        }
    }

    void onCompleted(Bitmap bitmap);

    void onLoadFailed(int i, int i2, String str);

    void onProgressUpdate(int i);
}
