package com.oplus.gallery.business_lib.model.data.local.set;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.avj;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.dg2;
import com.oplus.aiunit.vision.dm0;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.fh0;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g48;
import com.oplus.aiunit.vision.gvc;
import com.oplus.aiunit.vision.gw4;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.iub;
import com.oplus.aiunit.vision.iw4;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.jt8;
import com.oplus.aiunit.vision.jub;
import com.oplus.aiunit.vision.kda;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kub;
import com.oplus.aiunit.vision.kyc;
import com.oplus.aiunit.vision.m65;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.oj5;
import com.oplus.aiunit.vision.pr4;
import com.oplus.aiunit.vision.qci;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.qwb;
import com.oplus.aiunit.vision.shc;
import com.oplus.aiunit.vision.t1l;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.u7n;
import com.oplus.aiunit.vision.vxb;
import com.oplus.aiunit.vision.wlc;
import com.oplus.aiunit.vision.wq4;
import com.oplus.aiunit.vision.xxb;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.z51;
import com.oplus.aiunit.vision.zb0;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils;
import com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* compiled from: LocalAlbum.java */
/* loaded from: classes8.dex */
public class r extends shc {
    public static final Uri[] E = {jt8.b, j45.c, wq4.a()};
    public boolean A;
    public boolean B;
    public a C;
    public int D;
    public final int y;
    public Locale z;

    static {
        dg2.e((String[]) qwb.h0().clone(), new String[0]);
    }

    public r() {
        throw null;
    }

    public r(int i, Context context, fue fue) {
        super(context);
        ArrayList arrayList;
        int parseInt;
        this.A = true;
        this.B = true;
        this.D = -1;
        int d = z1n.d(i, fue);
        this.y = d;
        try {
            parseInt = Integer.parseInt(fue.b);
        } catch (Exception unused) {
        }
        if (parseInt != 0) {
            arrayList = new ArrayList();
            try {
                arrayList.add(Integer.valueOf(parseInt));
            } catch (Exception unused2) {
            }
            this.C = new a(d, null, "date_modified ASC, local_media._id ASC", arrayList);
            fue.j(this);
            this.b = fue;
            Z(E);
        }
        arrayList = null;
        this.C = new a(d, null, "date_modified ASC, local_media._id ASC", arrayList);
        fue.j(this);
        this.b = fue;
        Z(E);
    }

    public static ArrayList G0(qlc qlc) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoverItem(qlc.z(), qlc.w(), qlc.p(), qlc.q(), false));
        return arrayList;
    }

    public static qlc H0(Cursor cursor) {
        fue fue;
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("media_type");
        if (columnIndex < 0 || columnIndex2 < 0) {
            kg8.f("LocalAlbum", null, new Function0(columnIndex, columnIndex2) { // from class: com.oplus.aiunit.vision.lub

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ int f6925a;
                public final /* synthetic */ int b;

                {
                    this.f6925a = r1;
                    this.b = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return "buildMediaItem, idIndex = " + this.f6925a + ",mediaTypeIndex = " + this.b;
                }
            });
            return null;
        }
        int i = cursor.getInt(columnIndex);
        if (cursor.getInt(columnIndex2) == 3) {
            fue = t1l.N1;
        } else {
            fue = t1l.M1;
        }
        fue c = fue.c(i);
        qlc qlc = (qlc) j45.g(c);
        qwb.j0(c, cursor);
        return qlc;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int C() {
        if (this.D == -1) {
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"count(*)"};
                aVar.g = R() + " AND " + gvc.s(this.c);
                aVar.m = new gw4();
                this.D = ((Integer) new ebi(aVar).a()).intValue();
            } catch (Exception e) {
                kg8.o("LocalAlbum", "getMemoriesItemCount, error:", e);
            }
        }
        return this.D;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> D(int i, int i2) {
        String[] strArr;
        try {
            String str = R() + " AND " + gvc.s(this.c);
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            if (B() == null) {
                strArr = null;
            } else {
                strArr = ((a) B()).getProjection();
            }
            aVar.f = strArr;
            aVar.g = str;
            aVar.k = H();
            aVar.l = i + "," + i2;
            aVar.m = new wlc();
            return (List) new ebi(aVar).a();
        } catch (Exception e) {
            kg8.o("LocalAlbum", nx9.a("getMemoriesMediaItem, start: ", i, ", count: ", i2, ", error:"), e);
            return new ArrayList();
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String E() {
        if (this.z != xxb.a(zt4.f13129a)) {
            K0();
        }
        G();
        String str = this.j;
        if (str != null) {
            return str;
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String G() {
        if (!this.A) {
            return null;
        }
        if (this.z != xxb.a(zt4.f13129a)) {
            K0();
        }
        if (this.A && this.j == null) {
            L0();
        }
        return this.j;
    }

    public final Cursor I0(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            kg8.f("LocalAlbum", null, new iub(0));
            return null;
        }
        List<Integer> list2 = fh0.f4130a;
        String a2 = fh0.a(K(), false);
        if (a2.isEmpty()) {
            kg8.c("LocalAlbum", 3, new jub(0));
            return null;
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = qwb.h0();
        aVar.g = R();
        aVar.k = a2;
        aVar.l = "1";
        aVar.m = new e93();
        return (Cursor) qci.a(aVar);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList J0(boolean r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.concurrent.CopyOnWriteArrayList r1 = r10.e
            r0.<init>(r1)
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            r1 = 0
            boolean r2 = r10.V()     // Catch: Exception -> 0x0086, all -> 0x0084
            if (r2 == 0) goto L_0x002b
            java.util.List r2 = super.s()     // Catch: Exception -> 0x0086, all -> 0x0084
            java.util.stream.Stream r2 = r2.stream()     // Catch: Exception -> 0x0086, all -> 0x0084
            java.util.Optional r2 = r2.findFirst()     // Catch: Exception -> 0x0086, all -> 0x0084
            java.lang.Object r2 = r2.orElse(r1)     // Catch: Exception -> 0x0086, all -> 0x0084
            com.oplus.aiunit.vision.qlc r2 = (com.oplus.aiunit.vision.qlc) r2     // Catch: Exception -> 0x0086, all -> 0x0084
            r9 = r2
            r2 = r1
            r1 = r9
            goto L_0x0052
        L_0x002b:
            com.oplus.gallery.business_lib.model.data.local.set.r$a r2 = r10.C     // Catch: Exception -> 0x0086, all -> 0x0084
            java.util.List r2 = r2.c()     // Catch: Exception -> 0x0086, all -> 0x0084
            android.database.Cursor r2 = r10.I0(r2)     // Catch: Exception -> 0x0086, all -> 0x0084
            if (r2 == 0) goto L_0x0052
            boolean r3 = r2.moveToNext()     // Catch: Exception -> 0x004f, all -> 0x004d
            if (r3 == 0) goto L_0x0052
            com.oplus.aiunit.vision.qlc r1 = H0(r2)     // Catch: Exception -> 0x004f, all -> 0x004d
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: Exception -> 0x004f, all -> 0x004d
            r3.<init>()     // Catch: Exception -> 0x004f, all -> 0x004d
            r3.add(r1)     // Catch: Exception -> 0x004f, all -> 0x004d
            r10.C0(r3)     // Catch: Exception -> 0x004f, all -> 0x004d
            goto L_0x0052
        L_0x004d:
            r10 = move-exception
            goto L_0x0093
        L_0x004f:
            r10 = move-exception
            r1 = r2
            goto L_0x0087
        L_0x0052:
            if (r1 == 0) goto L_0x006a
            r0.add(r1)     // Catch: Exception -> 0x004f, all -> 0x004d
            java.util.ArrayList r3 = G0(r1)     // Catch: Exception -> 0x004f, all -> 0x004d
            int r4 = r10.i0()     // Catch: Exception -> 0x004f, all -> 0x004d
            r5 = 1
            java.lang.String r6 = ""
            boolean r8 = r10.s0()     // Catch: Exception -> 0x004f, all -> 0x004d
            r7 = r11
            com.oplus.gallery.business_lib.model.data.local.utils.DBCoverUtils.e(r3, r4, r5, r6, r7, r8)     // Catch: Exception -> 0x004f, all -> 0x004d
        L_0x006a:
            if (r1 == 0) goto L_0x0071
            java.lang.String r11 = r1.w()     // Catch: Exception -> 0x004f, all -> 0x004d
            goto L_0x0073
        L_0x0071:
            java.lang.String r11 = ""
        L_0x0073:
            java.lang.String r1 = r10.Q()     // Catch: Exception -> 0x004f, all -> 0x004d
            com.oplus.aiunit.vision.hub r3 = new com.oplus.aiunit.vision.hub     // Catch: Exception -> 0x004f, all -> 0x004d
            r3.<init>(r10, r11)     // Catch: Exception -> 0x004f, all -> 0x004d
            r10 = 3
            com.oplus.aiunit.vision.kg8.c(r1, r10, r3)     // Catch: Exception -> 0x004f, all -> 0x004d
            com.oplus.aiunit.vision.yfa.a(r2)
            goto L_0x0091
        L_0x0084:
            r10 = move-exception
            goto L_0x0092
        L_0x0086:
            r10 = move-exception
        L_0x0087:
            java.lang.String r11 = "LocalAlbum"
            java.lang.String r2 = "getCoverItems, query failed!"
            com.oplus.aiunit.vision.kg8.o(r11, r2, r10)     // Catch: all -> 0x0084
            com.oplus.aiunit.vision.yfa.a(r1)
        L_0x0091:
            return r0
        L_0x0092:
            r2 = r1
        L_0x0093:
            com.oplus.aiunit.vision.yfa.a(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.model.data.local.set.r.J0(boolean):java.util.ArrayList");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public int K() {
        int i;
        a aVar = this.C;
        if (aVar != null && (i = aVar.f) > 0) {
            return i;
        }
        List<Integer> list = fh0.f4130a;
        Lazy lazy = dm0.f3326a;
        if (!h01.f()) {
            return 4;
        }
        return 2;
    }

    public final void K0() {
        if (this.C == null) {
            kg8.n("LocalAlbum", "reloadLocale, mLocalAlbumEntry is null.");
            return;
        }
        this.z = xxb.a(zt4.f13129a);
        L0();
    }

    public final void L0() {
        boolean z;
        String str;
        a aVar = this.C;
        if (aVar == null) {
            kg8.o("LocalAlbum", "reloadNoteConfig, mLocalAlbumEntry is null.", null);
            return;
        }
        List<Integer> c = aVar.c();
        boolean z2 = false;
        if (!c.isEmpty()) {
            for (Integer num : c) {
                if (num != null) {
                    this.j = g48.p().q((long) num.intValue());
                    this.k = g48.p().o((long) num.intValue());
                    g48.a aVar2 = g48.p().k.get(Long.valueOf((long) num.intValue()));
                    if (aVar2 != null) {
                        str = aVar2.a();
                    } else {
                        str = null;
                    }
                    this.l = str;
                    if (this.j != null) {
                        break;
                    }
                }
            }
            Integer num2 = c.get(0);
            if (this.j == null && num2 != null) {
                this.j = vxb.g(num2.intValue(), null);
            }
        }
        if (this.j != null) {
            z = true;
        } else {
            z = false;
        }
        this.A = z;
        if (this.k != null) {
            z2 = true;
        }
        this.B = z2;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<qlc> M(int i, int i2) {
        boolean z;
        String str;
        String H = H();
        int i3 = this.s;
        if (i3 < 2000 || i <= i3 / 2) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int min = Math.min(i3 - i, i2);
            int max = Math.max(0, (this.s - i) - i2);
            boolean r0 = r0();
            String str2 = " ASC";
            if (r0) {
                str = str2;
            } else {
                str = " DESC";
            }
            if (r0) {
                str2 = " DESC";
            }
            String replace = H().replace(str.trim(), str2.trim());
            String Q = Q();
            StringBuilder a2 = bl2.a("getSubMediaItem needRevert, start:", i, ", count:", i2, ", totalCount:");
            a2.append(this.s);
            kg8.d(Q, a2.toString());
            i2 = min;
            i = max;
            H = replace;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = qwb.h0();
        aVar.g = R();
        aVar.k = H;
        aVar.l = z51.b(i, ",", i2);
        aVar.m = new wlc();
        List<qlc> list = (List) aVar.b().a();
        if (list == null) {
            return new ArrayList();
        }
        if (z) {
            Collections.reverse(list);
        }
        String Q2 = Q();
        StringBuilder sb = new StringBuilder("getSubMediaItem,  cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.d(Q2, sb.toString());
        return list;
    }

    @SuppressLint({"WrongConstant"})
    public final void M0(CoverItem coverItem) {
        qlc c = DBCoverUtils.c(coverItem.getFilePath());
        if (c != null) {
            this.C.h = coverItem;
            ArrayList arrayList = new ArrayList();
            arrayList.add(c);
            C0(arrayList);
            this.c.getContentResolver().notifyChange(jt8.b, (ContentObserver) null, 32768);
            u7n.b(null, 7, 4);
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "LocalAlbum";
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public boolean U() {
        a aVar = this.C;
        if (aVar == null) {
            kg8.n("LocalAlbum", "isSelfAlbum, mLocalAlbumEntry is null.");
            return false;
        }
        String str = aVar.e;
        if (str == null) {
            return false;
        }
        int lastIndexOf = str.lastIndexOf(tt7.c);
        oj5 oj5 = oj5.k;
        if (lastIndexOf != oj5.c().length() && lastIndexOf != oj5.l.c().length()) {
            return false;
        }
        if (oj5.c().equalsIgnoreCase(str.substring(0, lastIndexOf)) || oj5.l.c().equalsIgnoreCase(str.substring(0, lastIndexOf))) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean X(boolean z) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        if (!z && s0() && !copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        copyOnWriteArrayList.clear();
        ArrayList J0 = J0(true);
        if (!J0.isEmpty()) {
            ArrayList G0 = G0((qlc) J0.get(0));
            if (!G0.isEmpty()) {
                M0((CoverItem) G0.get(0));
                return true;
            }
            kg8.G(5, "LocalAlbum", "refreshCover buildCoverInfo failed");
            return false;
        }
        kg8.G(5, "LocalAlbum", "refreshCover getCoverItems failed");
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean b0(List<CoverItem> list) {
        String str;
        fue fue;
        int i0 = i0();
        if (i0 != -1 || V() || (fue = this.b) == null) {
            str = "";
        } else {
            str = fue.b;
        }
        boolean e = DBCoverUtils.e(list, i0, false, str, true, s0());
        if (e) {
            CoverItem coverItem = list.get(0);
            if (coverItem != null) {
                M0(coverItem);
            }
        } else {
            kg8.n("LocalAlbum", "setCoverItems, save cover fail.");
        }
        return e;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void c0(String str) {
        boolean z;
        this.k = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.B = z;
        this.j = null;
        this.A = true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public void d0(kda kda) {
        this.C = (a) kda;
    }

    @Override // com.oplus.aiunit.vision.wmc
    @WorkerThread
    public final boolean f0(int i) {
        a aVar;
        boolean z = false;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("item_sort_type", Integer.valueOf(i));
            h6n.a aVar2 = new h6n.a();
            aVar2.f6623a = 4;
            aVar2.b = 1;
            aVar2.g = "album_id = ? ";
            aVar2.h = new String[]{String.valueOf(i0())};
            aVar2.f = new kub(contentValues, 0);
            if (aVar2.a().a().intValue() > 0) {
                z = true;
            }
            if (z && (aVar = this.C) != null) {
                aVar.f = i;
            }
            return z;
        } catch (Exception e) {
            kg8.o("LocalAlbum", "[setAlbumOrder]", e);
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public long h() {
        ArrayList arrayList;
        long h = super.h() | 18014398509481984L | 36028797018963968L;
        if (U()) {
            h |= 4194304;
        }
        String k0 = k0();
        if (TextUtils.isEmpty(k0)) {
            return h;
        }
        int e = com.oplus.gallery.standard_lib.file.utils.a.e(OplusEnvironment.g() + k0);
        zb0 q = zb0.q();
        q.getClass();
        synchronized (zb0.G) {
            arrayList = q.v;
        }
        if (arrayList.contains(Integer.valueOf(e))) {
            return h & -2147483649L & -68719476737L;
        }
        return h;
    }

    @Override // com.oplus.aiunit.vision.shc
    public int i0() {
        int i = this.C.g;
        if (i == -1) {
            return super.i0();
        }
        return i;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final String k0() {
        a aVar = this.C;
        if (aVar != null) {
            return aVar.e;
        }
        kg8.n("LocalAlbum", "getBucketPath, mLocalAlbumEntry is null.");
        return "";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<Integer> p() {
        if (this.C == null) {
            return new ArrayList();
        }
        return new ArrayList(this.C.f13586a);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int r() {
        a aVar;
        int n0 = n0(false);
        if (n0 <= 0 || (aVar = this.C) == null || TextUtils.isEmpty(aVar.getOrder()) || !e01.j().e()) {
            return 0;
        }
        return n0 - 1;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public List<qlc> s() {
        return J0(false);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final boolean s0() {
        CoverItem coverItem;
        a aVar = this.C;
        if (aVar == null || (coverItem = aVar.h) == null) {
            return false;
        }
        return coverItem.isCustom();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String t() {
        if (!this.B) {
            return null;
        }
        if (this.k == null) {
            L0();
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String u(boolean z) {
        int i;
        int i2;
        List<Integer> list = fh0.f4130a;
        Lazy lazy = dm0.f3326a;
        if (!h01.f()) {
            i = 4;
        } else {
            i = 2;
        }
        a aVar = this.C;
        if (aVar != null && (i2 = aVar.f) > 0) {
            i = i2;
        }
        return fh0.a(i, z);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String v() {
        if (this.z != xxb.a(zt4.f13129a)) {
            K0();
        }
        G();
        String str = this.l;
        if (str != null) {
            return str;
        }
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.shc
    public void x0() {
        if (MediaSetUtils.g(this)) {
            this.A = true;
            this.B = true;
            this.j = null;
            this.k = null;
        }
        this.D = -1;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        if (this.C == null) {
            kg8.n("LocalAlbum", "querySubMediaItemCount, mLocalAlbumEntry is null.");
            return null;
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = m65.k();
        aVar.g = R();
        aVar.i = "media_type";
        aVar.m = new iw4();
        return (int[]) aVar.b().a();
    }

    /* compiled from: LocalAlbum.java */
    /* loaded from: classes8.dex */
    public static class a implements kda, kyc {

        /* renamed from: a  reason: collision with root package name */
        public List<Integer> f13586a;
        public int b;
        public String c;
        public String[] d;
        public String e;
        public int f;
        public int g = -1;
        public CoverItem h;

        public a() {
        }

        @Override // com.oplus.aiunit.vision.kda
        public final void b(String str) {
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.kyc
        public synchronized List<Integer> c() {
            return new ArrayList(this.f13586a);
        }

        @Override // com.oplus.aiunit.vision.kda
        public final int d() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.kda
        public String e() {
            StringBuilder sb = new StringBuilder();
            int i = this.b;
            if ((i & 3) == 1) {
                j(sb);
            } else if ((i & 3) == 2) {
                sb.append("(media_type = 3)");
                h(sb);
            } else if ((i & 256) != 0) {
                j(sb);
                sb.append(" AND ");
                sb.append("(");
                sb.append(gvc.s(zt4.f13129a));
                sb.append(")");
            } else if ((i & 1024) != 0) {
                j(sb);
                sb.append(" AND ");
                sb.append("(");
                String str = dg2.f3253a;
                sb.append("(media_type != 3 AND mime_type != 'image/gif')");
                sb.append(")");
            } else {
                i(sb);
            }
            sb.append(" AND ");
            sb.append(m65.q("local_media"));
            return MediaSetUtils.a(this.b, sb.toString());
        }

        @Override // com.oplus.aiunit.vision.kda
        public kda f(kda kda) {
            a aVar;
            if (kda instanceof a) {
                aVar = (a) kda;
            } else {
                aVar = new a();
            }
            List<Integer> list = aVar.f13586a;
            if (list == null) {
                aVar.f13586a = new ArrayList();
            } else {
                list.clear();
            }
            aVar.f13586a.addAll(this.f13586a);
            aVar.d = new String[this.d.length];
            int i = 0;
            while (true) {
                String[] strArr = this.d;
                if (i < strArr.length) {
                    aVar.d[i] = strArr[i];
                    i++;
                } else {
                    aVar.b = this.b;
                    aVar.c = this.c;
                    aVar.e = this.e;
                    aVar.f = this.f;
                    aVar.g = this.g;
                    aVar.h = this.h;
                    return aVar;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.kda
        public String getOrder() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.kda
        public final String[] getProjection() {
            return this.d;
        }

        public final synchronized void h(StringBuilder sb) {
            if (!this.f13586a.isEmpty()) {
                sb.append(" AND ");
                sb.append("bucket_id");
                sb.append(" IN ");
                sb.append("(");
                for (Integer num : this.f13586a) {
                    sb.append(num);
                    sb.append(",");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(")");
            }
        }

        public final void i(StringBuilder sb) {
            sb.append("(");
            sb.append("(");
            Pattern pattern = m65.f7057a;
            sb.append("(cshot_id = 0 )");
            h(sb);
            sb.append(")");
            if (this.f13586a.isEmpty() || avj.i(this.e)) {
                ydo.a(sb, " OR ", "(", "(", "_id");
                ydo.a(sb, " IN ", "(", " SELECT local_media._id FROM local_media WHERE (cshot_id != 0 ) GROUP BY cshot_id HAVING _data =  MIN (_data)", ")");
                sb.append(")");
                ArrayList n = dg2.n(Collections.singletonList(this.e));
                if (n.size() > 0) {
                    sb.append(dg2.c(null, n));
                }
                sb.append(")");
            }
            sb.append(")");
        }

        public final void j(StringBuilder sb) {
            sb.append("(");
            sb.append("media_type");
            sb.append(" = ");
            sb.append(1);
            sb.append(")");
            sb.append(" AND ");
            i(sb);
        }

        public final void k(int i) {
            if (i == pr4.t()) {
                t58.c(be8.a("setAlbumId: inputEntry ", i, ","), this.e, "LocalAlbum", 3);
            }
            this.g = i;
        }

        public final synchronized void l(List<Integer> list) {
            if (list != null) {
                if (!list.isEmpty()) {
                    if (list.size() >= 2) {
                        this.f13586a.clear();
                        this.f13586a.addAll(list);
                    } else {
                        int intValue = list.get(0).intValue();
                        if (!this.f13586a.contains(Integer.valueOf(intValue))) {
                            this.f13586a.add(Integer.valueOf(intValue));
                        }
                    }
                }
            }
        }

        public a(int i, String str, String str2, List list) {
            this.b = i;
            this.e = str;
            this.f13586a = list == null ? new ArrayList() : list;
            this.c = str2;
            this.d = qwb.h0();
        }
    }
}
