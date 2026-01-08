package com.oplus.gallery.business_lib.model.data.local.set;

import android.content.Context;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: EnhanceTextAlbum.java */
/* loaded from: classes8.dex */
public final class p extends r {
    public String F;
    public Locale G;

    /* compiled from: EnhanceTextAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public a(int i, String str) {
            super(i, null, str, null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kyc
        public final List<Integer> c() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(pr4.i()));
            return arrayList;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return MediaSetUtils.a(this.b, "tagflags > 0  AND media_type = 1 AND tagflags&4096 = 4096");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return super.f(new a(this.b, this.c));
        }
    }

    public p(Context context, fue fue, boolean z) {
        super(3, context, fue);
        this.C = new a(z1n.d(1, fue), u(true ^ z));
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        Locale a2 = xxb.a(zt4.f13129a);
        if (this.G != a2) {
            this.G = a2;
            this.F = this.c.getResources().getString(R$string.model_enhance_text);
        }
        return this.F;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final int J() {
        return pr4.i();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "EnhanceTextAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() | 2147483648L;
    }
}
