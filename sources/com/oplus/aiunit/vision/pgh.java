package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rgh;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiScanner.kt */
/* loaded from: classes9.dex */
public final class pgh implements rgh.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ogh f8498a;

    /* compiled from: PoiScanner.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onScan, poi scan end";
        }
    }

    public pgh(ogh ogh) {
        this.f8498a = ogh;
    }

    @Override // com.oplus.aiunit.vision.rgh.a
    public final void a() {
        kg8.c("GalleryScan.PoiScanner", 3, a.INSTANCE);
        ogh ogh = this.f8498a;
        rgh rgh = ogh.b;
        rgh.h.clear();
        ifh ifh = rgh.e;
        if (ifh != null) {
            ifh.b.clear();
        }
        rgh.i.clear();
        ogh.b(null, false);
    }

    @Override // com.oplus.aiunit.vision.rgh.a
    public final boolean b() {
        ogh ogh = this.f8498a;
        ogh.a(ogh, ogh.b.k + 0);
        return ogh.isAllowContinueScan(0, Integer.MAX_VALUE, true);
    }
}
