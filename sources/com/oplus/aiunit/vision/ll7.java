package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n8h;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ExtLocalIdsPictureAlbum.java */
/* loaded from: classes8.dex */
public final class ll7 extends n8h {
    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtLocalIdsPictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    /* compiled from: ExtLocalIdsPictureAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements n8h.a {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f6824a;
        public final List<String> b;

        public a(ArrayList arrayList, ArrayList arrayList2) {
            this.f6824a = arrayList;
            this.b = arrayList2;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String a() {
            return "datetaken DESC, _id DESC";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 3;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            StringBuilder sb = new StringBuilder();
            sb.append(m65.E("_id", this.b));
            if (sb.length() > 0) {
                sb.append(" AND ");
            }
            sb.append("media_type");
            sb.append(" IN ");
            sb.append("(");
            sb.append(1);
            sb.append(",");
            sb.append(3);
            sb.append(")");
            return sb.toString();
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            return new a(new ArrayList(this.f6824a), new ArrayList(this.b));
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String g() {
            StringBuilder sb = new StringBuilder();
            sb.append(m65.p("_id", this.f6824a));
            if (sb.length() > 0) {
                sb.append(" AND ");
            }
            sb.append("media_type");
            sb.append(" IN ");
            sb.append("(");
            sb.append(1);
            sb.append(",");
            sb.append(3);
            sb.append(")");
            return sb.toString();
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return qwb.h0();
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }
}
