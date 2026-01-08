package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MarkerThumbnailJob.kt */
/* loaded from: classes9.dex */
public final class q9c implements ecb<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final r7c f8877a;
    public final rxi b;
    public final dka c;

    public q9c(r7c r7c, int i, dka dka) {
        Intrinsics.checkNotNullParameter(r7c, "mapMediaItem");
        rxi rxi = new rxi(i, 0, 0, null, null, null, 62);
        Intrinsics.checkNotNullParameter(r7c, "mapMediaItem");
        Intrinsics.checkNotNullParameter(rxi, "resourceGetOptions");
        this.f8877a = r7c;
        this.b = rxi;
        this.c = dka;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Bitmap e(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        StringBuilder sb = new StringBuilder("call resourceAbility ");
        dka dka = this.c;
        sb.append(dka);
        kg8.b("MarkerThumbnailJob", 3, sb.toString());
        if (dka != null) {
            r7c r7c = this.f8877a;
            fue fue = r7c.f;
            if (fue == null) {
                kg8.l("MarkerThumbnailJob", 3, "call item " + r7c + " input path null, return ", null);
                return null;
            }
            sxi b = txi.b(fwb.i(fue, true, false));
            if (b != null) {
                pxa a2 = dka.a.a(dka, b, this.b, null, 12);
                if (a2 != null) {
                    return (Bitmap) a2.f8733a;
                }
                return null;
            }
            kg8.o("MarkerThumbnailJob", "call, fail to create ResourceKey", null);
            return null;
        }
        kg8.o("MarkerThumbnailJob", "call, fail to load resourcing ability", null);
        return null;
    }
}
