package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import java.util.ArrayList;

/* compiled from: FilePathAlbum.java */
/* loaded from: classes8.dex */
public final class qv7 extends r {

    /* compiled from: FilePathAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public String i;
        public String j;

        public a() {
            super(3, null, null, null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return this.i;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.i = this.i;
            aVar.j = this.j;
            return super.f(aVar);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return this.j;
        }

        public a(int i, int i2, boolean z, ArrayList<String> arrayList) {
            super(i, null, null, null);
            String str;
            if (i2 != 0) {
                str = i2 != 1 ? i2 != 3 ? m65.y(z) : m65.x(z) : "_size DESC ,media_id DESC ";
            } else {
                str = "title,media_id DESC ";
            }
            this.j = str;
            StringBuilder sb = new StringBuilder();
            sb.append(m65.E("_data", arrayList));
            if (sb.length() > 0) {
                int i3 = this.b;
                if (i3 == 1) {
                    sb.append(" AND ");
                    sb.append("media_type");
                    sb.append(" = ");
                    sb.append(1);
                } else if (i3 == 2) {
                    sb.append(" AND ");
                    sb.append("media_type");
                    sb.append(" = ");
                    sb.append(3);
                }
            }
            this.i = sb.toString();
        }
    }

    public qv7(Context context, fue fue) {
        super(3, context, fue);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "FilePathAlbum";
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L & -36028797018963969L;
    }
}
