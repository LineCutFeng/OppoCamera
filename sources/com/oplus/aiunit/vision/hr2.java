package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;

/* compiled from: CShotPictureAlbum.java */
/* loaded from: classes8.dex */
public final class hr2 extends r {
    public final tlc F = new tlc();
    public final String G = this.c.getResources().getString(R$string.common_tab_camera);

    /* compiled from: CShotPictureAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public long i;

        public a() {
            super(0, null, "", null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return "cshot_id = " + this.i;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.i = this.i;
            return super.f(aVar);
        }

        public a(long j, String str) {
            super(0, null, str, null);
            this.i = j;
        }
    }

    public hr2(Context context, fue fue) {
        super(3, context, fue);
        this.C = new a(Long.parseLong(fue.b), u(true));
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.G;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        long j = this.f13572a;
        tlc tlc = this.F;
        if (j != tlc.f10402a || i < (i3 = tlc.b) || i + i2 > i3 + tlc.c) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int i4 = i - tlc.b;
            int min = Math.min(i2, tlc.c - i4) + i4;
            ArrayList arrayList = tlc.d;
            ArrayList arrayList2 = new ArrayList();
            while (i4 < min) {
                arrayList2.add((qlc) arrayList.get(i4));
                i4++;
            }
            return arrayList2;
        }
        if (i2 <= 1000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return super.M(i, i2);
        }
        int max = Math.max(0, i - 500);
        int[] iArr = {max, Math.max(i2, 1000) + max};
        long j2 = this.f13572a;
        int i5 = iArr[0];
        List<qlc> M = super.M(i5, iArr[1]);
        int min2 = Math.min(M.size(), 1000);
        ArrayList arrayList3 = new ArrayList();
        for (int i6 = 0; i6 < min2; i6++) {
            arrayList3.add(M.get(i6));
        }
        tlc.d = arrayList3;
        tlc.f10402a = j2;
        tlc.b = i5;
        int size = arrayList3.size();
        tlc.c = size;
        int i7 = i - tlc.b;
        int min3 = Math.min(i2, size - i7) + i7;
        ArrayList arrayList4 = tlc.d;
        ArrayList arrayList5 = new ArrayList();
        while (i7 < min3) {
            arrayList5.add((qlc) arrayList4.get(i7));
            i7++;
        }
        return arrayList5;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "CShotPictureAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return 1029;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        if (z) {
            return "_data ASC";
        }
        return "_data DESC";
    }
}
