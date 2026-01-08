package com.oplus.tbluniformeditor.plugins.airepair.client;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.eraser.client.ImageDeReflectionClient;
import com.oplus.aiunit.eraser.data.DeReflectionResult;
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

/* compiled from: DeReflectionClient.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0007J\u0006\u0010\u0011\u001a\u00020\u0010R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeReflectionClient;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "client", "Lcom/oplus/aiunit/eraser/client/ImageDeReflectionClient;", "getClient", "()Lcom/oplus/aiunit/eraser/client/ImageDeReflectionClient;", "client$delegate", "Lkotlin/Lazy;", "deReflectionImage", "Lcom/oplus/aiunit/eraser/data/DeReflectionResult;", "image", "Landroid/graphics/Bitmap;", "release", "", Action.LIFE_CIRCLE_VALUE_STOP, "Companion", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeReflectionClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeReflectionClient.kt\ncom/oplus/tbluniformeditor/plugins/airepair/client/DeReflectionClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
/* loaded from: classes2.dex */
public final class DeReflectionClient {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DeReflectionClient";
    private static final int TIME_OUT = 30;
    private final Lazy client$delegate;

    /* compiled from: DeReflectionClient.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/airepair/client/DeReflectionClient$Companion;", "", "()V", "TAG", "", "TIME_OUT", "", "libairepairplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public DeReflectionClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.client$delegate = LazyKt.lazy(new Function0<ImageDeReflectionClient>(context) { // from class: com.oplus.tbluniformeditor.plugins.airepair.client.DeReflectionClient$client$2
            final /* synthetic */ Context $context;

            {
                this.$context = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ImageDeReflectionClient invoke() {
                return new ImageDeReflectionClient(this.$context);
            }
        });
    }

    private final ImageDeReflectionClient getClient() {
        return (ImageDeReflectionClient) this.client$delegate.getValue();
    }

    public final DeReflectionResult deReflectionImage(Bitmap bitmap) {
        Object obj;
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bitmap, "image");
        cj0.c(TAG, "[deReflectionImage] start, colorSpace:" + bitmap.getColorSpace());
        ColorSpace colorSpace = bitmap.getColorSpace();
        try {
            Result.Companion companion = Result.Companion;
            long currentTimeMillis = System.currentTimeMillis();
            DeReflectionResult process = getClient().process(bitmap, 30);
            cj0.c(TAG, "[deReflectionImage] cost time:" + (System.currentTimeMillis() - currentTimeMillis) + "ms, result:" + process + ", colorSpace:" + colorSpace);
            if (!(colorSpace == null || process == null || (bitmap2 = process.getBitmap()) == null)) {
                bitmap2.setColorSpace(colorSpace);
            }
            obj = Result.m99constructorimpl(process);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r8 = Result.m102exceptionOrNullimpl(obj);
        if (r8 != null) {
            cj0.f(TAG, "[deReflectionImage] error", r8);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (DeReflectionResult) obj;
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
