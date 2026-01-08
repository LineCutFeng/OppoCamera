package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.content.res.ResourcesCompat;
import java.io.InputStream;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: BitmapLoadUtil.kt */
@SourceDebugExtension({"SMAP\nBitmapLoadUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapLoadUtil.kt\ncom/oplus/gallery/foundation/util/graphic/BitmapLoadUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1#2:159\n*E\n"})
/* loaded from: classes9.dex */
public final class p42 {
    @JvmStatic
    public static final Bitmap a(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = oya.c(options.outWidth, options.outHeight, i, i2, false);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    @JvmStatic
    public static final Bitmap b(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        InputStream open = context.getAssets().open(str);
        try {
            th = null;
            return BitmapFactory.decodeStream(open);
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    @JvmStatic
    public static final Bitmap c(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "pluginName");
        Drawable e = e(context, str, str2);
        if (e == null) {
            return null;
        }
        Bitmap j = w52.j(e.getIntrinsicWidth(), e.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(j);
        e.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        e.draw(canvas);
        return j;
    }

    @JvmStatic
    public static final BitmapDrawable d(Context context, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.o("BitmapLoadUtil", "getDrawableByAssetPath # path is null.", null);
            return null;
        }
        Bitmap b = b(context, str);
        if (b != null) {
            return new BitmapDrawable(context.getResources(), b);
        }
        return null;
    }

    @JvmStatic
    @SuppressLint({"DiscouragedApi"})
    public static final Drawable e(Context context, String str, String str2) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(str2, "pluginName");
        int identifier = context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        if (identifier == 0) {
            if (str2.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Resources resources = context.getResources();
                identifier = resources.getIdentifier(str, "drawable", context.getPackageName() + FilenameUtils.EXTENSION_SEPARATOR + str2);
            }
        }
        if (identifier == 0) {
            return null;
        }
        return ResourcesCompat.getDrawable(context.getResources(), identifier, null);
    }
}
