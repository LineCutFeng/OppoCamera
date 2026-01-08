package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.model.data.pet.RelationShipType;
import com.oplus.gallery.framework.datatmp.R$string;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonAlbum.java */
/* loaded from: classes8.dex */
public class uwe extends shc {
    public static final Uri[] G = {jt8.b, ot8.a(), j45.c};
    public final String A;
    public final long B;
    public String C;
    public uni E;
    public final String y;
    public final String z;
    public String D = "";
    public int F = -1;

    /* compiled from: PersonAlbum.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f11006a;
        public long b;
        public fue c;
    }

    public uwe(fue fue) {
        super(zt4.f13129a);
        long parseLong = Long.parseLong(fue.b);
        this.B = parseLong;
        String a2 = aw.a("group_id = ", parseLong);
        this.y = a2;
        this.z = aw.a("group_id = ", parseLong) + " AND " + m65.m("scan_face") + " AND is_recycled = 0  AND no_face = 0 ";
        this.A = a2;
        fue.j(this);
        this.b = fue;
        Z(G);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final Cursor A0(TimeNodeType timeNodeType) {
        String str;
        String columnOfType = TimeNodeType.columnOfType(timeNodeType);
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        String[] strArr = (String[]) Arrays.stream(qwb.h0()).map(new ggc(2)).toArray(new twe());
        String b = lda.b(columnOfType, ",count(*), MIN (datetaken), MAX (datetaken)");
        String R = R();
        if (R == null || R.isEmpty()) {
            str = "";
        } else {
            str = " WHERE ".concat(R);
        }
        StringBuilder a2 = yxh.a(" SELECT ", b, " FROM (");
        ydo.a(a2, J0(0, -1, this.z, H(), strArr), ") AS local_media", str, " GROUP BY ");
        a2.append(columnOfType);
        a2.append(" ORDER BY ");
        a2.append(H());
        aVar.f = a2.toString();
        return (Cursor) j35.b.d(aVar.a());
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final int C() {
        Cursor cursor;
        Exception e;
        if (this.F == -1) {
            Cursor cursor2 = null;
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 8;
                aVar.f = new String[]{GalleryOpenProvider.COLUMN_MEDIA_ID};
                aVar.g = this.y;
                aVar.i = GalleryOpenProvider.COLUMN_MEDIA_ID;
                aVar.m = new e93();
                cursor = (Cursor) j35.b.c(new ebi(aVar));
            } catch (Exception e2) {
                e = e2;
                cursor = null;
            } catch (Throwable th) {
                th = th;
                cursor = cursor2;
                yfa.a(cursor);
                throw th;
            }
            if (cursor != null) {
                try {
                } catch (Exception e3) {
                    e = e3;
                    try {
                        kg8.K("PersonAlbum", "getMemoriesItemCount exception:" + e, null);
                        yfa.a(cursor);
                        return this.F;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        cursor = cursor2;
                        yfa.a(cursor);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    yfa.a(cursor);
                    throw th;
                }
                if (cursor.getCount() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    while (cursor.moveToNext()) {
                        arrayList.add(Long.valueOf(cursor.getLong(columnIndex)));
                    }
                    if (arrayList.isEmpty()) {
                        yfa.a(cursor);
                        return 0;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("media_id IN (");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append(((Long) it.next()).longValue());
                        sb.append(",");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(") AND ");
                    sb.append(gvc.s(zt4.f13129a));
                    sb.append(" AND ");
                    sb.append("media_type = 1");
                    ebi.a aVar2 = new ebi.a();
                    aVar2.f6623a = 0;
                    aVar2.b = 0;
                    aVar2.f = new String[]{"count(media_id)"};
                    aVar2.g = m65.b(sb.toString(), R());
                    aVar2.m = new gw4();
                    Integer num = (Integer) j35.b.c(new ebi(aVar2));
                    if (num != null) {
                        this.F = num.intValue();
                    }
                    yfa.a(cursor);
                }
            }
            yfa.a(cursor);
            return 0;
        }
        return this.F;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> D(int i, int i2) {
        return I0(i, i2, true);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String E() {
        Pair<String, uni> H0;
        if (this.C == null && (H0 = H0()) != null) {
            this.C = (String) H0.first;
            this.E = (uni) H0.second;
        }
        if (this.C == null) {
            this.C = "";
        }
        if (this.B == 2 && TextUtils.isEmpty(this.C)) {
            this.C = zt4.f13129a.getResources().getString(R$string.model_ambiguous_face_album);
        }
        return this.C;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String G() {
        Pair<String, uni> H0;
        if (this.E == null && (H0 = H0()) != null) {
            this.C = (String) H0.first;
            this.E = (uni) H0.second;
        }
        if (this.C == null) {
            this.C = "";
        }
        if (this.E == null) {
            this.E = new uni("", RelationShipType.NONE.ordinal());
        }
        if (this.B == 2 && TextUtils.isEmpty(this.C)) {
            this.C = zt4.f13129a.getResources().getString(R$string.model_ambiguous_face_album);
        }
        uni uni = this.E;
        return a4f.c(uni.b, uni.f10899a);
    }

    public final String G0(boolean z) {
        String str;
        String str2 = " DESC";
        if (r0()) {
            str = " ASC";
        } else {
            str = str2;
        }
        if (z) {
            if (!str.equals(" ASC")) {
                str2 = " ASC";
            }
            str = str2;
        }
        return k03.b("scan_face_view.datetaken", str, ",local_id", str);
    }

    public final Pair<String, uni> H0() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 9;
        aVar.f = new String[]{"group_name", "relation_type", "custom_relation"};
        aVar.g = "group_id = " + this.B;
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            try {
                if (cursor.getCount() > 0 && cursor.moveToNext()) {
                    int columnIndex = cursor.getColumnIndex("group_name");
                    int columnIndex2 = cursor.getColumnIndex("relation_type");
                    int columnIndex3 = cursor.getColumnIndex("custom_relation");
                    String string = cursor.getString(columnIndex);
                    int i = cursor.getInt(columnIndex2);
                    String string2 = cursor.getString(columnIndex3);
                    Pattern pattern = jyl.f6094a;
                    if (string == null) {
                        string = "";
                    }
                    if (string2 == null) {
                        string2 = "";
                    }
                    Pair<String, uni> pair = new Pair<>(string, new uni(string2, i));
                    cursor.close();
                    return pair;
                }
            } catch (Throwable th) {
                try {
                    cursor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (cursor == null) {
            return null;
        }
        cursor.close();
        return null;
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    public List<fue> I(int i, int i2) {
        fue fue;
        Cursor K0 = K0(i, i2, G0(false), null, false, fo7.f4222a);
        try {
            Intrinsics.checkNotNullParameter(this, "mediaSet");
            ArrayList arrayList = new ArrayList();
            if (K0 == null) {
                kg8.o("FaceItemPathConvert", "convert cursor is null!", null);
            } else if (K0.getCount() <= 0) {
                kg8.K("FaceItemPathConvert", "convert cursor is empty!", null);
            } else {
                while (K0.moveToNext()) {
                    int i3 = K0.getInt(1);
                    int i4 = K0.getInt(2);
                    if (i3 == 1) {
                        fue = uvb.q0.c(i4);
                    } else {
                        fue = lxb.n0.c(i4);
                    }
                    Intrinsics.checkNotNull(fue);
                    arrayList.add(fue);
                }
            }
            if (K0 != null) {
                K0.close();
            }
            return arrayList;
        } catch (Throwable th) {
            if (K0 != null) {
                try {
                    K0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.ArrayList I0(int r17, int r18, boolean r19) {
        /*
        // Method dump skipped, instructions count: 345
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uwe.I0(int, int, boolean):java.util.ArrayList");
    }

    public final String J0(int i, int i2, String str, String str2, String[] strArr) {
        StringBuilder a2 = wdo.a(" SELECT ");
        for (String str3 : strArr) {
            a2.append(str3);
            a2.append(",");
        }
        if (a2.lastIndexOf(",") == a2.length() - 1) {
            k35.b(a2, -1);
        }
        ydo.a(a2, " FROM ", "scan_face INNER JOIN local_media ON local_media._data = scan_face._data", " WHERE ", str);
        a2.append(" GROUP BY ");
        a2.append(GalleryOpenProvider.COLUMN_MEDIA_ID);
        if (!TextUtils.isEmpty(str2)) {
            a2.append(" ORDER BY ");
            a2.append(str2);
        }
        if (i2 > 0 && i >= 0) {
            a2.append(" LIMIT ");
            a2.append(i);
            a2.append(",");
            a2.append(i2);
        }
        return a2.toString();
    }

    @Nullable
    public final Cursor K0(int i, int i2, String str, String str2, boolean z, String[] strArr) {
        int i3;
        int i4;
        boolean isEmpty = ((HashMap) j0()).isEmpty();
        String str3 = this.y;
        if (isEmpty) {
            if (str2 != null && !str2.isEmpty()) {
                int length = strArr.length + 1;
                String[] strArr2 = new String[length];
                System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
                strArr2[length - 1] = str2;
                strArr = strArr2;
            }
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 8;
            aVar.f = strArr;
            aVar.g = str3;
            aVar.i = GalleryOpenProvider.COLUMN_MEDIA_ID;
            aVar.k = str;
            aVar.m = new e93();
            if (!z) {
                aVar.l = z51.b(i, ",", i2);
            }
            return (Cursor) j35.b.c(new ebi(aVar));
        }
        if (!z) {
            i4 = i;
            i3 = i2;
        } else {
            i4 = -1;
            i3 = -1;
        }
        String sb = m65.P("scan_face_view", strArr).toString();
        if (str2 != null && !str2.isEmpty()) {
            sb = fq.a(sb, ", ", str2);
        }
        String b = m65.b(lda.b("scan_face_view.", str3), R());
        gfi.a aVar2 = new gfi.a();
        aVar2.f6623a = 0;
        aVar2.b = 20;
        aVar2.f = m65.t(sb, new Pair("scan_face_view", "local_media"), new Pair(GalleryOpenProvider.COLUMN_MEDIA_ID, GalleryOpenProvider.COLUMN_MEDIA_ID), b, "scan_face_view.media_id", str, i4, i3);
        aVar2.g = null;
        aVar2.h = new e93();
        return (Cursor) cg2.a(aVar2);
    }

    public final HashMap L0(int i, int i2, ArrayList arrayList, boolean z) {
        Exception e;
        Cursor cursor;
        Throwable th;
        Throwable th2;
        fue fue;
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("media_id IN (");
        Cursor cursor2 = null;
        try {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 0;
            aVar.m = new e93();
            if (z) {
                aVar.l = i + "," + i2;
            }
            sb.append(String.join(",", (Set) arrayList.parallelStream().map(new oec(2)).collect(Collectors.toSet())));
            sb.append(")");
            if (z) {
                sb.append(" AND ");
                sb.append(gvc.s(zt4.f13129a));
            }
            aVar.f = qwb.h0();
            aVar.g = m65.b(sb.toString(), R());
            aVar.k = "datetaken DESC, _id DESC";
            cursor = (Cursor) j35.b.c(new ebi(aVar));
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        long j = cursor.getLong(0);
                        long j2 = cursor.getLong(1);
                        int i3 = cursor.getInt(14);
                        if (i3 == 1) {
                            fue = uvb.q0.d(j);
                        } else if (i3 == 3) {
                            fue = lxb.n0.d(j);
                        } else {
                            fue = null;
                        }
                        if (fue != null) {
                            hashMap.put(Long.valueOf(j2), qwb.j0(fue, cursor));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        try {
                            kg8.o("PersonAlbum", "getMediaItem, query LocalImage exception:" + e, null);
                            yfa.a(cursor);
                            return hashMap;
                        } catch (Throwable th3) {
                            cursor2 = cursor;
                            th = th3;
                            th2 = th;
                            cursor = cursor2;
                            yfa.a(cursor);
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                        yfa.a(cursor);
                        throw th2;
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            cursor = cursor2;
            yfa.a(cursor);
            throw th2;
        }
        yfa.a(cursor);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final List<qlc> M(int i, int i2) {
        return I0(i, i2, false);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "PersonAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final boolean V() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void e0(String str) {
        if (!Objects.equals(str, this.C)) {
            this.D = this.C;
        }
        this.C = str;
        if (str == null) {
            this.C = "";
        }
    }

    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc, com.oplus.gallery.business_lib.model.data.base.MediaObject
    public final long h() {
        return super.h() | 268435456;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final void m(wmc wmc) {
        super.m(wmc);
        if (wmc instanceof uwe) {
            ((uwe) wmc).D0(this.h);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:0x000e */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x00af */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.shc, com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.aiunit.vision.qlc> s() {
        /*
            r6 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r6.e
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L_0x000e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r0)
            return r6
        L_0x000e:
            r1 = 0
            com.oplus.aiunit.vision.ebi$a r2 = new com.oplus.aiunit.vision.ebi$a     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r2.<init>()     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r3 = 0
            r2.f6623a = r3     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r3 = 8
            r2.b = r3     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String[] r3 = com.oplus.aiunit.vision.co7.y0     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.Object r3 = r3.clone()     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String[] r3 = (java.lang.String[]) r3     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r2.f = r3     // Catch: Exception -> 0x00b7, all -> 0x00b4
            long r3 = r6.B     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String r5 = "group_id >= "
            r6.<init>(r5)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r6.append(r3)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String r5 = " AND group_id <= "
            r6.append(r5)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r6.append(r3)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String r6 = r6.toString()     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r2.g = r6     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.String r6 = "CASE WHEN is_chosen = 1 THEN 2 ELSE is_default_cover END DESC, best_score DESC LIMIT 1"
            r2.k = r6     // Catch: Exception -> 0x00b7, all -> 0x00b4
            com.oplus.aiunit.vision.e93 r6 = new com.oplus.aiunit.vision.e93     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r6.<init>()     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r2.m = r6     // Catch: Exception -> 0x00b7, all -> 0x00b4
            com.oplus.aiunit.vision.ebi r6 = new com.oplus.aiunit.vision.ebi     // Catch: Exception -> 0x00b7, all -> 0x00b4
            r6.<init>(r2)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            com.oplus.aiunit.vision.j35 r2 = com.oplus.aiunit.vision.j35.b     // Catch: Exception -> 0x00b7, all -> 0x00b4
            java.lang.Object r6 = r2.c(r6)     // Catch: Exception -> 0x00b7, all -> 0x00b4
            android.database.Cursor r6 = (android.database.Cursor) r6     // Catch: Exception -> 0x00b7, all -> 0x00b4
            if (r6 == 0) goto L_0x00a6
            int r1 = r6.getCount()     // Catch: Exception -> 0x00b1, all -> 0x00af
            if (r1 != 0) goto L_0x0060
            goto L_0x00a6
        L_0x0060:
            java.lang.String r1 = "_id"
            int r1 = r6.getColumnIndex(r1)     // Catch: Exception -> 0x00b1, all -> 0x00af
            java.lang.String r2 = "media_type"
            int r2 = r6.getColumnIndex(r2)     // Catch: Exception -> 0x00b1, all -> 0x00af
            boolean r3 = r6.moveToNext()     // Catch: Exception -> 0x00b1, all -> 0x00af
            if (r3 == 0) goto L_0x00a2
            int r1 = r6.getInt(r1)     // Catch: Exception -> 0x00b1, all -> 0x00af
            int r2 = r6.getInt(r2)     // Catch: Exception -> 0x00b1, all -> 0x00af
            r3 = 3
            if (r2 != r3) goto L_0x0080
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.v1l.g     // Catch: Exception -> 0x00b1, all -> 0x00af
            goto L_0x0082
        L_0x0080:
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.v1l.f     // Catch: Exception -> 0x00b1, all -> 0x00af
        L_0x0082:
            com.oplus.aiunit.vision.fue r1 = r2.c(r1)     // Catch: Exception -> 0x00b1, all -> 0x00af
            com.oplus.gallery.business_lib.model.data.base.MediaObject r1 = com.oplus.aiunit.vision.j45.g(r1)     // Catch: Exception -> 0x00b1, all -> 0x00af
            com.oplus.aiunit.vision.qlc r1 = (com.oplus.aiunit.vision.qlc) r1     // Catch: Exception -> 0x00b1, all -> 0x00af
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.co7     // Catch: Exception -> 0x00b1, all -> 0x00af
            if (r2 == 0) goto L_0x0096
            r2 = r1
            com.oplus.aiunit.vision.co7 r2 = (com.oplus.aiunit.vision.co7) r2     // Catch: Exception -> 0x00b1, all -> 0x00af
            r2.i0(r6)     // Catch: Exception -> 0x00b1, all -> 0x00af
        L_0x0096:
            r0.add(r1)     // Catch: Exception -> 0x00b1, all -> 0x00af
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: Exception -> 0x00b1, all -> 0x00af
            r1.<init>(r0)     // Catch: Exception -> 0x00b1, all -> 0x00af
            com.oplus.aiunit.vision.yfa.a(r6)
            return r1
        L_0x00a2:
            com.oplus.aiunit.vision.yfa.a(r6)
            goto L_0x00c3
        L_0x00a6:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: Exception -> 0x00b1, all -> 0x00af
            r0.<init>()     // Catch: Exception -> 0x00b1, all -> 0x00af
            com.oplus.aiunit.vision.yfa.a(r6)
            return r0
        L_0x00af:
            r0 = move-exception
            goto L_0x00ca
        L_0x00b1:
            r0 = move-exception
            r1 = r6
            goto L_0x00b9
        L_0x00b4:
            r6 = move-exception
            r0 = r6
            goto L_0x00c9
        L_0x00b7:
            r6 = move-exception
            r0 = r6
        L_0x00b9:
            java.lang.String r6 = "PersonAlbum"
            java.lang.String r2 = "getCoverItems, query Faces failed!"
            com.oplus.aiunit.vision.kg8.o(r6, r2, r0)     // Catch: all -> 0x00b4
            com.oplus.aiunit.vision.yfa.a(r1)
        L_0x00c3:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            return r6
        L_0x00c9:
            r6 = r1
        L_0x00ca:
            com.oplus.aiunit.vision.yfa.a(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uwe.s():java.util.List");
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final String u(boolean z) {
        return m65.y(false);
    }

    @Override // com.oplus.aiunit.vision.shc
    public final void x0() {
        this.F = -1;
        this.C = null;
    }

    @Override // com.oplus.aiunit.vision.shc
    public final int[] z0() {
        if (((HashMap) j0()).isEmpty()) {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 9;
            aVar.f = new String[]{"num_all_faces", "num_image_faces", "num_video_faces"};
            aVar.g = this.A;
            aVar.m = new hn7();
            return (int[]) qci.a(aVar);
        }
        StringBuilder sb = new StringBuilder(" SELECT media_type,count(*) FROM (");
        StringBuilder sb2 = new StringBuilder("group_id >= ");
        long j = this.B;
        sb2.append(j);
        sb2.append(" AND group_id <= ");
        sb2.append(j);
        sb.append(m65.s("local_media.media_type", new Pair("scan_face", "local_media"), new Pair("_data", "_data"), m65.b(m65.b(m65.m("scan_face") + " AND is_hide = 0  AND is_recycled = 0  AND no_face = 0  AND group_id > 2 AND media_id > 0 ", sb2.toString()), R()), "local_media._data"));
        sb.append(")");
        String sb3 = sb.toString();
        gfi.a aVar2 = new gfi.a();
        aVar2.f6623a = 0;
        aVar2.b = 20;
        aVar2.f = sb3;
        aVar2.g = null;
        aVar2.h = new iw4();
        return (int[]) cg2.a(aVar2);
    }
}
