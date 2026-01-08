package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: BurstCacheService.kt */
/* loaded from: classes8.dex */
public final class ch2 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ Uri $finalUri;
    final /* synthetic */ int $targetSize;
    final /* synthetic */ eh2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ch2(eh2 eh2, Uri uri, int i) {
        super(0);
        this.this$0 = eh2;
        this.$finalUri = uri;
        this.$targetSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Object obj;
        ParcelFileDescriptor d;
        eh2 eh2 = this.this$0;
        Uri uri = this.$finalUri;
        Intrinsics.checkNotNullExpressionValue(uri, "$finalUri");
        int i = this.$targetSize;
        String str = eh2.c;
        eh2.getClass();
        try {
            Result.Companion companion = Result.Companion;
            d = oc7.d(eh2.f3683a, uri, "r", "BurstCacheService");
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (d != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z = true;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFileDescriptor(d.getFileDescriptor(), null, options);
            Intrinsics.checkNotNullParameter(options, "options");
            kg8.i("FastCaptureBitmapResizeHelper", new vq7(i, options), 2);
            if (RangesKt.coerceAtLeast(options.outWidth, options.outHeight) <= i) {
                z = false;
            }
            if (z) {
                int c = oya.c(options.outWidth, options.outHeight, i, i, false);
                options.inSampleSize = c;
                kg8.c("BurstCacheService", 3, new wg2(c, i, options));
            }
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            Bitmap decodeFileDescriptor = BitmapFactory.decodeFileDescriptor(d.getFileDescriptor(), null, options);
            CloseableKt.closeFinally(d, null);
            return decodeFileDescriptor;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 == null) {
            return null;
        }
        kg8.s("BurstCacheService", 3, null, new xg2(r9), 4);
        return null;
    }
}
