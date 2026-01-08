package com.oplus.tbluniformeditor.plugins.imagequalityenhance.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.eraser.client.ImageQualityEnhancementClient;
import com.oplus.aiunit.eraser.data.ImageQualityEnhancementResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.vp1;
import com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImagePreprocess;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EnhanceClient.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J:\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0007J\b\u0010\u0019\u001a\u00020\u0014H\u0007R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/EnhanceClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/oplus/aiunit/eraser/client/ImageQualityEnhancementClient;", "getClient", "()Lcom/oplus/aiunit/eraser/client/ImageQualityEnhancementClient;", "client$delegate", "Lkotlin/Lazy;", "process", "Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/ImageQualityEnhanceResult;", "inBitmap", "Landroid/graphics/Bitmap;", "focalLen", "", "focalLen35MM", "digitalZoomRatio", "isRecommend", "", "id", "", "release", "", "stopProcess", "Companion", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnhanceClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnhanceClient.kt\ncom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/EnhanceClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* loaded from: classes2.dex */
public final class EnhanceClient {
    private static final int BITMAP_QUALITY = 80;
    public static final Companion Companion = new Companion(null);
    private static final float STROKE_WIDTH = 4.0f;
    private static final String TAG = "EnhanceClient";
    private final Lazy client$delegate;

    /* compiled from: EnhanceClient.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/client/EnhanceClient$Companion;", "", "()V", "BITMAP_QUALITY", "", "STROKE_WIDTH", "", "TAG", "", "dumpBitmapIfNeed", "", "debug", "", "bitmap", "Landroid/graphics/Bitmap;", "fileName", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void dumpBitmapIfNeed(boolean z, Bitmap bitmap, String str) {
            Intrinsics.checkNotNullParameter(str, "fileName");
            if (z) {
                File file = new File("/sdcard/DCIM/");
                th = null;
                if (!file.exists()) {
                    cj0.c(EnhanceClient.TAG, "dumpBitmap: create galleryIssueFilePath");
                    if (!file.mkdir()) {
                        cj0.f(EnhanceClient.TAG, "dumpBitmap: failed to mkdir!", th);
                    }
                }
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, eq.a(str, ".jpg")));
                if (bitmap != null) {
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }

        private Companion() {
        }
    }

    public EnhanceClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.client$delegate = LazyKt.lazy(new Function0<ImageQualityEnhancementClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.imagequalityenhance.client.EnhanceClient$client$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageQualityEnhancementClient invoke() {
                return new ImageQualityEnhancementClient(this.$context);
            }
        });
    }

    @JvmStatic
    public static final void dumpBitmapIfNeed(boolean z, Bitmap bitmap, String str) {
        Companion.dumpBitmapIfNeed(z, bitmap, str);
    }

    private final ImageQualityEnhancementClient getClient() {
        return (ImageQualityEnhancementClient) this.client$delegate.getValue();
    }

    @WorkerThread
    public final ImageQualityEnhanceResult process(Bitmap bitmap, double d, double d2, double d3, boolean z, String str) {
        ColorSpace colorSpace;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Intrinsics.checkNotNullParameter(bitmap, "inBitmap");
        Intrinsics.checkNotNullParameter(str, "id");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            ColorSpace colorSpace2 = bitmap.getColorSpace();
            cj0.c(TAG, "[process] start colorSpace:" + colorSpace2);
            Bitmap process = ImagePreprocess.INSTANCE.process(bitmap, z);
            ImageQualityEnhancementResult process2 = getClient().process(process, str, d, d2, d3);
            StringBuilder sb = new StringBuilder("process. bitmap size:");
            sb.append(process.getWidth());
            sb.append(" x ");
            sb.append(process.getHeight());
            sb.append(", id = ");
            sb.append(str);
            sb.append(", focalLen:");
            sb.append(d);
            sb.append(", focalLen35MM:");
            sb.append(d2);
            sb.append(", digitalZoomRatio: ");
            sb.append(d3);
            sb.append(" isRecommend:");
            sb.append(z);
            sb.append("  result = ");
            sb.append(process2);
            sb.append(", colorSpace:");
            if (process2 == null || (bitmap3 = process2.getBitmap()) == null) {
                colorSpace = null;
            } else {
                colorSpace = bitmap3.getColorSpace();
            }
            sb.append(colorSpace);
            sb.append(",  cost time = ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            cj0.c(TAG, sb.toString());
            if (!(colorSpace2 == null || process2 == null || (bitmap2 = process2.getBitmap()) == null)) {
                bitmap2.setColorSpace(colorSpace2);
            }
            return EnhanceClientKt.toLocalResult(process2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return null;
            }
            cj0.f(TAG, "process. throw = " + c.getMessage(), null);
            return null;
        }
    }

    @WorkerThread
    public final void release() {
        cj0.c(TAG, "[release]");
    }

    @WorkerThread
    public final boolean stopProcess() {
        cj0.c(TAG, "stopProcess.");
        try {
            Result.Companion companion = Result.Companion;
            getClient().stopProcess();
            return true;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c == null) {
                return false;
            }
            cj0.f(TAG, "stopProcess. throw = " + c.getMessage(), null);
            return false;
        }
    }
}
