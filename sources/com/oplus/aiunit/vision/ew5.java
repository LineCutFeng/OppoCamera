package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DrawableResUtil.kt */
@SourceDebugExtension({"SMAP\nDrawableResUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawableResUtil.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/DrawableResUtilKt\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,40:1\n46#2,3:41\n*S KotlinDebug\n*F\n+ 1 DrawableResUtil.kt\ncom/oplus/gallery/videoeditorpage/video/business/track/util/DrawableResUtilKt\n*L\n33#1:41,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ew5 {
    public static final Bitmap a(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        VectorDrawableCompat create = VectorDrawableCompat.create(context.getResources(), i, context.getTheme());
        if (create == null) {
            kg8.K("DrawableResUtil", "getOrLog: Failed to load vector drawable is null.", null);
            create = null;
        }
        if (create == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(create.getIntrinsicWidth(), create.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        create.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        create.draw(canvas);
        return createBitmap;
    }
}
