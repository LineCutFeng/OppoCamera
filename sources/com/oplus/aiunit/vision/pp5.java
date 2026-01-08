package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.util.Pair;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.qx9;
import com.oplus.aiunit.vision.xyj;
import com.oplus.aiunit.vision.yja;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ServerHostRequest.kt */
/* loaded from: classes6.dex */
public final class pp5 {

    /* renamed from: a  reason: collision with root package name */
    public final wb7 f8595a;
    public final j0c b;
    public final o3a c;
    public final xp5 d;
    public final wh5 e;

    /* compiled from: ServerHostRequest.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<yja, eka> {
        final /* synthetic */ aka $handle;
        final /* synthetic */ yja $this_sendRequest;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yja yja, aka aka) {
            super(1);
            this.$this_sendRequest = yja;
            this.$handle = aka;
        }

        public final eka invoke(yja yja) {
            Intrinsics.checkNotNullParameter(yja, "it");
            return this.$handle.a(this.$this_sendRequest);
        }
    }

    public pp5(wb7 wb7, j0c j0c, o3a o3a, xp5 xp5, wh5 wh5) {
        Intrinsics.checkNotNullParameter(wb7, "env");
        Intrinsics.checkNotNullParameter(xp5, "hostContainer");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        this.f8595a = wb7;
        this.b = j0c;
        this.c = o3a;
        this.d = xp5;
        this.e = wh5;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:126:0x0210 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:132:0x01b7 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: ? super RESULT */
    /* JADX DEBUG: Multi-variable search result rejected for r1v18, resolved type: ? super RESULT */
    /* JADX DEBUG: Multi-variable search result rejected for r1v23, resolved type: ? super RESULT */
    /* JADX DEBUG: Multi-variable search result rejected for r1v24, resolved type: ? super RESULT */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v42. Raw type applied. Possible types: RESULT, ? super RESULT */
    /* JADX DEBUG: Type inference failed for r1v46. Raw type applied. Possible types: java.lang.Object, ? super RESULT */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01cb, code lost:
        r9 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x01cd, code lost:
        r9 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x01ce, code lost:
        if (r9 == false) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x01d0, code lost:
        com.oplus.aiunit.vision.qx9.k.getClass();
        r9 = (com.oplus.aiunit.vision.cpa) com.oplus.aiunit.vision.qx9.c.b(com.oplus.aiunit.vision.cpa.class);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01db, code lost:
        if (r9 == null) goto L_0x01e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x01dd, code lost:
        r9 = r9.a(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x01e2, code lost:
        r9 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x01e3, code lost:
        if (r9 == null) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x01e5, code lost:
        r1 = b(com.oplus.aiunit.vision.o58.a(new java.lang.StringBuilder(), r9.f5392a, "://", r8), r9.d, r13);
        r8 = r13.f12655a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01f8, code lost:
        if (r8 == null) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01fa, code lost:
        r1 = (java.lang.Object) r8.invoke(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01ff, code lost:
        r1 = (java.lang.Object) null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0200, code lost:
        r8 = r13.b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x0202, code lost:
        if (r8 == null) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x020e, code lost:
        if (r8.invoke(r1).booleanValue() != true) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0210, code lost:
        return (RESULT) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0145, code lost:
        if (r1 != null) goto L_0x0147;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0147, code lost:
        r7 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0155, code lost:
        if (r1 != null) goto L_0x0147;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x015d, code lost:
        if (r7.length() <= 0) goto L_0x0161;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x015f, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0161, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0162, code lost:
        if (r1 == false) goto L_0x0196;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0164, code lost:
        r1 = r12.b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0166, code lost:
        if (r1 == null) goto L_0x0177;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0168, code lost:
        com.oplus.aiunit.vision.j0c.b(r1, "DnsServerHost.Client", com.oplus.aiunit.vision.if3.a("get ", r7, " ip info is null and retry use domain "), null, 12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0177, code lost:
        r1 = b(r7, null, r13);
        r8 = r13.f12655a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x017d, code lost:
        if (r8 == null) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x017f, code lost:
        r1 = (java.lang.Object) r8.invoke(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0184, code lost:
        r1 = (java.lang.Object) null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0185, code lost:
        r8 = r13.b;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0187, code lost:
        if (r8 == null) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0189, code lost:
        r8 = r8.invoke(r1).booleanValue();
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0193, code lost:
        if (r8 != true) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0195, code lost:
        return (RESULT) r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0196, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0197, code lost:
        r0 = r0.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0199, code lost:
        if (r0 == null) goto L_0x01a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x019b, code lost:
        r0 = (java.util.List) r0.invoke();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01a1, code lost:
        if (r0 == null) goto L_0x01a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01a4, code lost:
        r0 = new java.util.ArrayList();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b1, code lost:
        if ((!r0.isEmpty()) == false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01b3, code lost:
        r0 = r0.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01bb, code lost:
        if (r0.hasNext() == false) goto L_0x0210;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01bd, code lost:
        r8 = (java.lang.String) r0.next();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01c3, code lost:
        if (r8 == null) goto L_0x01b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x01c9, code lost:
        if (r8.length() <= 0) goto L_0x01cd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final <RESULT> RESULT a(com.oplus.aiunit.vision.yp5<RESULT> r13) {
        /*
        // Method dump skipped, instructions count: 529
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pp5.a(com.oplus.aiunit.vision.yp5):java.lang.Object");
    }

    public final <RESULT> xyj b(String str, String str2, yp5<RESULT> yp5) {
        String str3;
        Map<String, String> map;
        StringBuilder a2 = wdo.a(str);
        a2.append(yp5.c);
        String sb = a2.toString();
        Intrinsics.checkNotNullParameter(sb, MapBundleKey.MapObjKey.OBJ_URL);
        e8n e8n = new e8n(sb);
        for (Map.Entry<String, String> entry : yp5.f.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Intrinsics.checkNotNullParameter(value, "value");
            if (key != null && key.length() > 0) {
                e8n.f3585a.add(new Pair<>(key, value));
            }
        }
        String a3 = e8n.a();
        yja.a aVar = new yja.a();
        Intrinsics.checkParameterIsNotNull(a3, MapBundleKey.MapObjKey.OBJ_URL);
        aVar.f12578a = a3;
        if (str2 != null) {
            aVar.a(HttpHeaders.HOST, str2);
        }
        aVar.a(HttpHeaders.CONNECTION, "Close");
        aVar.a("Accept-Security", "v2");
        qx9.k.getClass();
        Object b = qx9.c.b(l3a.class);
        Intrinsics.checkNotNull(b);
        aVar.a("Package-Name", ((l3a) b).c());
        boolean z = yp5.g;
        wh5 wh5 = this.e;
        if (z) {
            wh5.getClass();
            Intrinsics.checkNotNullParameter(str, "host");
            StringBuilder sb2 = new StringBuilder();
            Intrinsics.checkNotNullParameter(str, "host");
            String b2 = lda.b("gslb_cmd_ver_host_", str);
            SharedPreferences sharedPreferences = wh5.e;
            sb2.append(sharedPreferences.getLong(b2, 0));
            sb2.append(FileHighlighter.PARAMS_DIVIDER);
            sb2.append(sharedPreferences.getLong("gslb_cmd_ver_global", 0));
            aVar.a("TAP-GSLB", sb2.toString());
        } else {
            aVar.a("TAP-GSLB-KEY", wh5.b());
        }
        for (Map.Entry<String, String> entry2 : yp5.e.entrySet()) {
            aVar.a(entry2.getKey(), entry2.getValue());
        }
        aVar.c(2000, 2000, 2000);
        j0c j0c = this.b;
        if (j0c != null) {
            j0c.b(j0c, "DnsServerHost.Client", "request dns server: " + e8n.a() + " ,header:" + aVar.b + ", hostInHeader:" + str2 + ", fast:true", null, 12);
        }
        try {
            eka c = c(aVar.b());
            if (c == null || (map = c.c) == null) {
                str3 = null;
            } else {
                str3 = map.get("TAP-GSLB-KEY");
            }
            wh5.a(str3);
            return xyj.a.a("DnsServerHost.Client", a3, c, yp5.d, this.f8595a, this.b);
        } catch (Exception e) {
            if (j0c != null) {
                j0c.b(j0c, "DnsServerHost.Client", sn4.a("dns server failed ", e), null, 12);
            }
            return new xyj(null, false, null, e.toString());
        }
    }

    public final eka c(yja yja) {
        eka c;
        Intrinsics.checkNotNullParameter(yja, "$this$sendRequest");
        qx9.k.getClass();
        Object b = qx9.c.b(aka.class);
        if (b != null) {
            aka aka = (aka) b;
            o3a o3a = this.c;
            if (o3a == null || (c = o3a.c(yja, new a(yja, aka))) == null) {
                return aka.a(yja);
            }
            return c;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.heytap.common.iinterface.IRequestHandler");
    }
}
