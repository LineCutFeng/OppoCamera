package com.oplus.gallery.albumsetpage.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.oplus.aiunit.vision.iz5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.map.DynamicMapCover;
import com.oplus.gallery.framework.abilities.map.LatLng;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DynamicMapCover.kt */
/* loaded from: classes8.dex */
public final class a implements DynamicMapCover.a {
    @Override // com.oplus.gallery.albumsetpage.map.DynamicMapCover.a
    public final void a(LatLng latLng, Bitmap bitmap) {
        boolean z;
        Intrinsics.checkNotNullParameter(latLng, "position");
        kg8.c("DynamicMapCover", 3, new iz5(latLng, bitmap));
        if (bitmap == null || bitmap.isRecycled()) {
            z = false;
        } else {
            z = true;
        }
        if (!Double.isNaN(latLng.getLatitude()) && !Double.isNaN(latLng.getLongitude()) && z) {
            boolean z2 = DynamicMapCover.p;
            Uri parse = Uri.parse("content://com.oplus.gallery.database.provider.gallery/dynamic_map_cover");
            Intrinsics.checkNotNull(parse);
            Uri build = parse.buildUpon().appendPath("position").appendQueryParameter("lat", String.valueOf(latLng.getLatitude())).appendQueryParameter("lng", String.valueOf(latLng.getLongitude())).build();
            kg8.b("DynamicMapCover", 3, " notify uri " + build);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            context.getContentResolver().notifyChange(build, null);
        }
    }
}
