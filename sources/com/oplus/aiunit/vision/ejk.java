package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.oplus.gallery.business_lib.cache.CacheType;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedThumbnailImageRequest.kt */
@SourceDebugExtension({"SMAP\nSharedThumbnailImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedThumbnailImageRequest.kt\ncom/oplus/gallery/business_lib/cache/imagerequest/SharedThumbnailImageRequest\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes8.dex */
public final class ejk implements ecb<dsa> {

    /* renamed from: a  reason: collision with root package name */
    public final djk f3715a;
    public final int b;

    public ejk(rxi rxi, djk djk) {
        Intrinsics.checkNotNullParameter(rxi, "options");
        Intrinsics.checkNotNullParameter(djk, "mediaItem");
        this.f3715a = djk;
        this.b = rxi.f9686a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final dsa e(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        fue fue = this.f3715a.b;
        Intrinsics.checkNotNullExpressionValue(fue, "getPath(...)");
        ora ora = new ora(fue, CacheType.IMAGE_BLOB_CACHE, 1, 0);
        ai2 a2 = bi2.a(0);
        try {
            dsa dsa = null;
            if (bl5.g(ora, a2)) {
                byte[] bArr = a2.c;
                int i = a2.b;
                int i2 = a2.f1940a;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inPreferredConfig = w85.f11599a;
                Unit unit = Unit.INSTANCE;
                Bitmap f = q64.f(fcb, bArr, i, i2, options, m6m.e(this.b), this.b);
                if (f != null) {
                    dsa = new dsa(f, null);
                }
            }
            return dsa;
        } finally {
            bi2.c(a2);
        }
    }
}
