package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.fh0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: FavoritesAlbum.java */
/* loaded from: classes8.dex */
public final class q extends r {
    public static final String H = "is_favorite = 1  AND (invalid IN (0,4))";
    public String F = null;
    public Locale G = null;

    /* compiled from: FavoritesAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public a(int i, String str) {
            super(i, null, str, null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kyc
        public final List<Integer> c() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.k()));
            return arrayList;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return q.N0(this.b);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return super.f(new a(this.b, this.c));
        }
    }

    static {
        Pattern pattern = m65.f7057a;
    }

    public q(int i, Context context, fue fue, boolean z) {
        super(3, context, fue);
        this.C = new a(z1n.d(i, fue), u(!z));
    }

    public static String N0(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i & 3;
        if (i2 == 1) {
            sb.append("media_type = 1 AND ");
        } else if (i2 == 2) {
            sb.append("media_type = 3 AND ");
        } else if ((i & 256) != 0) {
            sb.append(gvc.s(zt4.f13129a));
            sb.append(" AND ");
        } else if ((i & 1024) != 0) {
            String str = dg2.f3253a;
            sb.append("(media_type != 3 AND mime_type != 'image/gif') AND ");
        }
        sb.append(H);
        return MediaSetUtils.a(i, sb.toString());
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        if (this.G != Locale.getDefault()) {
            this.G = Locale.getDefault();
            this.F = this.c.getResources().getString(R$string.base_filters_personal_favorites);
        }
        return this.F;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.k();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final int K() {
        int i;
        r.a aVar = this.C;
        if (aVar == null || (i = aVar.f) <= 0) {
            return 2;
        }
        return i;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "FavoritesAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        int i;
        r.a aVar = this.C;
        if (aVar == null || (i = aVar.f) <= 0) {
            i = 2;
        }
        return fh0.a(i, z);
    }
}
