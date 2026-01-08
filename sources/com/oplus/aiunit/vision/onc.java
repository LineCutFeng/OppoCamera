package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.b1m;
import com.oplus.aiunit.vision.w2d;
import java.io.InputStream;

/* compiled from: MediaStoreImageThumbLoader.java */
/* loaded from: classes5.dex */
public final class onc implements w2d<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8125a;

    /* compiled from: MediaStoreImageThumbLoader.java */
    /* loaded from: classes5.dex */
    public static class a implements x2d<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        public final Context f8126a;

        public a(Context context) {
            this.f8126a = context;
        }

        @Override // com.oplus.aiunit.vision.x2d
        @NonNull
        public final w2d<Uri, InputStream> d(pcd pcd) {
            return new onc(this.f8126a);
        }
    }

    public onc(Context context) {
        this.f8125a = context.getApplicationContext();
    }

    /* Return type fixed from 'com.oplus.aiunit.vision.w2d$a' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, int, int, com.oplus.aiunit.vision.uie] */
    @Override // com.oplus.aiunit.vision.w2d
    public final w2d.a<InputStream> a(@NonNull Uri uri, int i, int i2, @NonNull uie uie) {
        boolean z;
        Uri uri2 = uri;
        if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return null;
        }
        isd isd = new isd(uri2);
        Context context = this.f8125a;
        return new w2d.a<>(isd, b1m.c(context, uri2, new b1m.a(context.getContentResolver())));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.w2d
    public final boolean b(@NonNull Uri uri) {
        Uri uri2 = uri;
        if (!oa5.d(uri2) || uri2.getPathSegments().contains("video")) {
            return false;
        }
        return true;
    }
}
