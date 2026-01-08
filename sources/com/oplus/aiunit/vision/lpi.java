package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyAllowListParser.kt */
/* loaded from: classes4.dex */
public final class lpi extends zm1 {
    public static final Lazy<String> f = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<String[]> g = LazyKt.lazy(a.INSTANCE);
    public final Context c;
    public final String d = "tracker_allow_list_config";
    public String e = "";

    /* compiled from: PrivacyAllowListParser.kt */
    /* loaded from: classes4.dex */
    public static final class a extends Lambda implements Function0<String[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return new String[]{"version", "xml"};
        }
    }

    /* compiled from: PrivacyAllowListParser.kt */
    /* loaded from: classes4.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return new Uri.Builder().scheme("content").authority("com.oplus.romupdate.provider.db").path("update_list").build().toString();
        }
    }

    /* compiled from: PrivacyAllowListParser.kt */
    /* loaded from: classes4.dex */
    public static final class c {
    }

    static {
        new c();
    }

    public lpi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("tracker_allow_list_config", "xmlName");
        this.c = context;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: com.oplus.tool.trackinglib.GLog$LogEnum */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Throwable, java.lang.Exception, java.io.InputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0071, code lost:
        if (r0 == null) goto L_0x0086;
     */
    @Override // com.oplus.aiunit.vision.zm1
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.io.InputStream a() {
        /*
            r12 = this;
            android.content.Context r0 = r12.c
            android.content.ContentResolver r0 = r0.getContentResolver()
            kotlin.Lazy<java.lang.String> r1 = com.oplus.aiunit.vision.lpi.f
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            android.net.Uri r2 = android.net.Uri.parse(r2)
            android.content.ContentProviderClient r0 = r0.acquireUnstableContentProviderClient(r2)
            java.lang.String r2 = "PrivacyAllowListParser"
            r10 = 0
            if (r0 != 0) goto L_0x001c
            goto L_0x0071
        L_0x001c:
            java.lang.Object r1 = r1.getValue()     // Catch: Exception -> 0x007d, all -> 0x007b
            java.lang.String r1 = (java.lang.String) r1     // Catch: Exception -> 0x007d, all -> 0x007b
            android.net.Uri r4 = android.net.Uri.parse(r1)     // Catch: Exception -> 0x007d, all -> 0x007b
            kotlin.Lazy<java.lang.String[]> r1 = com.oplus.aiunit.vision.lpi.g     // Catch: Exception -> 0x007d, all -> 0x007b
            java.lang.Object r1 = r1.getValue()     // Catch: Exception -> 0x007d, all -> 0x007b
            r5 = r1
            java.lang.String[] r5 = (java.lang.String[]) r5     // Catch: Exception -> 0x007d, all -> 0x007b
            java.lang.String r6 = "filterName=?"
            r1 = 1
            java.lang.String[] r7 = new java.lang.String[r1]     // Catch: Exception -> 0x007d, all -> 0x007b
            java.lang.String r3 = r12.d     // Catch: Exception -> 0x007d, all -> 0x007b
            r11 = 0
            r7[r11] = r3     // Catch: Exception -> 0x007d, all -> 0x007b
            r8 = 0
            r9 = 0
            r3 = r0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9)     // Catch: Exception -> 0x007d, all -> 0x007b
            if (r3 != 0) goto L_0x0043
            goto L_0x0071
        L_0x0043:
            java.io.Closeable r3 = (java.io.Closeable) r3     // Catch: Exception -> 0x007d, all -> 0x007b
            r4 = r3
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x0074
            boolean r5 = r4.moveToFirst()     // Catch: all -> 0x0074
            if (r5 == 0) goto L_0x0065
            int r2 = r4.getInt(r11)     // Catch: all -> 0x0074
            r12.f13052a = r2     // Catch: all -> 0x0074
            java.lang.String r1 = r4.getString(r1)     // Catch: all -> 0x0074
            java.lang.String r2 = "cursor.getString(INDEX_XML)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: all -> 0x0074
            java.lang.String r2 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)     // Catch: all -> 0x0074
            r12.e = r1     // Catch: all -> 0x0074
            goto L_0x006c
        L_0x0065:
            java.lang.String r1 = "loadXmlFromRemote, not found remote xml."
            com.oplus.tool.trackinglib.GLog$LogEnum r4 = com.oplus.tool.trackinglib.GLog.f16206a     // Catch: all -> 0x0074
            r4.d(r2, r1, r10)     // Catch: all -> 0x0074
        L_0x006c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0074
            kotlin.io.CloseableKt.closeFinally(r3, r10)     // Catch: Exception -> 0x007d, all -> 0x007b
        L_0x0071:
            if (r0 != 0) goto L_0x0083
            goto L_0x0086
        L_0x0074:
            r1 = move-exception
            throw r1     // Catch: all -> 0x0076
        L_0x0076:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r1)     // Catch: Exception -> 0x007d, all -> 0x007b
            throw r2     // Catch: Exception -> 0x007d, all -> 0x007b
        L_0x007b:
            r12 = move-exception
            goto L_0x00b4
        L_0x007d:
            r1 = move-exception
            java.lang.String r2 = "loadXmlFromRemote, error:"
            com.oplus.tool.trackinglib.GLog.b(r2, r1)     // Catch: all -> 0x007b
        L_0x0083:
            r0.close()
        L_0x0086:
            java.lang.String r0 = r12.e
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0094
            java.lang.String r12 = "getInputStream, xml is null"
            com.oplus.tool.trackinglib.GLog.b(r12, r10)
            return r10
        L_0x0094:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: Exception -> 0x00ad
            java.lang.String r12 = r12.e     // Catch: Exception -> 0x00ad
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: Exception -> 0x00ad
            java.lang.String r2 = "UTF_8"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: Exception -> 0x00ad
            byte[] r12 = r12.getBytes(r1)     // Catch: Exception -> 0x00ad
            java.lang.String r1 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)     // Catch: Exception -> 0x00ad
            r0.<init>(r12)     // Catch: Exception -> 0x00ad
            r10 = r0
            goto L_0x00b3
        L_0x00ad:
            r12 = move-exception
            java.lang.String r0 = "getInputStream, error: "
            com.oplus.tool.trackinglib.GLog.b(r0, r12)
        L_0x00b3:
            return r10
        L_0x00b4:
            r0.close()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lpi.a():java.io.InputStream");
    }
}
