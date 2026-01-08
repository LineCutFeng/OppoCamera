package com.oplus.tbluniformeditor.plugins.aieditpicture.client;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.meowai.client.CloudImageDeglareClient;
import com.oplus.aiunit.meowai.result.CloudImageDeglareResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.channel.client.data.Action;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DeglareClient.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002J\u001a\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\u0006\u0010\u0016\u001a\u00020\u0015R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeglareClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/oplus/aiunit/meowai/client/CloudImageDeglareClient;", "getClient", "()Lcom/oplus/aiunit/meowai/client/CloudImageDeglareClient;", "client$delegate", "Lkotlin/Lazy;", "deglareImage", "Lcom/oplus/aiunit/meowai/result/CloudImageDeglareResult;", "image", "Landroid/graphics/Bitmap;", "getSampleBitmap", "originBitmap", "getUpSampledBitmap", "resultBitmap", "targetBitmap", "release", "", Action.LIFE_CIRCLE_VALUE_STOP, "Companion", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class DeglareClient {
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_CODE = 0;
    private static final int DEFAULT_ERROR_CODE = -1;
    private static final int LENGTH_2K = 2048;
    private static final float SCALE_DEFAULT = 1.0f;
    private static final String TAG = "DeblurClient";
    private final Lazy client$delegate;

    /* compiled from: DeglareClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aieditpicture/client/DeglareClient$Companion;", "", "()V", "DEFAULT_CODE", "", "DEFAULT_ERROR_CODE", "LENGTH_2K", "SCALE_DEFAULT", "", "TAG", "", "libaieditpictureplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes12.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeglareClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.client$delegate = LazyKt.lazy(new Function0<CloudImageDeglareClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.aieditpicture.client.DeglareClient$client$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final CloudImageDeglareClient invoke() {
                return new CloudImageDeglareClient(this.$context);
            }
        });
    }

    private final CloudImageDeglareClient getClient() {
        return (CloudImageDeglareClient) this.client$delegate.getValue();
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

    public final CloudImageDeglareResult deglareImage(Bitmap bitmap) {
        cj0.c(TAG, "[deglareImage]");
        if (bitmap != null) {
            try {
                Result.Companion companion = Result.Companion;
                return getClient().process(bitmap);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Object r2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                Throwable r3 = Result.m102exceptionOrNullimpl(r2);
                if (r3 != null) {
                    cj0.f(TAG, "[deglareImage] error", r3);
                }
                Result.m98boximpl(r2);
            }
        }
        return new CloudImageDeglareResult();
    }

    @WorkerThread
    public final void release() {
        Object obj;
        cj0.c(TAG, "[release]");
        try {
            Result.Companion companion = Result.Companion;
            getClient().stopAndClear();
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
            getClient().stop();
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
