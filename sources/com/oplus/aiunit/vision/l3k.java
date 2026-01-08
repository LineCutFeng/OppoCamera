package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import com.oplus.dmp.sdk.GlobalContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SettingsMenuIconUtils.kt */
/* loaded from: classes8.dex */
public final class l3k {
    public static final a b = new a();
    @SuppressLint({"StaticFieldLeak"})
    public static volatile l3k c;

    /* renamed from: a  reason: collision with root package name */
    public final Context f6605a;

    /* compiled from: SettingsMenuIconUtils.kt */
    @SourceDebugExtension({"SMAP\nSettingsMenuIconUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsMenuIconUtils.kt\ncom/oplus/support/dmp/aiask/utils/SettingsMenuIconUtils$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
    }

    public l3k() {
        Context createPackageContext = GlobalContext.getContext().createPackageContext("com.android.settings", 1);
        Intrinsics.checkNotNullExpressionValue(createPackageContext, "createPackageContext(...)");
        this.f6605a = createPackageContext;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0029 A[Catch: XmlPullParserException -> 0x00c5, TryCatch #0 {XmlPullParserException -> 0x00c5, blocks: (B:3:0x000a, B:8:0x0014, B:10:0x001d, B:16:0x0029, B:18:0x0032, B:20:0x003f, B:22:0x0045, B:24:0x0049, B:26:0x006c, B:31:0x0082, B:33:0x0088, B:35:0x008e, B:37:0x009b, B:39:0x00a1, B:41:0x00b8, B:42:0x00bf), top: B:46:0x000a }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bf A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a(android.content.res.XmlResourceParser r11, java.lang.String r12) {
        /*
            r10 = this;
            java.lang.String r0 = "substring(...)"
            java.lang.String r1 = "@"
            java.lang.String r2 = "http://schemas.android.com/apk/res/android"
            java.lang.String r3 = "SettingsMenuIconUtils"
            r4 = 0
            int r5 = r11.getEventType()     // Catch: XmlPullParserException -> 0x00c5
        L_0x000e:
            r6 = 1
            if (r5 == r6) goto L_0x00d5
            r7 = 2
            if (r5 != r7) goto L_0x00bf
            java.lang.String r5 = "title"
            java.lang.String r5 = r11.getAttributeValue(r2, r5)     // Catch: XmlPullParserException -> 0x00c5
            if (r5 == 0) goto L_0x0026
            int r7 = r5.length()     // Catch: XmlPullParserException -> 0x00c5
            if (r7 != 0) goto L_0x0024
            goto L_0x0026
        L_0x0024:
            r7 = r4
            goto L_0x0027
        L_0x0026:
            r7 = r6
        L_0x0027:
            if (r7 != 0) goto L_0x00bf
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: XmlPullParserException -> 0x00c5
            boolean r7 = kotlin.text.StringsKt.K(r5, r1)     // Catch: XmlPullParserException -> 0x00c5
            if (r7 == 0) goto L_0x00bf
            java.lang.String r5 = r5.substring(r6)     // Catch: XmlPullParserException -> 0x00c5
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: XmlPullParserException -> 0x00c5
            java.lang.Integer r5 = kotlin.text.StringsKt.toIntOrNull(r5)     // Catch: XmlPullParserException -> 0x00c5
            if (r5 == 0) goto L_0x0044
            int r5 = r5.intValue()     // Catch: XmlPullParserException -> 0x00c5
            goto L_0x0045
        L_0x0044:
            r5 = r4
        L_0x0045:
            android.content.Context r7 = r10.f6605a     // Catch: XmlPullParserException -> 0x00c5
            if (r5 <= 0) goto L_0x00b8
            android.content.res.Resources r8 = r7.getResources()     // Catch: XmlPullParserException -> 0x00c5
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch: XmlPullParserException -> 0x00c5
            android.content.res.Resources$Theme r7 = r7.getTheme()     // Catch: XmlPullParserException -> 0x00c5
            r9[r4] = r7     // Catch: XmlPullParserException -> 0x00c5
            java.lang.String r5 = r8.getString(r5, r9)     // Catch: XmlPullParserException -> 0x00c5
            java.lang.String r7 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)     // Catch: XmlPullParserException -> 0x00c5
            r7 = 8209(0x2011, float:1.1503E-41)
            r8 = 45
            java.lang.String r7 = kotlin.text.StringsKt.B(r12, r7, r8)     // Catch: XmlPullParserException -> 0x00c5
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r7)     // Catch: XmlPullParserException -> 0x00c5
            if (r5 == 0) goto L_0x00bf
            java.lang.String r5 = "icon"
            java.lang.String r5 = r11.getAttributeValue(r2, r5)     // Catch: XmlPullParserException -> 0x00c5
            java.lang.String r7 = "getAttributeValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)     // Catch: XmlPullParserException -> 0x00c5
            int r7 = r5.length()     // Catch: XmlPullParserException -> 0x00c5
            if (r7 <= 0) goto L_0x007f
            r7 = r6
            goto L_0x0080
        L_0x007f:
            r7 = r4
        L_0x0080:
            if (r7 == 0) goto L_0x00bf
            int r7 = r5.length()     // Catch: XmlPullParserException -> 0x00c5
            if (r7 <= r6) goto L_0x00bf
            boolean r7 = kotlin.text.StringsKt.K(r5, r1)     // Catch: XmlPullParserException -> 0x00c5
            if (r7 == 0) goto L_0x00bf
            java.lang.String r10 = r5.substring(r6)     // Catch: XmlPullParserException -> 0x00c5
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r0)     // Catch: XmlPullParserException -> 0x00c5
            java.lang.Integer r10 = kotlin.text.StringsKt.toIntOrNull(r10)     // Catch: XmlPullParserException -> 0x00c5
            if (r10 == 0) goto L_0x00a0
            int r10 = r10.intValue()     // Catch: XmlPullParserException -> 0x00c5
            goto L_0x00a1
        L_0x00a0:
            r10 = r4
        L_0x00a1:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: XmlPullParserException -> 0x00c5
            r11.<init>()     // Catch: XmlPullParserException -> 0x00c5
            java.lang.String r12 = "****ICONID**** = "
            r11.append(r12)     // Catch: XmlPullParserException -> 0x00c5
            r11.append(r10)     // Catch: XmlPullParserException -> 0x00c5
            java.lang.String r11 = r11.toString()     // Catch: XmlPullParserException -> 0x00c5
            java.lang.Object[] r12 = new java.lang.Object[r4]     // Catch: XmlPullParserException -> 0x00c5
            com.oplus.dmp.sdk.common.log.Logger.d(r3, r11, r12)     // Catch: XmlPullParserException -> 0x00c5
            return r10
        L_0x00b8:
            java.lang.String r5 = "Empty Menu"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch: XmlPullParserException -> 0x00c5
            com.oplus.dmp.sdk.common.log.Logger.e(r3, r5, r6)     // Catch: XmlPullParserException -> 0x00c5
        L_0x00bf:
            int r5 = r11.next()     // Catch: XmlPullParserException -> 0x00c5
            goto L_0x000e
        L_0x00c5:
            r10 = move-exception
            java.lang.String r10 = r10.getMessage()
            java.lang.String r11 = "XmlPullParserException: "
            java.lang.String r10 = com.oplus.aiunit.vision.lda.b(r11, r10)
            java.lang.Object[] r11 = new java.lang.Object[r4]
            com.oplus.dmp.sdk.common.log.Logger.e(r3, r10, r11)
        L_0x00d5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.l3k.a(android.content.res.XmlResourceParser, java.lang.String):int");
    }
}
