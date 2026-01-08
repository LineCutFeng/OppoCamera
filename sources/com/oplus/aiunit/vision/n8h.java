package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PictureAlbum.java */
/* loaded from: classes8.dex */
public abstract class n8h extends shc {
    public static final Uri[] z = {jt8.b};
    public a y;

    /* compiled from: PictureAlbum.java */
    /* loaded from: classes8.dex */
    public interface a extends kda {
        String a();

        String g();
    }

    public n8h(Context context, fue fue) {
        super(context);
        fue.j(this);
        this.b = fue;
        Z(z);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public final kda B() {
        return this.y;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public Uri[] F(int i, int i2) {
        Object obj;
        xnc xnc = new xnc();
        String[] strArr = {"_id"};
        String b = z51.b(i, ",", i2);
        if (this.y == null) {
            String Q = Q();
            kg8.j(3, Q, "queryExtDb:mInputEntry is null,this = " + this);
            obj = null;
        } else {
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 3;
            aVar.b = 0;
            aVar.f = strArr;
            aVar.g = this.y.g();
            aVar.m = xnc;
            aVar.k = this.y.a();
            aVar.l = b;
            obj = aVar.b().a();
        }
        return (Uri[]) obj;
    }

    public int[] G0(int i) {
        return (int[]) H0(new ukc(), new String[]{"_id"}, z51.b(i, ",", 2500));
    }

    public final <Result> Result H0(s7a<Cursor, Result> s7a, String[] strArr, String str) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = strArr;
        aVar.g = R();
        aVar.m = s7a;
        aVar.k = H();
        aVar.l = str;
        return (Result) qci.a(aVar);
    }

    @Override // com.oplus.aiunit.vision.wmc
    public List<qlc> M(int i, int i2) {
        s6o.b();
        long currentTimeMillis = System.currentTimeMillis();
        List<qlc> list = (List) H0(new wlc(), this.y.getProjection(), z51.b(i, ",", i2));
        if (list == null) {
            list = new ArrayList<>();
        }
        String Q = Q();
        StringBuilder a2 = bl2.a("getSubMediaItem, start = ", i, ", count = ", i2, ", result = ");
        a2.append(list.size());
        a2.append(", query cost =");
        a2.append(System.currentTimeMillis() - currentTimeMillis);
        a2.append(" ms ");
        kg8.b(Q, 3, a2.toString());
        return list;
    }

    @Override // com.oplus.aiunit.vision.wmc
    public String Q() {
        return "PictureAlbum";
    }

    @Override // com.oplus.aiunit.vision.wmc
    public void d0(kda kda) {
        this.y = (a) kda;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007e, code lost:
        com.oplus.aiunit.vision.d61.b(r0, new java.lang.StringBuilder("getIndexOfItem: index no found. cost time="), Q(), 3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x008c, code lost:
        return -1;
     */
    @Override // com.oplus.aiunit.vision.wmc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int x(com.oplus.aiunit.vision.fue r10, int r11) {
        /*
            r9 = this;
            long r0 = java.lang.System.currentTimeMillis()
            r2 = 3
            r3 = -1
            java.lang.String r4 = r10.b     // Catch: Exception -> 0x000d
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: Exception -> 0x000d
            goto L_0x0029
        L_0x000d:
            r4 = move-exception
            java.lang.String r5 = r9.Q()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getIndexOfItem parse id fail, path:"
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r7 = ", error:"
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.l(r5, r2, r6, r4)
            r4 = r3
        L_0x0029:
            java.lang.String r5 = r9.Q()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "getIndexOfItem, path:"
            r6.<init>(r7)
            r6.append(r10)
            java.lang.String r10 = ", hint:"
            r6.append(r10)
            r6.append(r11)
            java.lang.String r10 = r6.toString()
            com.oplus.aiunit.vision.kg8.b(r5, r2, r10)
            if (r4 > 0) goto L_0x0049
            return r3
        L_0x0049:
            r10 = 0
            int r11 = java.lang.Math.max(r10, r11)
        L_0x004e:
            int[] r5 = r9.G0(r11)
            if (r5 == 0) goto L_0x007e
            int r6 = r5.length
            if (r6 != 0) goto L_0x0058
            goto L_0x007e
        L_0x0058:
            int r6 = r5.length
            r7 = r10
        L_0x005a:
            if (r7 >= r6) goto L_0x007b
            r8 = r5[r7]
            if (r4 != r8) goto L_0x0078
            java.lang.String r9 = r9.Q()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r3 = "getIndexOfItem, find index="
            r10.<init>(r3)
            int r11 = r11 + r7
            r10.append(r11)
            java.lang.String r3 = " cost time="
            r10.append(r3)
            com.oplus.aiunit.vision.d61.b(r0, r10, r9, r2)
            return r11
        L_0x0078:
            int r7 = r7 + 1
            goto L_0x005a
        L_0x007b:
            int r11 = r11 + 2500
            goto L_0x004e
        L_0x007e:
            java.lang.String r9 = r9.Q()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "getIndexOfItem: index no found. cost time="
            r10.<init>(r11)
            com.oplus.aiunit.vision.d61.b(r0, r10, r9, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n8h.x(com.oplus.aiunit.vision.fue, int):int");
    }

    @Override // com.oplus.aiunit.vision.shc
    public Integer y0() {
        return (Integer) H0(new gw4(), (String[]) m65.n.clone(), null);
    }
}
