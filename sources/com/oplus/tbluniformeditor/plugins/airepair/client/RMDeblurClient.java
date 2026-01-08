package com.oplus.tbluniformeditor.plugins.airepair.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.meowai.client.CloudImageSharpenClient;
import com.oplus.aiunit.meowai.client.ImageSharpenClient;
import com.oplus.aiunit.meowai.result.CloudImageSharpenResult;
import com.oplus.aiunit.vision.aeb;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import com.oplus.channel.client.data.Action;
import com.oplus.tbluniformeditor.plugins.airepair.bean.SharpenImageResultData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RMDeblurClient.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000  2\u00020\u0001:\u0002 !B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J\u001a\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0007J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u001f\u001a\u00020\u001cR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006\""}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cloudSharpenClient", "Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient;", "getCloudSharpenClient", "()Lcom/oplus/aiunit/meowai/client/CloudImageSharpenClient;", "cloudSharpenClient$delegate", "Lkotlin/Lazy;", "sharpenClient", "Lcom/oplus/aiunit/meowai/client/ImageSharpenClient;", "getSharpenClient", "()Lcom/oplus/aiunit/meowai/client/ImageSharpenClient;", "sharpenClient$delegate", "doDeblur", "Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient$RMDebulerResultData;", "image", "Landroid/graphics/Bitmap;", "isCloudType", "", "getSampleBitmap", "originBitmap", "getUpSampledBitmap", "resultBitmap", "targetBitmap", "release", "", "sharpenImageLocally", "sharpenImageRemotely", Action.LIFE_CIRCLE_VALUE_STOP, "Companion", "RMDebulerResultData", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRMDeblurClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RMDeblurClient.kt\ncom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes2.dex */
public final class RMDeblurClient {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_CODE = 0;
    private static final int DEFAULT_ERROR_CODE = -1;
    private static final int LENGTH_2K = 2048;
    private static final float SCALE_DEFAULT = 1.0f;
    private static final String TAG = "RMDeblurClient";
    private final Lazy cloudSharpenClient$delegate;
    private final Lazy sharpenClient$delegate;

    /* compiled from: RMDeblurClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient$Companion;", "", "()V", "DEFAULT_CODE", "", "DEFAULT_ERROR_CODE", "LENGTH_2K", "SCALE_DEFAULT", "", "TAG", "", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: RMDeblurClient.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/RMDeblurClient$RMDebulerResultData;", "", "resultImage", "Landroid/graphics/Bitmap;", "code", "", "specificCode", NotificationCompat.CATEGORY_MESSAGE, "", "(Landroid/graphics/Bitmap;IILjava/lang/String;)V", "getCode", "()I", "getMsg", "()Ljava/lang/String;", "getResultImage", "()Landroid/graphics/Bitmap;", "getSpecificCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class RMDebulerResultData {
        private final int code;
        private final String msg;
        private final Bitmap resultImage;
        private final int specificCode;

        public RMDebulerResultData(Bitmap bitmap, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.resultImage = bitmap;
            this.code = i;
            this.specificCode = i2;
            this.msg = str;
        }

        public static /* synthetic */ RMDebulerResultData copy$default(RMDebulerResultData rMDebulerResultData, Bitmap bitmap, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                bitmap = rMDebulerResultData.resultImage;
            }
            if ((i3 & 2) != 0) {
                i = rMDebulerResultData.code;
            }
            if ((i3 & 4) != 0) {
                i2 = rMDebulerResultData.specificCode;
            }
            if ((i3 & 8) != 0) {
                str = rMDebulerResultData.msg;
            }
            return rMDebulerResultData.copy(bitmap, i, i2, str);
        }

        public final Bitmap component1() {
            return this.resultImage;
        }

        public final int component2() {
            return this.code;
        }

        public final int component3() {
            return this.specificCode;
        }

        public final String component4() {
            return this.msg;
        }

        public final RMDebulerResultData copy(Bitmap bitmap, int i, int i2, String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            return new RMDebulerResultData(bitmap, i, i2, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RMDebulerResultData)) {
                return false;
            }
            RMDebulerResultData rMDebulerResultData = (RMDebulerResultData) obj;
            if (Intrinsics.areEqual(this.resultImage, rMDebulerResultData.resultImage) && this.code == rMDebulerResultData.code && this.specificCode == rMDebulerResultData.specificCode && Intrinsics.areEqual(this.msg, rMDebulerResultData.msg)) {
                return true;
            }
            return false;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final Bitmap getResultImage() {
            return this.resultImage;
        }

        public final int getSpecificCode() {
            return this.specificCode;
        }

        public int hashCode() {
            int i;
            Bitmap bitmap = this.resultImage;
            if (bitmap == null) {
                i = 0;
            } else {
                i = bitmap.hashCode();
            }
            return this.msg.hashCode() + l65.a(this.specificCode, l65.a(this.code, i * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("RMDebulerResultData(resultImage=");
            sb.append(this.resultImage);
            sb.append(", code=");
            sb.append(this.code);
            sb.append(", specificCode=");
            sb.append(this.specificCode);
            sb.append(", msg=");
            return q15.a(sb, this.msg, ')');
        }
    }

    public RMDeblurClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.sharpenClient$delegate = LazyKt.lazy(new Function0<ImageSharpenClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.airepair.client.RMDeblurClient$sharpenClient$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageSharpenClient invoke() {
                return new ImageSharpenClient(this.$context);
            }
        });
        this.cloudSharpenClient$delegate = LazyKt.lazy(new Function0<CloudImageSharpenClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.airepair.client.RMDeblurClient$cloudSharpenClient$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final CloudImageSharpenClient invoke() {
                return new CloudImageSharpenClient(this.$context);
            }
        });
    }

    private final CloudImageSharpenClient getCloudSharpenClient() {
        return (CloudImageSharpenClient) this.cloudSharpenClient$delegate.getValue();
    }

    private final Bitmap getSampleBitmap(Bitmap bitmap) {
        float f;
        boolean z;
        float width = (float) bitmap.getWidth();
        float height = (float) bitmap.getHeight();
        float max = Math.max(height, width);
        if (max > 2048.0f) {
            f = ((float) 2048) / max;
        } else {
            f = 1.0f;
        }
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            cj0.c(TAG, "[getSampleBitmap] scale == 1");
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.round(width * f), Math.round(height * f), true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(origi…map, width, height, true)");
        return createScaledBitmap;
    }

    private final ImageSharpenClient getSharpenClient() {
        return (ImageSharpenClient) this.sharpenClient$delegate.getValue();
    }

    private final Bitmap getUpSampledBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null) {
            return bitmap2;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        if (width == width2 && height == height2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width2, height2, true);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(resul…idth, targetHeight, true)");
        return createScaledBitmap;
    }

    private final RMDebulerResultData sharpenImageLocally(Bitmap bitmap) {
        Object obj;
        long currentTimeMillis;
        Bitmap process;
        ColorSpace colorSpace = bitmap.getColorSpace();
        RMDebulerResultData rMDebulerResultData = null;
        try {
            Result.Companion companion = Result.Companion;
            currentTimeMillis = System.currentTimeMillis();
            process = getSharpenClient().process(getSampleBitmap(bitmap));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (process == null) {
            return null;
        }
        cj0.c(TAG, "[sharpenImageLocally] cost time:" + (System.currentTimeMillis() - currentTimeMillis) + "ms, colorSpace:" + process.getColorSpace() + ",result:" + process + ", bitmap width:" + process.getWidth() + ", bitmap height:" + process.getHeight());
        if (colorSpace != null) {
            process.setColorSpace(colorSpace);
        }
        obj = Result.m99constructorimpl(new RMDebulerResultData(getUpSampledBitmap(process, bitmap), 0, 0, ""));
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            cj0.f(TAG, "[sharpenImage] error", r11);
        }
        if (!Result.m105isFailureimpl(obj)) {
            rMDebulerResultData = obj;
        }
        return rMDebulerResultData;
    }

    private final RMDebulerResultData sharpenImageRemotely(Bitmap bitmap) {
        Object obj;
        Integer num;
        Integer num2;
        SharpenImageResultData sharpenImageResultData;
        Bitmap bitmap2;
        String jsonStr;
        Bitmap img;
        Bitmap img2;
        Bitmap img3;
        ColorSpace colorSpace = bitmap.getColorSpace();
        RMDebulerResultData rMDebulerResultData = null;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            CloudImageSharpenResult process = getCloudSharpenClient().process(getSampleBitmap(bitmap));
            StringBuilder sb = new StringBuilder("[sharpenImageRemotely] cost time:");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms, result:");
            sb.append(process);
            sb.append(", bitmap width:");
            if (process == null || (img3 = process.getImg()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(img3.getWidth());
            }
            sb.append(num);
            sb.append(", bitmap height:");
            if (process == null || (img2 = process.getImg()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(img2.getHeight());
            }
            sb.append(num2);
            cj0.c(TAG, sb.toString());
            if (!(colorSpace == null || process == null || (img = process.getImg()) == null)) {
                img.setColorSpace(colorSpace);
            }
            if (process == null || (jsonStr = process.getJsonStr()) == null) {
                sharpenImageResultData = null;
            } else {
                sharpenImageResultData = (SharpenImageResultData) aeb.b.fromJson(jsonStr, (Class<Object>) SharpenImageResultData.class);
            }
            if (sharpenImageResultData == null) {
                sharpenImageResultData = new SharpenImageResultData(-1, -1, "");
            }
            if (process != null) {
                bitmap2 = process.getImg();
            } else {
                bitmap2 = null;
            }
            obj = Result.m99constructorimpl(new RMDebulerResultData(getUpSampledBitmap(bitmap2, bitmap), sharpenImageResultData.getCode(), sharpenImageResultData.getSpecificCode(), sharpenImageResultData.getMsg()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            cj0.f(TAG, "[sharpenImageRemotely] error", r11);
        }
        if (!Result.m105isFailureimpl(obj)) {
            rMDebulerResultData = obj;
        }
        return rMDebulerResultData;
    }

    public final RMDebulerResultData doDeblur(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "image");
        if (z) {
            return sharpenImageRemotely(bitmap);
        }
        return sharpenImageLocally(bitmap);
    }

    @WorkerThread
    public final void release() {
        Object obj;
        cj0.c(TAG, "[release]");
        try {
            Result.Companion companion = Result.Companion;
            getSharpenClient().stopAndClear();
            getCloudSharpenClient().stopAndClear();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            cj0.f(TAG, "[stop] error", r2);
        }
    }

    public final void stop() {
        Object obj;
        cj0.c(TAG, "[stop]");
        try {
            Result.Companion companion = Result.Companion;
            getSharpenClient().stop();
            getCloudSharpenClient().stop();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            cj0.f(TAG, "[stop] error", r2);
        }
    }
}
