package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;

/* compiled from: MediaAlbum.java */
/* loaded from: classes8.dex */
public abstract class shc extends wmc {
    public final HashMap q = new HashMap();
    public boolean r = false;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public boolean v = false;
    public int w = 0;
    public int x = -1;

    public shc(Context context) {
        super(MediaObject.k());
        this.c = context;
    }

    public static int h0(List list, int i, int i2, int i3) {
        if (i > i2 || i < 0 || i >= list.size() || i3 < ((gam) list.get(i)).e.getFirst() || i2 >= list.size() || i3 > ((gam) list.get(i2)).e.getLast()) {
            return -1;
        }
        if (i == i2) {
            return i;
        }
        int first = (((i3 - ((gam) list.get(i)).e.getFirst()) * (i2 - i)) / (((gam) list.get(i2)).e.getLast() - ((gam) list.get(i)).e.getFirst())) + i;
        if (i3 > ((gam) list.get(first)).e.getLast()) {
            return h0(list, first + 1, i2, i3);
        }
        if (i3 < ((gam) list.get(first)).e.getFirst()) {
            return h0(list, i, first - 1, i3);
        }
        return first;
    }

    public static int p0(List list) {
        if (list.size() > 0) {
            return ((gam) list.get(list.size() - 1)).e.getLast();
        }
        return 0;
    }

    public static gam v0(int i, String str, ArrayList arrayList) {
        gam gam = (gam) arrayList.get(0);
        gam gam2 = (gam) q93.a(arrayList, 1);
        long longValue = ((Long) tgc.s(Long.valueOf(gam.c), Long.valueOf(gam2.c))).longValue();
        LongRange longRange = gam.d;
        LongRange longRange2 = gam2.d;
        return new gam(str, i, longValue, new LongRange(((Long) tgc.s(Long.valueOf(longRange.getFirst()), Long.valueOf(longRange2.getFirst()))).longValue(), ((Long) tgc.r(Long.valueOf(longRange.getLast()), Long.valueOf(longRange2.getLast()))).longValue()), new IntRange(gam.e.getFirst(), gam2.e.getLast()), IntRange.Companion.getEMPTY(), null, null, null);
    }

    public Cursor A0(TimeNodeType timeNodeType) {
        String columnOfType = TimeNodeType.columnOfType(timeNodeType);
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{columnOfType, "count(*)", " MIN (datetaken)", " MAX (datetaken)"};
        aVar.g = R();
        aVar.k = H();
        aVar.i = columnOfType;
        aVar.m = new e93();
        return (Cursor) j35.b.c(aVar.b());
    }

    public final void B0(int i) {
        if (i == pr4.t()) {
            String Q = Q();
            StringBuilder a2 = be8.a("setAlbumId: MediaAlbum ", i, ",");
            a2.append(E());
            kg8.b(Q, 3, a2.toString());
        }
        this.x = i;
    }

    public final void C0(List<qlc> list) {
        if (list == null || list.size() <= 0) {
            kg8.G(3, "MediaAlbum", "[setCovers] mediaItems is null");
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
    }

    public void D0(String str) {
        if (B() != null) {
            B().b(str);
        } else {
            this.h = str;
        }
    }

    public final synchronized void E0(int i, int i2, int i3) {
        this.s = i;
        this.t = i2;
        this.u = i3;
    }

    public void F0() {
        Cursor cursor;
        Exception e;
        Cursor cursor2;
        Cursor cursor3;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Cursor A0 = A0(TimeNodeType.DAY);
            try {
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (A0 == null || A0.getCount() <= 0) {
                    cursor3 = A0;
                } else {
                    String str = "";
                    ArrayList arrayList4 = new ArrayList();
                    String str2 = "";
                    ArrayList arrayList5 = new ArrayList();
                    int i = 0;
                    int i2 = 0;
                    while (A0.moveToNext()) {
                        String string = A0.getString(i);
                        int i3 = A0.getInt(1);
                        if (!TextUtils.isEmpty(string) && i3 > 0) {
                            long j = A0.getLong(2);
                            cursor3 = A0;
                            try {
                                int i4 = i3 + i2;
                                gam gam = new gam(string, arrayList.size(), uam.g(j), new LongRange(j, A0.getLong(3)), new IntRange(i2, i4 - 1), IntRange.Companion.getEMPTY(), null, null, null);
                                arrayList.add(gam);
                                String substring = string.substring(0, 4);
                                if (!substring.equals(str)) {
                                    if (!arrayList5.isEmpty()) {
                                        arrayList3.add(v0(arrayList3.size(), str, arrayList5));
                                    }
                                    arrayList5.clear();
                                    str = substring;
                                }
                                arrayList5.add(gam);
                                String substring2 = string.substring(0, 6);
                                if (!substring2.equals(str2)) {
                                    if (!arrayList4.isEmpty()) {
                                        arrayList2.add(v0(arrayList2.size(), str2, arrayList4));
                                    }
                                    arrayList4.clear();
                                    str2 = substring2;
                                }
                                arrayList4.add(gam);
                                i2 = i4;
                                currentTimeMillis2 = currentTimeMillis2;
                                A0 = cursor3;
                                i = 0;
                                currentTimeMillis = currentTimeMillis;
                            } catch (Exception e2) {
                                e = e2;
                                cursor = cursor3;
                                try {
                                    kg8.o("TIMELINE.MediaAlbum", "updateTimeNodes, error: ", e);
                                    yfa.a(cursor);
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor2 = cursor;
                                    yfa.a(cursor2);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor2 = cursor3;
                                yfa.a(cursor2);
                                throw th;
                            }
                        }
                        kg8.o("TIMELINE.MediaAlbum", "updateTimeNodes. error! date=" + string + ", count=" + i3, null);
                        i = 0;
                        currentTimeMillis = currentTimeMillis;
                        currentTimeMillis2 = currentTimeMillis2;
                        A0 = A0;
                    }
                    cursor3 = A0;
                    if (!arrayList5.isEmpty()) {
                        arrayList3.add(v0(arrayList3.size(), str, arrayList5));
                    }
                    if (!arrayList4.isEmpty()) {
                        arrayList2.add(v0(arrayList2.size(), str2, arrayList4));
                    }
                    if (bi8.f2380a) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("updateTimeNodes. , dayNodeSize=");
                        sb.append(arrayList.size());
                        sb.append(", monthNodeSize=");
                        sb.append(arrayList2.size());
                        sb.append(", yearNodeSize=");
                        sb.append(arrayList3.size());
                        sb.append(", queryTime=");
                        sb.append(currentTimeMillis2);
                        sb.append(", totalTime=");
                        kg8 kg8 = kg8.f6299a;
                        sb.append(System.currentTimeMillis() - currentTimeMillis);
                        kg8.e("TIMELINE.MediaAlbum", sb.toString(), null);
                    }
                    synchronized (this.q) {
                        this.q.put(TimeNodeType.DAY, arrayList);
                        this.q.put(TimeNodeType.MONTH, arrayList2);
                        this.q.put(TimeNodeType.YEAR, arrayList3);
                    }
                }
                yfa.a(cursor3);
            } catch (Exception e3) {
                e = e3;
                cursor3 = A0;
            } catch (Throwable th3) {
                th = th3;
                cursor3 = A0;
            }
        } catch (Exception e4) {
            e = e4;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursor = null;
            cursor2 = cursor;
            yfa.a(cursor2);
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String H() {
        if (B() == null) {
            return this.h;
        }
        return B().getOrder();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<fue> I(int i, int i2) {
        long currentTimeMillis = System.currentTimeMillis();
        String R = R();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = w51.f11559a;
        aVar.g = R;
        aVar.m = new w51();
        aVar.l = z51.b(i, ", ", i2);
        aVar.k = H();
        List<fue> list = (List) aVar.b().a();
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            StringBuilder b = xr4.b("getPaths, result is null! tableType:0 where:", R, "  start:", i, "  count:");
            b.append(i2);
            kg8.n("MediaAlbum", b.toString());
            return arrayList;
        }
        StringBuilder sb = new StringBuilder("getPaths, result size is ");
        nd5.a(list, sb, ", cost time:");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.d("MediaAlbum", sb.toString());
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public int J() {
        return m0();
    }

    @Override // com.oplus.aiunit.vision.wmc
    public Bundle L(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        int i = bundle.getInt("key_require_specified_count", 0);
        if (i == 0) {
            kg8.K("MediaAlbum", "getSpecifiedCount, specifiedCount is 0", null);
            return bundle2;
        }
        n0(true);
        if ((i & 1) != 0) {
            bundle2.putInt("key_image_count", this.t);
        }
        if ((i & 2) != 0) {
            bundle2.putInt("key_video_count", this.u);
        }
        if ((i & 4) != 0) {
            bundle2.putInt("key_create_memories_count", C());
        }
        return bundle2;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String R() {
        String str;
        if (B() == null) {
            str = null;
        } else {
            str = B().e();
        }
        return m65.b(str, eu4.a((HashMap) j0()));
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean T() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public boolean U() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public synchronized long a0() {
        boolean S = S();
        if (this.v || S) {
            this.v = false;
            w0();
        }
        if (S) {
            E0(-1, -1, -1);
            if (!s0()) {
                this.e.clear();
            }
            this.n = true;
            x0();
            this.f13572a = MediaObject.k();
        }
        return this.f13572a;
    }

    @Override // com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public long h() {
        long j;
        if (!V()) {
            j = 70866961413L;
        } else {
            j = 1029;
        }
        if (U()) {
            return j | 268435456;
        }
        return j;
    }

    public int i0() {
        if (this.x == -1) {
            int m0 = m0();
            if (m0 != -1) {
                B0(m0);
            } else {
                kg8.d("MediaAlbum", "getAlbumId. albumId = 0");
            }
        }
        return this.x;
    }

    @NonNull
    public final Map<DataFilterType$DataFilterProperty, Set<Integer>> j0() {
        HashMap<String, HashMap<DataFilterType$DataFilterProperty, Set<Integer>>> hashMap = b45.f2212a;
        return b45.a(this.b.toString());
    }

    public String k0() {
        return null;
    }

    public final synchronized int l0() {
        return this.s;
    }

    public final int m0() {
        String str;
        fue fue;
        List<Integer> p = p();
        if (!p.isEmpty()) {
            zb0 q = zb0.q();
            q.getClass();
            str = (String) new HashMap(q.k).get(p.get(0));
        } else {
            str = null;
        }
        if (str != null) {
            return a.e(str);
        }
        if (!TextUtils.isEmpty(k0())) {
            return a.e(k0());
        }
        if (!V() || (fue = this.b) == null) {
            return -1;
        }
        return a.e(fue.toString());
    }

    public int n0(boolean z) {
        boolean z2;
        int i = this.s;
        boolean t0 = t0(z);
        if (i == -1 || t0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = this.s;
        if (z2) {
            i2 = u0();
            String Q = Q();
            StringBuilder sb = new StringBuilder("getSubMediaItemCount shouldQuery:true, mCachedCount:");
            u61.b(sb, this.s, ", count:", i, " -> ");
            sb.append(i2);
            sb.append(", isSpecified =");
            sb.append(t0);
            sb.append(", mPath = ");
            sb.append(this.b);
            kg8.b(Q, 3, sb.toString());
        }
        return Math.max(i2, 0);
    }

    public final gam o0(TimeNodeType timeNodeType, int i) {
        synchronized (this.q) {
            List<gam> q0 = q0(timeNodeType);
            if (q0 == null || q0.isEmpty()) {
                return null;
            }
            int h0 = h0(q0, 0, q0.size() - 1, i);
            if (h0 >= q0.size() || h0 <= -1) {
                return q0.get(q0.size() - 1);
            }
            return q0.get(h0);
        }
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int q() {
        return n0(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0054 A[Catch: all -> 0x005c, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x000f, B:9:0x0016, B:11:0x001e, B:12:0x0047, B:13:0x004a, B:15:0x0054, B:16:0x005a), top: B:21:0x0005 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.gam> q0(com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType r6) {
        /*
            r5 = this;
            java.lang.String r0 = "getTimeNode: last:"
            java.util.HashMap r1 = r5.q
            monitor-enter(r1)
            java.util.HashMap r2 = r5.q     // Catch: all -> 0x005c
            java.lang.Object r2 = r2.get(r6)     // Catch: all -> 0x005c
            java.util.List r2 = (java.util.List) r2     // Catch: all -> 0x005c
            if (r2 == 0) goto L_0x0047
            boolean r3 = r2.isEmpty()     // Catch: all -> 0x005c
            if (r3 == 0) goto L_0x0016
            goto L_0x0047
        L_0x0016:
            int r3 = p0(r2)     // Catch: all -> 0x005c
            int r4 = r5.w     // Catch: all -> 0x005c
            if (r3 == r4) goto L_0x004a
            java.lang.String r3 = "MediaAlbum"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x005c
            r4.<init>(r0)     // Catch: all -> 0x005c
            int r0 = r5.w     // Catch: all -> 0x005c
            r4.append(r0)     // Catch: all -> 0x005c
            java.lang.String r0 = ", current:"
            r4.append(r0)     // Catch: all -> 0x005c
            int r0 = p0(r2)     // Catch: all -> 0x005c
            r4.append(r0)     // Catch: all -> 0x005c
            java.lang.String r0 = r4.toString()     // Catch: all -> 0x005c
            r2 = 0
            com.oplus.aiunit.vision.kg8.o(r3, r0, r2)     // Catch: all -> 0x005c
            java.util.HashMap r0 = r5.q     // Catch: all -> 0x005c
            r0.clear()     // Catch: all -> 0x005c
            r5.F0()     // Catch: all -> 0x005c
            goto L_0x004a
        L_0x0047:
            r5.F0()     // Catch: all -> 0x005c
        L_0x004a:
            java.util.HashMap r0 = r5.q     // Catch: all -> 0x005c
            java.lang.Object r6 = r0.get(r6)     // Catch: all -> 0x005c
            java.util.List r6 = (java.util.List) r6     // Catch: all -> 0x005c
            if (r6 == 0) goto L_0x005a
            int r0 = p0(r6)     // Catch: all -> 0x005c
            r5.w = r0     // Catch: all -> 0x005c
        L_0x005a:
            monitor-exit(r1)     // Catch: all -> 0x005c
            return r6
        L_0x005c:
            r5 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x005c
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.shc.q0(com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType):java.util.List");
    }

    public final boolean r0() {
        String H = H();
        int indexOf = H.indexOf("DESC");
        int indexOf2 = H.indexOf("ASC");
        if (indexOf2 <= -1 || (indexOf != -1 && indexOf2 >= indexOf)) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<qlc> s() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.e;
        if (copyOnWriteArrayList.isEmpty()) {
            try {
                qi8.d("queryCoverItems " + this.b);
                copyOnWriteArrayList.addAll(super.s());
            } finally {
                qi8.g();
            }
        }
        return new ArrayList(copyOnWriteArrayList);
    }

    public boolean s0() {
        return false;
    }

    public boolean t0(boolean z) {
        boolean z2;
        if (!z) {
            return false;
        }
        int i = this.u;
        if (i == -2 || this.t == -2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        int i2 = this.t;
        if (i2 == -1 || i == -1 || this.s != i2 + i) {
            return true;
        }
        return false;
    }

    public final int u0() {
        try {
            qi8.d("queryCount " + this.b);
            Integer y0 = y0();
            if (y0 != null) {
                E0(y0.intValue(), -2, -2);
                return y0.intValue();
            }
            int[] z0 = z0();
            if (z0 != null) {
                if (z0[1] + z0[2] != z0[0]) {
                    kg8.n("MediaAlbum", "loadCount count error:" + Arrays.toString(z0) + ", path:" + this.b);
                }
                E0(z0[0], z0[1], z0[2]);
                return z0[0];
            }
            kg8.G(3, "MediaAlbum", "loadCount not override query function or query failed");
            return 0;
        } finally {
            qi8.g();
        }
    }

    public void w0() {
        synchronized (this.q) {
            this.q.clear();
            this.w = 0;
        }
    }

    public Integer y0() {
        return null;
    }

    @Nullable
    public int[] z0() {
        return null;
    }

    public void x0() {
    }
}
