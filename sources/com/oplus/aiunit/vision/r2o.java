package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.widgetlib.provider.GalleryCardWidgetProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WidgetImageFileCacheService.kt */
/* loaded from: classes11.dex */
public final class r2o extends jp1<Uri, Bitmap> {
    public static final r2o b = new r2o();
    public static final int c = 50;
    public static final long d = 104857600;
    public static final int e = 5000;

    public static Uri c(tt7 tt7) {
        GalleryCardWidgetProvider.Companion.getClass();
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        return Uri.parse("content://com.oplus.gallery.widget/widget_image_v2/" + tt7.j());
    }

    @Override // com.oplus.aiunit.vision.jp1
    public final tt7 b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new tt7(context.getFilesDir(), "widget_image");
    }
}
