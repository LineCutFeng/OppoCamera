package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.jdd;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiThumbnailTask.kt */
/* loaded from: classes8.dex */
public final class hdd implements ecb<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kdd f5029a;
    public final /* synthetic */ qlc b;
    public final /* synthetic */ StyleData c;
    public final /* synthetic */ Function3<pxa<Bitmap>, qlc, Integer, Unit> d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Function1<ecb<Bitmap>, Unit> f;

    public hdd(kdd kdd, qlc qlc, StyleData styleData, Function3 function3, int i, jdd.a aVar) {
        this.f5029a = kdd;
        this.b = qlc;
        this.c = styleData;
        this.d = function3;
        this.e = i;
        this.f = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.ecb
    public final Bitmap e(fcb fcb) {
        pxa<Bitmap> pxa;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        int i = this.e;
        kdd kdd = this.f5029a;
        qi8.e(new fdd(i, kdd));
        boolean isCancelled = fcb.isCancelled();
        qlc qlc = this.b;
        if (isCancelled) {
            kg8.c("MultiThumbnailTask", 3, new gdd(i, kdd));
            pxa = null;
        } else {
            pxa = kdd.e(qlc, this.c);
        }
        this.d.invoke(pxa, qlc, Integer.valueOf(i));
        qi8.g();
        this.f.invoke(this);
        if (pxa != null) {
            return pxa.f8733a;
        }
        return null;
    }
}
