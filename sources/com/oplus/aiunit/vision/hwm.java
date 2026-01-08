package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.mxm;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelAllAlbumSet.kt */
@SourceDebugExtension({"SMAP\nTravelAllAlbumSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelAllAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/travel/set/TravelAllAlbumSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1855#2,2:58\n*S KotlinDebug\n*F\n+ 1 TravelAllAlbumSet.kt\ncom/oplus/gallery/business_lib/model/data/travel/set/TravelAllAlbumSet\n*L\n37#1:58,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hwm extends dwm {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hwm(fue fue) {
        super(fue);
        Intrinsics.checkNotNullParameter(fue, "path");
        Z(dwm.s);
        fue.j(this);
        this.b = fue;
    }

    @Override // com.oplus.aiunit.vision.dwm, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "TravelAllAlbumSet";
    }

    @Override // com.oplus.aiunit.vision.uhc
    public final void h0() {
        mxm.f7372a.getClass();
        ArrayList j = mxm.j(null);
        this.r.clear();
        Uri[] uriArr = wvm.D;
        fue fue = c2l.c;
        Iterator it = j.iterator();
        while (it.hasNext()) {
            mxm.a aVar = (mxm.a) it.next();
            wvm i0 = i0(aVar, fue);
            if (i0 != null) {
                i0.a0();
                String str = aVar.f7373a;
                if (str != null) {
                    i0.z = str;
                }
                long j2 = aVar.b;
                long j3 = aVar.c;
                i0.A = j2;
                i0.B = j3;
                i0.E0(aVar.f, aVar.g, aVar.h);
                i0.C = aVar.e;
                this.r.add(i0);
            }
        }
    }
}
