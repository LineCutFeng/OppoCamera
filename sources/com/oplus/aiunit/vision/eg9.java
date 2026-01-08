package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: GslbHandler.kt */
/* loaded from: classes6.dex */
public final class eg9 {

    /* renamed from: a  reason: collision with root package name */
    public final j0c f3675a;
    public final ExecutorService b;
    public final SharedPreferences d;
    public final s0a f;
    public final ConcurrentHashMap<String, String> c = new ConcurrentHashMap<>();
    public final Object e = new Object();

    /* compiled from: GslbHandler.kt */
    /* loaded from: classes6.dex */
    public static final class a {
        public static final String a(int i) {
            switch (i) {
                case 1:
                    return "CMD_RESET_DN_UNIT_SET_1";
                case 2:
                    return "CMD_FORCE_LOCAL_DNS_2";
                case 3:
                    return "CMD_RESET_IP_LIST_3";
                case 4:
                    return "CMD_DIRECT_DN_UNIT_SET_4";
                case 5:
                    return "CMD_RESET_DN_LIST_5";
                case 6:
                    return "CMD_RESUME_HTTP_DNS_6";
                default:
                    return String.valueOf(i);
            }
        }
    }

    /* compiled from: GslbHandler.kt */
    /* loaded from: classes6.dex */
    public static final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ eg9 f3676a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ Ref.ObjectRef d;
        public final /* synthetic */ List e;

        public b(eg9 eg9, String str, String str2, Ref.ObjectRef objectRef, List list) {
            this.f3676a = eg9;
            this.b = str;
            this.c = str2;
            this.d = objectRef;
            this.e = list;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
            if (r3 != null) goto L_0x0037;
         */
        /* JADX WARNING: Removed duplicated region for block: B:124:0x0433  */
        /* JADX WARNING: Removed duplicated region for block: B:153:0x0173 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:154:0x017e A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:155:0x018f A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:156:0x01a2 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:157:0x01b5 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:158:0x01c3 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:165:0x0143 A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:179:0x0438 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
            // Method dump skipped, instructions count: 1200
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eg9.b.run():void");
        }
    }

    static {
        new a();
    }

    public eg9(s0a s0a) {
        Intrinsics.checkNotNullParameter(s0a, "httpDnsCore");
        this.f = s0a;
        wh5 wh5 = s0a.c;
        this.f3675a = wh5.d;
        this.b = wh5.g;
        this.d = wh5.e;
    }

    public static void c(SharedPreferences sharedPreferences, String str, long j) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "$this$hostVersion");
        Intrinsics.checkNotNullParameter(str, "host");
        sharedPreferences.edit().putLong("gslb_cmd_ver_host_".concat(str), j).apply();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.net.URL] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "headerValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            r0 = 1
            r1 = 0
            if (r10 == 0) goto L_0x0017
            int r2 = r10.length()
            if (r2 != 0) goto L_0x0015
            goto L_0x0017
        L_0x0015:
            r2 = r1
            goto L_0x0018
        L_0x0017:
            r2 = r0
        L_0x0018:
            if (r2 != 0) goto L_0x009f
            java.lang.String r2 = "https://"
            boolean r3 = kotlin.text.StringsKt.K(r10, r2)
            if (r3 != 0) goto L_0x0034
            java.lang.String r3 = "http://"
            boolean r3 = kotlin.text.StringsKt.K(r10, r3)
            if (r3 != 0) goto L_0x0034
            java.net.URL r3 = new java.net.URL
            java.lang.String r10 = com.oplus.aiunit.vision.lda.b(r2, r10)
            r3.<init>(r10)
            goto L_0x0039
        L_0x0034:
            java.net.URL r3 = new java.net.URL
            r3.<init>(r10)
        L_0x0039:
            r5.element = r3
            java.lang.String r10 = r3.getHost()
            if (r10 == 0) goto L_0x0042
            goto L_0x0044
        L_0x0042:
            java.lang.String r10 = ""
        L_0x0044:
            r3 = r10
            java.lang.String r10 = ";"
            java.lang.String[] r10 = new java.lang.String[]{r10}
            java.util.List r6 = kotlin.text.StringsKt.G(r11, r10)
            r10 = r6
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L_0x005d
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x005b
            goto L_0x005d
        L_0x005b:
            r10 = r1
            goto L_0x005e
        L_0x005d:
            r10 = r0
        L_0x005e:
            r2 = 12
            r4 = 0
            java.lang.String r7 = "Glsb Command Handler"
            com.oplus.aiunit.vision.j0c r8 = r9.f3675a
            if (r10 != 0) goto L_0x009a
            int r10 = r3.length()
            if (r10 != 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            r0 = r1
        L_0x006f:
            if (r0 == 0) goto L_0x0072
            goto L_0x009a
        L_0x0072:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r10 = r9.c
            boolean r0 = r10.containsKey(r3)
            if (r0 == 0) goto L_0x008c
            java.lang.Object r9 = r10.get(r3)
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r10 = " gslb cmd:"
            java.lang.String r11 = " is running"
            java.lang.String r9 = com.oplus.aiunit.vision.v83.a(r3, r10, r9, r11)
            com.oplus.aiunit.vision.j0c.b(r8, r7, r9, r4, r2)
            return
        L_0x008c:
            com.oplus.aiunit.vision.eg9$b r10 = new com.oplus.aiunit.vision.eg9$b
            r1 = r10
            r2 = r9
            r4 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            java.util.concurrent.ExecutorService r9 = r9.b
            r9.execute(r10)
            return
        L_0x009a:
            java.lang.String r9 = "gslb headerValue or host is null or empty "
            com.oplus.aiunit.vision.j0c.b(r8, r7, r9, r4, r2)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eg9.a(java.lang.String, java.lang.String):void");
    }

    public final long b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        return this.d.getLong("gslb_cmd_ver_host_" + str, 0);
    }
}
