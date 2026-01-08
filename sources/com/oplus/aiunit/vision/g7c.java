package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.ranges.LongRange;

/* compiled from: MapLocationAlbum.java */
/* loaded from: classes8.dex */
public final class g7c extends r {
    public static final Uri[] F = {jt8.b, hh2.b(), j45.c};

    /* compiled from: MapLocationAlbum.java */
    /* loaded from: classes8.dex */
    public static class a {
        public static volatile a b;

        /* renamed from: a  reason: collision with root package name */
        public String f4448a;
    }

    /* compiled from: MapLocationAlbum.java */
    /* loaded from: classes8.dex */
    public static class b extends r.a {
        public LongRange i;
        public String j;

        public b() {
            super(0, null, "datetaken DESC, _id DESC", null);
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final String e() {
            return this.j;
        }

        @Override // com.oplus.gallery.business_lib.model.data.local.set.r.a, com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            b bVar = new b();
            bVar.i = this.i;
            bVar.j = this.j;
            return super.f(bVar);
        }

        public b(LongRange longRange) {
            super(0, null, "datetaken DESC, _id DESC", null);
            String str;
            this.i = longRange;
            if (a.b == null) {
                synchronized (a.class) {
                    if (a.b == null) {
                        a.b = new a();
                    }
                }
            }
            a aVar = a.b;
            aVar.getClass();
            aVar.f4448a = "(cshot_id = 0 AND typeof(latitude) = 'real' AND latitude!= 0 AND typeof(longitude) = 'real' AND longitude!= 0 AND media_type IN (1,3))";
            a aVar2 = a.b;
            LongRange longRange2 = this.i;
            aVar2.getClass();
            kg8.b("MapLocationAlbum", 3, "CommonalityResolver getWhereClause onlyImage: false, timeRange: " + longRange2 + ", singleItemId: null");
            if (longRange2 == null) {
                str = aVar2.f4448a;
            } else {
                str = vdo.a(new StringBuilder(), aVar2.f4448a, String.format(Locale.ENGLISH, " AND ((datetaken >= %d AND datetaken <= %d) OR (datetaken IS NULL AND %d < 0 AND %d > 0))", Long.valueOf(longRange2.getFirst()), Long.valueOf(longRange2.getLast()), Long.valueOf(longRange2.getFirst()), Long.valueOf(longRange2.getLast())));
            }
            this.j = str;
        }
    }

    public g7c(Context context, fue fue) {
        super(3, context, fue);
        LongRange longRange;
        try {
            longRange = w07.t(fue.b);
        } catch (IllegalArgumentException e) {
            kg8.l("MapLocationAlbum", 3, "MapLocationAlbum timeRangeParse error,  path: " + fue, e);
            longRange = null;
        }
        kg8.b("MapLocationAlbum", 3, "MapLocationAlbum path: " + fue + ", timeRange: " + longRange);
        this.C = new b(longRange);
        Z(F);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.c.getResources().getString(R$string.main_map);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:27:0x00b3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> M(int r12, int r13) {
        /*
        // Method dump skipped, instructions count: 239
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g7c.M(int, int):java.util.List");
    }

    public final List N0(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            return arrayList;
        }
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.f = r7c.g;
            aVar.g = R();
            aVar.k = H();
            aVar.m = new pqk();
            aVar.l = "0," + i;
            List list = (List) new ebi(aVar).a();
            if (list == null) {
                kg8.G(3, "MapLocationAlbum", "query fail: ");
                return new ArrayList();
            }
            long currentTimeMillis2 = System.currentTimeMillis();
            long currentTimeMillis3 = System.currentTimeMillis();
            StringBuilder a2 = be8.a("getSubSimpleMediaItem start: 0, count: ", i, ", list.size: ");
            a2.append(list.size());
            a2.append(", step1 costTime: ");
            a2.append(currentTimeMillis2 - currentTimeMillis);
            a2.append(", step2 costTime: ");
            a2.append(currentTimeMillis3 - currentTimeMillis2);
            kg8.b("MapLocationAlbum", 3, a2.toString());
            return list;
        } catch (Exception e) {
            kg8.l("MapLocationAlbum", 3, "query Exception: ", e);
            return new ArrayList();
        }
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "MapLocationAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return (super.h() & -18014398509481985L & -36028797018963969L) | 4 | 1024;
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        return new ArrayList();
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        return m65.y(z);
    }

    @Override // com.oplus.gallery.business_lib.model.data.local.set.r, com.oplus.aiunit.vision.shc
    public final void x0() {
        super.x0();
    }
}
