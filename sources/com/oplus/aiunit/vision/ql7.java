package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.n8h;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: ExtPathPictureAlbum.java */
/* loaded from: classes8.dex */
public final class ql7 extends n8h {
    @Override // com.oplus.aiunit.vision.n8h, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "ExtPathPictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L;
    }

    /* compiled from: ExtPathPictureAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements n8h.a {

        /* renamed from: a  reason: collision with root package name */
        public String f9044a;
        public String b;
        public String c;
        public String d;
        public int e;

        public a() {
            this.e = 3;
        }

        public static String c(int i) {
            StringBuilder sb = new StringBuilder(" AND media_type IN (");
            int i2 = i & 3;
            if (i2 == 1) {
                sb.append(1);
            } else if (i2 == 2) {
                sb.append(3);
            } else {
                sb.append("1,3");
            }
            sb.append(") AND _size > 0 ");
            return MediaSetUtils.a(i, sb.toString());
        }

        public static String h(String str) {
            return lda.b("bucket_id = ", str);
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String a() {
            return this.f9044a;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return this.c + c(this.e);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.e = this.e;
            aVar.c = this.c;
            aVar.b = this.b;
            aVar.f9044a = this.f9044a;
            aVar.d = this.d;
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.n8h.a
        public final String g() {
            return this.d + c(this.e);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return qwb.h0();
        }

        public a(String str) {
            this.e = 3;
            this.c = h(str);
            this.b = "date_modified DESC, local_media._id DESC";
            this.f9044a = "date_modified DESC, _id DESC";
            this.d = h(str);
        }

        public a(int i, int i2, String[] strArr, ArrayList arrayList) {
            this.e = 3;
            this.b = i2 != 0 ? i2 != 2 ? i2 != 7 ? (i2 == 9 && i != 1) ? "date_modified DESC, local_media._id ASC" : " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC" : "_size DESC ,media_id DESC " : "mime_type DESC ,media_id DESC " : "title,media_id DESC ";
            this.f9044a = i2 != 0 ? i2 != 2 ? i2 != 7 ? (i2 == 9 && i != 1) ? "date_modified DESC" : "datetaken DESC, _id DESC" : "_size DESC ,_id DESC " : "mime_type DESC ,_id DESC " : "title,_id DESC ";
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (str != null) {
                        int e = com.oplus.gallery.standard_lib.file.utils.a.e(str);
                        int e2 = com.oplus.gallery.standard_lib.file.utils.a.e(tad.a(str));
                        arrayList2.add(String.valueOf(e));
                        arrayList3.add(String.valueOf(e2));
                    }
                }
                this.c = m65.p("bucket_id", arrayList3);
                this.d = m65.p("bucket_id", arrayList2);
            } else if (i == 2) {
                this.e = 1;
                this.c = h(strArr[0]);
                this.d = h(strArr[1]);
            }
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
        }
    }
}
