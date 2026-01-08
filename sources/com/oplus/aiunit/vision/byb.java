package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LocationAlbum.java */
/* loaded from: classes8.dex */
public final class byb extends r {
    public static final Uri[] F = {jt8.b, j45.c, amj.n, wq4.a()};

    /* compiled from: LocationAlbum.java */
    /* loaded from: classes8.dex */
    public static class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        public long f2585a = 0;
        public int b;

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            float f;
            b bVar2 = bVar;
            long j = this.f2585a;
            long j2 = bVar2.f2585a;
            if (j != j2) {
                f = Math.signum((float) (j - j2));
            } else {
                f = Math.signum((float) (this.b - bVar2.b));
            }
            return (int) (-f);
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (obj == null || !(obj instanceof b) || this.b != ((b) obj).b) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Object
        public final int hashCode() {
            long j = this.f2585a;
            return ((this.b + 31) * 31) + ((int) (j ^ (j >>> 32)));
        }

        @Override // java.lang.Object
        public final String toString() {
            StringBuilder sb = new StringBuilder("[mCoverGalleryId:");
            sb.append(this.b);
            sb.append("dateTaken:");
            return tmc.a(sb, this.f2585a, "]");
        }
    }

    public byb(Context context, fue fue) {
        super(3, context, fue);
        Z(F);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.m;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "LocationAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.C = (r.a) kda;
        this.m = ((a) kda).j;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L & -36028797018963969L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        a aVar = (a) this.C;
        if (aVar.k == -1) {
            aVar.m();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        qlc f = cjj.f((long) aVar.k, copyOnWriteArrayList.isEmpty());
        if (f != null) {
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.add(f);
        }
        return new ArrayList(copyOnWriteArrayList);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc
    public final void x0() {
        super.x0();
        r.a aVar = this.C;
        if (aVar instanceof a) {
            a aVar2 = (a) aVar;
            aVar2.l = null;
            aVar2.k = -1;
        }
    }

    /* compiled from: LocationAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public String i;
        public String j;
        public int k;
        public String l = null;

        public a() {
            super(0, null, "", null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            m();
            return vdo.a(new StringBuilder("_id IN ("), this.l, ")");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.i = this.i;
            aVar.j = this.j;
            aVar.k = this.k;
            aVar.l = this.l;
            return super.f(aVar);
        }

        public final void m() {
            ArrayList arrayList;
            ArrayList<String> arrayList2;
            if (TextUtils.isEmpty(this.l)) {
                if (!TextUtils.isEmpty(this.i)) {
                    arrayList = w07.i(this.i);
                } else {
                    arrayList = null;
                }
                if (arrayList == null) {
                    kg8.d("LocationAlbum", "loadMediaIdList of extraNames");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(this.j);
                    arrayList2 = arrayList3;
                } else {
                    boolean isEmpty = arrayList.isEmpty();
                    arrayList2 = arrayList;
                    if (isEmpty) {
                        kg8.d("LocationAlbum", "loadMediaIdList of getName");
                        arrayList.add(this.j);
                        arrayList2 = arrayList;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(amj.u);
                sb.append(Constants.STRING_VALUE_UNSET);
                String a2 = vdo.a(sb, amj.T, "=");
                StringBuilder sb2 = new StringBuilder();
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    int i = 0;
                    for (String str : arrayList2) {
                        try {
                            Cursor query = zt4.f13129a.getContentResolver().query(amj.f, null, null, new String[]{a2 + Uri.encode(str) + BuildHeader.CONNECT_CHAR + amj.a0 + "=4"}, null);
                            if (query != null && query.moveToFirst()) {
                                sb2.append(query.getString(query.getColumnIndexOrThrow(amj.o0)));
                                sb2.append(",");
                                i += query.getInt(query.getColumnIndex(amj.m0));
                                int columnIndex = query.getColumnIndex(amj.r0);
                                int columnIndex2 = query.getColumnIndex(amj.g0);
                                b bVar = new b();
                                bVar.b = query.getInt(columnIndex2);
                                bVar.f2585a = query.getLong(columnIndex);
                                arrayList4.add(bVar);
                            }
                            if (query != null) {
                                query.close();
                            }
                        } catch (Exception e) {
                            kg8.o("LocationAlbum", "loadGalleryIdListByKeyword, error: ", e);
                        }
                    }
                    int lastIndexOf = sb2.lastIndexOf(",");
                    if (lastIndexOf != -1) {
                        sb2.deleteCharAt(lastIndexOf);
                    }
                    Collections.sort(arrayList4);
                    kg8.d("LocationAlbum", "loadGalleryIdListByKeyword count = " + i);
                    if (i > 0) {
                        this.k = ((b) arrayList4.get(0)).b;
                    }
                }
                if (bi8.f2380a) {
                    kg8.d("LocationAlbum", "loadGalleryIdListByKeyword, uriPrefix = " + a2 + ", keywordList = " + arrayList2 + ", result: " + ((Object) sb2));
                }
                this.l = sb2.toString();
            }
        }

        public a(String str, int i, String str2) {
            super(0, null, " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC", null);
            this.j = str;
            this.k = i;
            this.i = str2;
        }
    }
}
