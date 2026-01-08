package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* compiled from: SearchResultAlbum.java */
/* loaded from: classes8.dex */
public class tkj extends r {

    /* compiled from: SearchResultAlbum.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f10396a = 0;
        public long b = Long.MAX_VALUE;
        public long c = 0;
    }

    public tkj(Context context, fue fue) {
        super(3, context, fue);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        String str;
        r.a aVar = this.C;
        if (aVar instanceof tkj) {
            str = ((a) aVar).j;
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return super.E();
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void F0() {
        Cursor cursor;
        Exception e;
        Cursor cursor2;
        if ("date_modified DESC, local_media._id DESC".equals(this.C.getOrder())) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                ebi.a aVar = new ebi.a();
                int i = 0;
                aVar.f6623a = 0;
                aVar.b = 0;
                int i2 = 1;
                aVar.f = new String[]{GalleryOpenProvider.COLUMN_ITEM_MODIFIED};
                aVar.g = R();
                aVar.k = H();
                aVar.m = new e93();
                cursor2 = (Cursor) j35.b.c(new ebi(aVar));
                try {
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    long currentTimeMillis3 = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                    if (cursor2 != null && cursor2.getCount() > 0) {
                        while (cursor2.moveToNext()) {
                            long j = cursor2.getLong(i) * 1000;
                            String format = simpleDateFormat.format(new Date(j));
                            b bVar = (b) linkedHashMap.get(format);
                            if (bVar == null) {
                                bVar = new b();
                                linkedHashMap.put(format, bVar);
                            }
                            bVar.f10396a += i2;
                            if (j < bVar.b) {
                                bVar.b = j;
                            }
                            if (j > bVar.c) {
                                bVar.c = j;
                            }
                            i = 0;
                            i2 = 1;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    int i3 = 0;
                    for (String str : linkedHashMap.keySet()) {
                        b bVar2 = (b) linkedHashMap.get(str);
                        if (bVar2 != null) {
                            int i4 = bVar2.f10396a;
                            long j2 = bVar2.b;
                            int i5 = i3 + i4;
                            arrayList.add(new gam(str, arrayList.size(), uam.g(j2), new LongRange(j2, bVar2.c), new IntRange(i3, i5 - 1), IntRange.Companion.getEMPTY(), null, null, null));
                            i3 = i5;
                            currentTimeMillis3 = currentTimeMillis3;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("updateTimeNodes type: ");
                    TimeNodeType timeNodeType = TimeNodeType.DAY;
                    sb.append(timeNodeType);
                    sb.append(" nodes.size: ");
                    sb.append(arrayList.size());
                    sb.append(" queryTime=");
                    sb.append(currentTimeMillis2);
                    sb.append(" groupTime=");
                    sb.append(System.currentTimeMillis() - currentTimeMillis3);
                    kg8.e("SearchResultAlbum", sb.toString(), null);
                    synchronized (this.q) {
                        this.q.put(timeNodeType, arrayList);
                    }
                    yfa.a(cursor2);
                } catch (Exception e2) {
                    e = e2;
                    cursor = cursor2;
                    try {
                        kg8.o("SearchResultAlbum", "updateTimeNodes, error: ", e);
                        yfa.a(cursor);
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        yfa.a(cursor2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    yfa.a(cursor2);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
                cursor2 = cursor;
                yfa.a(cursor2);
                throw th;
            }
        } else {
            super.F0();
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public String Q() {
        return "SearchResultAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        this.C = (r.a) kda;
        synchronized (this) {
            this.f13572a = MediaObject.k();
            kg8.d("SearchResultAlbum", "forceReload mCachedCount = " + this.s + ", mCachedCount = " + this.s + ", mImageCount = " + this.t);
            E0(-1, -1, -1);
            w0();
            W(null);
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() & -18014398509481985L & -36028797018963969L;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        r.a aVar = this.C;
        if (!(aVar instanceof a)) {
            return m65.y(z);
        }
        if (((a) aVar).l) {
            return m65.x(z);
        }
        return m65.y(z);
    }

    /* compiled from: SearchResultAlbum.java */
    /* loaded from: classes8.dex */
    public static class a extends r.a {
        public String i;
        public String j;
        public final List<CharSequence> k;
        public boolean l;

        public a() {
            super(0, null, "", null);
            this.i = null;
            this.k = new ArrayList();
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return vdo.a(new StringBuilder("_id IN  ("), this.i, ")");
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public kda f(kda kda) {
            a aVar;
            if (kda instanceof a) {
                aVar = (a) kda;
            } else {
                aVar = new a();
            }
            aVar.i = this.i;
            aVar.j = this.j;
            List<CharSequence> list = aVar.k;
            list.clear();
            list.addAll(this.k);
            aVar.l = this.l;
            return super.f(aVar);
        }

        public a(String str, String str2) {
            super(0, null, str2, null);
            this.i = str;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(java.lang.String r1, java.util.ArrayList r2, int r3, boolean r4, boolean r5) {
            /*
                r0 = this;
                if (r4 == 0) goto L_0x0007
                java.lang.String r3 = com.oplus.aiunit.vision.m65.x(r5)
                goto L_0x000b
            L_0x0007:
                java.lang.String r3 = com.oplus.aiunit.vision.m65.y(r5)
            L_0x000b:
                r0.<init>(r1, r3)
                r0.k = r2
                r0.l = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tkj.a.<init>(java.lang.String, java.util.ArrayList, int, boolean, boolean):void");
        }
    }
}
