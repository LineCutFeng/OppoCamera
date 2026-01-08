package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.b1m;
import com.oplus.aiunit.vision.w2d;
import java.io.InputStream;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: classes5.dex */
public final class ync implements w2d<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12630a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f12631a;

        public a(Context context) {
            this.f12631a = context;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(pcd pcd) {
            return new ync(this.f12631a);
        }
    }

    public ync(Context context) {
        this.f12630a = context.getApplicationContext();
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    @Nullable
    public final w2d.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        boolean z;
        Uri uri2 = uri;
        boolean z2 = true;
        if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Long l = (Long) uie.c(kcn.d);
            if (l == null || l.longValue() != -1) {
                z2 = false;
            }
            if (z2) {
                isd isd = new isd(uri2);
                Context context = this.f12630a;
                return new w2d.a<>(isd, b1m.c(context, uri2, new b1m.b(context.getContentResolver())));
            }
        }
        return null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (!oa5.d(uri2) || !uri2.getPathSegments().contains("video")) {
            return false;
        }
        return true;
    }
}
