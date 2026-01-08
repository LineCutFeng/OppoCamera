package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.framework.abilities.map.LatLng;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapCoverBitmapCache.kt */
/* loaded from: classes8.dex */
public final class b7c {

    /* renamed from: a  reason: collision with root package name */
    public static final b7c f2238a = new b7c();
    public static final LinkedHashMap b = new LinkedHashMap();
    public static Bitmap c;
    public static LatLng d;
    public static boolean e;

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        e = COUIDarkModeUtil.isNightMode(context);
    }

    public static Bitmap a() {
        Object obj;
        Context context = zt4.f13129a;
        Bitmap bitmap = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean isNightMode = COUIDarkModeUtil.isNightMode(context);
        if (e != isNightMode) {
            e = isNightMode;
            Bitmap bitmap2 = c;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            c = null;
        }
        if (c == null) {
            try {
                Result.Companion companion = Result.Companion;
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                Resources resources = context2.getResources();
                int e2 = m6m.e(m6m.d(resources.getDimensionPixelOffset(R$dimen.label_album_set_item_cover_width)));
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                options.inScaled = false;
                int i = R$drawable.map_entrance;
                BitmapFactory.decodeResource(resources, i, options);
                options.inSampleSize = oya.c(options.outWidth, options.outHeight, e2, e2, false);
                options.inJustDecodeBounds = false;
                obj = Result.m99constructorimpl(BitmapFactory.decodeResource(resources, i, options));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.l("DynamicMapCoverBitmapCache", 3, "defaultCover init failed", r1);
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap = obj;
            }
            c = bitmap;
        }
        return c;
    }
}
