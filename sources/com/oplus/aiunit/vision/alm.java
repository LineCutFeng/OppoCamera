package com.oplus.aiunit.vision;

import android.net.Uri;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: TraceUtils.kt */
/* loaded from: classes6.dex */
public final class alm {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f1983a;
    public static final a c = new a();
    public static final Regex b = new Regex("^((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})(\\.((2(5[0-5]|[0-4]\\d))|[0-1]?\\d{1,2})){3}$");

    /* compiled from: TraceUtils.kt */
    /* loaded from: classes6.dex */
    public static final class a {
        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
            if (new java.util.Random().nextInt(100000) < r7) goto L_0x0026;
         */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x002b  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x002d A[Catch: all -> 0x00b1, TryCatch #0 {all -> 0x00b1, blocks: (B:4:0x0007, B:9:0x001b, B:15:0x002d, B:17:0x0047, B:22:0x0051, B:24:0x0063, B:26:0x006b, B:28:0x0071, B:31:0x0079, B:33:0x0086, B:34:0x009e), top: B:38:0x0007 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static com.heytap.trace.TraceSegment a(java.lang.Integer r7, java.lang.String r8) {
            /*
                java.lang.String r0 = "-"
                java.lang.Class<com.oplus.aiunit.vision.l3a> r1 = com.oplus.aiunit.vision.l3a.class
                r2 = 0
                if (r7 == 0) goto L_0x00b1
                com.oplus.aiunit.vision.alm$a r3 = com.oplus.aiunit.vision.alm.c     // Catch: all -> 0x00b1
                int r7 = r7.intValue()     // Catch: all -> 0x00b1
                r3.getClass()     // Catch: all -> 0x00b1
                r3 = 0
                r4 = 1
                r5 = 100000(0x186a0, float:1.4013E-40)
                if (r7 < r5) goto L_0x0018
                goto L_0x0026
            L_0x0018:
                if (r7 > 0) goto L_0x001b
                goto L_0x0028
            L_0x001b:
                java.util.Random r6 = new java.util.Random     // Catch: all -> 0x00b1
                r6.<init>()     // Catch: all -> 0x00b1
                int r5 = r6.nextInt(r5)     // Catch: all -> 0x00b1
                if (r5 >= r7) goto L_0x0028
            L_0x0026:
                r7 = r4
                goto L_0x0029
            L_0x0028:
                r7 = r3
            L_0x0029:
                if (r7 != 0) goto L_0x002d
                goto L_0x00b1
            L_0x002d:
                java.util.UUID r7 = java.util.UUID.randomUUID()     // Catch: all -> 0x00b1
                java.lang.String r7 = r7.toString()     // Catch: all -> 0x00b1
                java.lang.String r5 = "UUID.randomUUID().toString()"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r5)     // Catch: all -> 0x00b1
                kotlin.text.Regex r5 = new kotlin.text.Regex     // Catch: all -> 0x00b1
                r5.<init>(r0)     // Catch: all -> 0x00b1
                java.lang.String r6 = ""
                java.lang.String r7 = r5.replace(r7, r6)     // Catch: all -> 0x00b1
                if (r8 == 0) goto L_0x004d
                int r5 = r8.length()     // Catch: all -> 0x00b1
                if (r5 != 0) goto L_0x004e
            L_0x004d:
                r3 = r4
            L_0x004e:
                if (r3 == 0) goto L_0x0051
                return r2
            L_0x0051:
                com.oplus.aiunit.vision.qx9$c r3 = com.oplus.aiunit.vision.qx9.k     // Catch: all -> 0x00b1
                r3.getClass()     // Catch: all -> 0x00b1
                java.lang.Object r3 = com.oplus.aiunit.vision.qx9.c.b(r1)     // Catch: all -> 0x00b1
                com.oplus.aiunit.vision.l3a r3 = (com.oplus.aiunit.vision.l3a) r3     // Catch: all -> 0x00b1
                com.heytap.trace.TraceSegment r4 = new com.heytap.trace.TraceSegment     // Catch: all -> 0x00b1
                r4.<init>()     // Catch: all -> 0x00b1
                if (r3 == 0) goto L_0x009e
                java.lang.Object r1 = com.oplus.aiunit.vision.qx9.c.b(r1)     // Catch: all -> 0x00b1
                com.oplus.aiunit.vision.l3a r1 = (com.oplus.aiunit.vision.l3a) r1     // Catch: all -> 0x00b1
                if (r1 == 0) goto L_0x0070
                java.lang.String r1 = r1.c()     // Catch: all -> 0x00b1
                goto L_0x0071
            L_0x0070:
                r1 = r2
            L_0x0071:
                boolean r5 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x00b1
                if (r5 != 0) goto L_0x0086
                if (r1 == 0) goto L_0x0085
                kotlin.text.Regex r5 = new kotlin.text.Regex     // Catch: all -> 0x00b1
                java.lang.String r6 = "\\."
                r5.<init>(r6)     // Catch: all -> 0x00b1
                java.lang.String r1 = r5.replace(r1, r0)     // Catch: all -> 0x00b1
                goto L_0x0086
            L_0x0085:
                r1 = r2
            L_0x0086:
                r4.setAppPackage(r1)     // Catch: all -> 0x00b1
                java.lang.String r0 = r3.d()     // Catch: all -> 0x00b1
                r4.setAppVersion(r0)     // Catch: all -> 0x00b1
                java.lang.String r0 = r3.a()     // Catch: all -> 0x00b1
                r4.setModel(r0)     // Catch: all -> 0x00b1
                java.lang.String r0 = r3.b()     // Catch: all -> 0x00b1
                r4.setBrand(r0)     // Catch: all -> 0x00b1
            L_0x009e:
                r4.setTraceId(r7)     // Catch: all -> 0x00b1
                java.lang.String r7 = "1.1"
                r4.setLevel(r7)     // Catch: all -> 0x00b1
                long r0 = com.oplus.aiunit.vision.ram.a()     // Catch: all -> 0x00b1
                r4.setStartTime(r0)     // Catch: all -> 0x00b1
                r4.setMethodName(r8)     // Catch: all -> 0x00b1
                return r4
            L_0x00b1:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.alm.a.a(java.lang.Integer, java.lang.String):com.heytap.trace.TraceSegment");
        }

        public static String b(String str, String str2, String str3) {
            boolean z;
            boolean z2;
            boolean z3;
            int i;
            boolean z4;
            Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
            Intrinsics.checkNotNullParameter(str2, "method");
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "httpUrl");
            String host = parse.getHost();
            boolean z5 = false;
            if (host == null || host.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !alm.b.matches(host)) {
                str3 = host;
            }
            if (str3 == null) {
                return null;
            }
            int length = str3.length() - 1;
            int i2 = 0;
            boolean z6 = false;
            while (i2 <= length) {
                if (!z6) {
                    i = i2;
                } else {
                    i = length;
                }
                if (Intrinsics.compare((int) str3.charAt(i), 32) <= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!z6) {
                    if (!z4) {
                        z6 = true;
                    } else {
                        i2++;
                    }
                } else if (!z4) {
                    break;
                } else {
                    length--;
                }
            }
            String obj = str3.subSequence(i2, length + 1).toString();
            if (obj.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return null;
            }
            if (obj.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                Iterator<String> it = alm.f1983a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (StringsKt__StringsKt.contains$default(obj, it.next(), false, 2, (Object) null)) {
                            z5 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!z5) {
                StringBuilder b = zm7.b(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                b.append(parse.getScheme());
                b.append("://");
                b.append(obj);
                return b.toString();
            }
            String encodedPath = parse.getEncodedPath();
            if (encodedPath != null) {
                encodedPath = new Regex("TOKEN_.{30}").replace(new Regex("\\d{7,}").replace(encodedPath, "**"), "TOKEN_**");
            }
            StringBuilder b2 = zm7.b(str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            b2.append(parse.getScheme());
            b2.append("://");
            b2.append(obj);
            b2.append(encodedPath);
            return b2.toString();
        }
    }

    static {
        StringBuilder sb = new StringBuilder(".");
        byte[] bArr = fy6.f4338a;
        Intrinsics.checkNotNullParameter(bArr, "by");
        Charset forName = Charset.forName(UCHeaderHelperV2.UTF_8);
        Intrinsics.checkNotNullExpressionValue(forName, "Charset.forName(\"utf-8\")");
        sb.append(new String(bArr, forName));
        sb.append("mobile.");
        f1983a = CollectionsKt.listOf((Object[]) new String[]{".heytapmobi.", ".heytapmobile.", sb.toString()});
    }
}
