package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.tkj;
import java.util.HashMap;
import java.util.List;

/* compiled from: SearchRecommendAlbum.java */
/* loaded from: classes8.dex */
public final class ikj extends tkj {
    public final HashMap F = new HashMap();

    /* compiled from: SearchRecommendAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends tkj.a {
        public a(String str) {
            super(str, " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC");
        }

        @Override // com.oplus.aiunit.vision.tkj.a, com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return super.f(new a(this.i));
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return "date_modified DESC, local_media._id DESC";
        }
    }

    public ikj(Context context, fue fue) {
        super(context, fue);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        s6o.b();
        HashMap hashMap = this.F;
        hashMap.clear();
        List<qlc> M = super.M(i, i2);
        for (qlc qlc : M) {
            hashMap.put(Long.valueOf((long) qlc.z()), qlc);
        }
        return M;
    }

    @Override // com.oplus.aiunit.vision.tkj, com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "SearchRecommendAlbum";
    }
}
