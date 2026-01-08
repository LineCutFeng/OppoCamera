package com.oplus.tbluniformeditor.plugins.aihd.engine;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Triple;

/* compiled from: IAihdEngine.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H\u0016JL\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¨\u0006\u0012"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aihd/engine/IAihdEngine;", "Ljava/io/Closeable;", "cancelProcess", "", "close", "startOptimized", "bitmap", "Landroid/graphics/Bitmap;", "telephoto", "", "upParams", "Lkotlin/Triple;", "", UploadParams.Request.IS_FROM_CAMERA, "", "productId", "", "iso", "libaihdplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public interface IAihdEngine extends Closeable {
    void cancelProcess();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void startOptimized(Bitmap bitmap, float f, Triple<Float, Integer, Integer> triple, boolean z, String str, String str2);

    /* compiled from: IAihdEngine.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void close(IAihdEngine iAihdEngine) {
        }
    }
}
