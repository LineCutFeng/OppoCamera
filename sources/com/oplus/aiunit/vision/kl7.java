package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n8h;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: ExtIdsPictureAlbum.java */
/* loaded from: classes8.dex */
public final class kl7 extends n8h {
    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtIdsPictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    /* compiled from: ExtIdsPictureAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements n8h.a {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f6369a;

        public a(List<String> list) {
            this.f6369a = list;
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
            return m65.E(GalleryOpenProvider.COLUMN_MEDIA_ID, this.f6369a);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            ArrayList arrayList = new ArrayList();
            a aVar = new a(arrayList);
            arrayList.clear();
            arrayList.addAll(this.f6369a);
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String g() {
            Pattern pattern = m65.f7057a;
            StringBuilder sb = new StringBuilder();
            sb.append(m65.p("_id", this.f6369a));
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
