package com.oplus.tbluniformeditor.plugins.airepair.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.eraser.client.ImageDeblurClient;
import com.oplus.aiunit.eraser.data.DebluringResult;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DeblurClient.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0006\u0010\u0011\u001a\u00020\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeblurClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/oplus/aiunit/eraser/client/ImageDeblurClient;", "getClient", "()Lcom/oplus/aiunit/eraser/client/ImageDeblurClient;", "client$delegate", "Lkotlin/Lazy;", "deblurImage", "Lcom/oplus/aiunit/eraser/data/DebluringResult;", "image", "Landroid/graphics/Bitmap;", "release", "", Action.LIFE_CIRCLE_VALUE_STOP, "Companion", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeblurClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeblurClient.kt\ncom/oplus/tbluniformeditor/plugins/airepair/client/DeblurClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
/* loaded from: classes2.dex */
public final class DeblurClient {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DeblurClient";
    private static final int TIME_OUT = 30;
    private final Lazy client$delegate;

    /* compiled from: DeblurClient.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeblurClient$Companion;", "", "()V", "TAG", "", "TIME_OUT", "", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeblurClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.client$delegate = LazyKt.lazy(new Function0<ImageDeblurClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.airepair.client.DeblurClient$client$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageDeblurClient invoke() {
                return new ImageDeblurClient(this.$context);
            }
        });
    }

    private final ImageDeblurClient getClient() {
        return (ImageDeblurClient) this.client$delegate.getValue();
    }

    public final DebluringResult deblurImage(Bitmap bitmap) {
        Object obj;
        ColorSpace colorSpace;
        Integer num;
        Integer num2;
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap bitmap4;
        Bitmap bitmap5;
        Intrinsics.checkNotNullParameter(bitmap, "image");
        ColorSpace colorSpace2 = bitmap.getColorSpace();
        cj0.c(TAG, "[deblurImage] start colorSpace:" + colorSpace2);
        DebluringResult debluringResult = null;
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            DebluringResult process = getClient().process(bitmap, 30);
            StringBuilder sb = new StringBuilder("[deblurImage] cost time:");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms, colorSpace:");
            if (process == null || (bitmap5 = process.getBitmap()) == null) {
                colorSpace = null;
            } else {
                colorSpace = bitmap5.getColorSpace();
            }
            sb.append(colorSpace);
            sb.append(",result:");
            sb.append(process);
            sb.append("result:");
            sb.append(process);
            sb.append(", bitmap width:");
            if (process == null || (bitmap4 = process.getBitmap()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(bitmap4.getWidth());
            }
            sb.append(num);
            sb.append(", bitmap height:");
            if (process == null || (bitmap3 = process.getBitmap()) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(bitmap3.getHeight());
            }
            sb.append(num2);
            cj0.c(TAG, sb.toString());
            if (!(colorSpace2 == null || process == null || (bitmap2 = process.getBitmap()) == null)) {
                bitmap2.setColorSpace(colorSpace2);
            }
            obj = Result.m99constructorimpl(process);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            cj0.f(TAG, "[deblurImage] error", r9);
        }
        if (!Result.m105isFailureimpl(obj)) {
            debluringResult = obj;
        }
        return debluringResult;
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
            cj0.f(TAG, "[release] error", r2);
        }
    }

    public final void stop() {
        Object obj;
        cj0.c(TAG, "[stop]");
        try {
            Result.Companion companion = Result.Companion;
            getClient().stopProcess();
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
