package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: LabelAlbum.java */
/* loaded from: classes8.dex */
public final class ngb extends shc {
    public static final Uri[] A = {jt8.b, qt8.a(), j45.c};
    public a y;
    public long z;

    /* compiled from: LabelAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements kda {

        /* renamed from: a  reason: collision with root package name */
        public String f7590a;
        public int b;
        public long c;
        public int d;
        public String e;

        public a() {
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
            this.e = str;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String e() {
            return "scene_id = " + this.b + " AND " + m65.m("local_media");
        }

        @Override // com.oplus.aiunit.vision.kda
        public final kda f(kda kda) {
            a aVar = new a();
            aVar.f7590a = this.f7590a;
            aVar.b = this.b;
            aVar.c = this.c;
            aVar.d = this.d;
            aVar.e = this.e;
            return aVar;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String getOrder() {
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return new String[0];
        }

        public a(int i, int i2, long j, String str, String str2) {
            this.f7590a = str;
            this.b = i;
            this.c = j;
            this.d = i2;
            this.e = str2;
        }
    }

    public ngb(Context context, fue fue) {
        super(context);
        fue.j(this);
        this.b = fue;
        Z(A);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        String columnOfType = TimeNodeType.columnOfType(timeNodeType);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        String[] h0 = qwb.h0();
        StringBuilder a2 = yxh.a(" SELECT ", columnOfType, ", count(*), min(datetaken), max(datetaken) FROM (");
        ydo.a(a2, G0(0, -1, R(), H(), h0), ") AS local_media GROUP BY ", columnOfType, " ORDER BY ");
        a2.append(H());
        aVar.f = a2.toString();
        return (Cursor) j35.b.d(aVar.a());
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        return this.m;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0014, code lost:
        if (r0 != false) goto L_0x0018;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String G0(int r9, int r10, java.lang.String r11, java.lang.String r12, java.lang.String[] r13) {
        /*
            r8 = this;
            com.oplus.aiunit.vision.ngb$a r0 = r8.y
            r1 = 0
            r2 = -1
            if (r0 == 0) goto L_0x0017
            int r0 = r0.b
            r3 = 1
            if (r0 == r2) goto L_0x0013
            int r4 = com.oplus.aiunit.vision.zhb.f()
            if (r0 != r4) goto L_0x0013
            r0 = r3
            goto L_0x0014
        L_0x0013:
            r0 = r1
        L_0x0014:
            if (r0 == 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r3 = r1
        L_0x0018:
            java.lang.String r0 = " LIMIT "
            java.lang.String r4 = " ORDER BY "
            java.lang.String r5 = ","
            java.lang.String r6 = "local_media."
            if (r3 == 0) goto L_0x008c
            java.util.StringJoiner r11 = new java.util.StringJoiner
            r11.<init>(r5)
            int r2 = r13.length
        L_0x0028:
            if (r1 >= r2) goto L_0x003e
            r3 = r13[r1]
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            r7.append(r3)
            java.lang.String r3 = r7.toString()
            r11.add(r3)
            int r1 = r1 + 1
            goto L_0x0028
        L_0x003e:
            java.lang.String r13 = r11.toString()
            java.lang.String r11 = r11.toString()
            java.util.Map r8 = r8.j0()
            java.util.HashMap r8 = (java.util.HashMap) r8
            java.lang.String r8 = com.oplus.aiunit.vision.eu4.a(r8)
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto L_0x0059
            java.lang.String r8 = ""
            goto L_0x005f
        L_0x0059:
            java.lang.String r1 = " AND "
            java.lang.String r8 = r1.concat(r8)
        L_0x005f:
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.cjj.i(r13, r11, r8)
            java.lang.String r11 = " AS "
            r8.append(r11)
            java.lang.String r11 = "local_media"
            r8.append(r11)
            boolean r11 = android.text.TextUtils.isEmpty(r12)
            if (r11 != 0) goto L_0x0079
            r8.append(r4)
            r8.append(r12)
        L_0x0079:
            if (r10 <= 0) goto L_0x0087
            r8.append(r0)
            r8.append(r9)
            r8.append(r5)
            r8.append(r10)
        L_0x0087:
            java.lang.String r8 = r8.toString()
            return r8
        L_0x008c:
            java.lang.String r8 = " SELECT "
            java.lang.StringBuilder r8 = com.oplus.aiunit.vision.wdo.a(r8)
            int r3 = r13.length
        L_0x0093:
            if (r1 >= r3) goto L_0x00a3
            r7 = r13[r1]
            r8.append(r6)
            r8.append(r7)
            r8.append(r5)
            int r1 = r1 + 1
            goto L_0x0093
        L_0x00a3:
            int r13 = r8.lastIndexOf(r5)
            int r1 = r8.length()
            int r1 = r1 + r2
            if (r13 != r1) goto L_0x00b1
            com.oplus.aiunit.vision.k35.b(r8, r2)
        L_0x00b1:
            java.lang.String r13 = " FROM "
            java.lang.String r1 = "scan_label INNER JOIN local_media"
            java.lang.String r2 = " ON local_media._data"
            java.lang.String r3 = " = scan_label._data"
            com.oplus.aiunit.vision.ydo.a(r8, r13, r1, r2, r3)
            java.lang.String r13 = " WHERE "
            r8.append(r13)
            r8.append(r11)
            boolean r11 = android.text.TextUtils.isEmpty(r12)
            if (r11 != 0) goto L_0x00d1
            r8.append(r4)
            r8.append(r12)
        L_0x00d1:
            if (r10 <= 0) goto L_0x00df
            r8.append(r0)
            r8.append(r9)
            r8.append(r5)
            r8.append(r10)
        L_0x00df:
            java.lang.String r8 = r8.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ngb.G0(int, int, java.lang.String, java.lang.String, java.lang.String[]):java.lang.String");
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<fue> I(int i, int i2) {
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.f = G0(i, i2, R(), H(), tib.f10361a);
        aVar.g = null;
        aVar.h = new tib();
        return (List) aVar.a().a();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        String[] h0 = qwb.h0();
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new wlc();
        aVar.f = G0(i, i2, R(), H(), h0);
        aVar.g = null;
        List<qlc> list = (List) aVar.a().a();
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String Q() {
        return "LabelAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final String R() {
        return m65.b(super.R(), cjj.f2821a);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void d0(kda kda) {
        a aVar = (a) kda;
        this.y = aVar;
        this.m = aVar.f7590a;
        this.z = aVar.c;
        E0(aVar.d, -1, -1);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void e0(String str) {
        this.m = str;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public final List<qlc> s() {
        long j = this.z;
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        qlc f = cjj.f(j, copyOnWriteArrayList.isEmpty());
        if (f != null) {
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.add(f);
        }
        return new ArrayList(copyOnWriteArrayList);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        return " CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        String str;
        String str2;
        boolean z;
        gfi.a aVar = new gfi.a();
        boolean z2 = false;
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new iw4();
        a aVar2 = this.y;
        if (aVar2 != null) {
            int i = aVar2.b;
            if (i == -1 || i != zhb.f()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            String a2 = eu4.a((HashMap) j0());
            if (a2.isEmpty()) {
                str2 = "";
            } else {
                str2 = " AND ".concat(a2);
            }
            StringBuilder i2 = cjj.i("media_type,count(_id)", "local_media.media_type,local_media._id", str2);
            i2.append(" GROUP BY ");
            i2.append("media_type");
            str = i2.toString();
        } else {
            str = " SELECT local_media.media_type,count(*) FROM scan_label INNER JOIN local_media ON local_media._data = scan_label._data WHERE " + R() + " GROUP BY local_media.media_type";
        }
        aVar.f = str;
        aVar.g = null;
        return (int[]) cg2.a(aVar);
    }
}
