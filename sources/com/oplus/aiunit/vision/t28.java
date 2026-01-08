package com.oplus.aiunit.vision;

import com.oplus.anim.parser.moshi.JsonReader;
import com.oplus.anim.parser.moshi.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Request;
import org.apache.commons.codec.language.Soundex;

/* compiled from: FlawScanner.kt */
@SourceDebugExtension({"SMAP\nFlawScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawScanner.kt\ncom/oplus/gallery/framework/abilities/scan/flaw/FlawScanner$queryScanData$1\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n112#2:182\n1603#3,9:183\n1855#3:192\n1856#3:194\n1612#3:195\n1#4:193\n*S KotlinDebug\n*F\n+ 1 FlawScanner.kt\ncom/oplus/gallery/framework/abilities/scan/flaw/FlawScanner$queryScanData$1\n*L\n152#1:182\n154#1:183,9\n154#1:192\n154#1:194\n154#1:195\n154#1:193\n*E\n"})
/* loaded from: classes9.dex */
public final class t28 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile long f10190a;

    public static final boolean a(bi biVar) {
        Intrinsics.checkNotNullParameter(biVar, "<this>");
        if (biVar.d.invoke().booleanValue() || biVar.e.invoke().booleanValue() || !biVar.f.invoke().booleanValue()) {
            return true;
        }
        return false;
    }

    public static final vhh b(vhh vhh) {
        Intrinsics.checkNotNullParameter(vhh, "<this>");
        if (vhh instanceof eih) {
            return eih.f((eih) vhh, false, 0, false, 62);
        }
        if (vhh instanceof gih) {
            return gih.f((gih) vhh, false, 0, false, 510);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static Annotation c(Request request, Class cls) {
        Method method;
        if (request == null || (method = ((g9b) request.tag(g9b.class)).f4478a) == null) {
            return null;
        }
        Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
        for (Annotation annotation : declaredAnnotations) {
            if (annotation.annotationType().equals(cls)) {
                return annotation;
            }
        }
        return null;
    }

    public static final String d(Locale locale) {
        if (locale == null) {
            return "";
        }
        return locale.getLanguage() + Soundex.SILENT_MARKER + locale.getCountry();
    }

    public static qv0 e(a aVar, ky6 ky6) {
        return new qv0(kfb.a(aVar, ky6, 1.0f, rk4.f9517a, false));
    }

    public static tv0 f(JsonReader jsonReader, ky6 ky6, boolean z) {
        float f;
        if (z) {
            f = s9n.c();
        } else {
            f = 1.0f;
        }
        return new tv0(kfb.a(jsonReader, ky6, f, fw5.f4303a, false));
    }

    public static xv0 g(a aVar, ky6 ky6) {
        return new xv0(kfb.a(aVar, ky6, 1.0f, rk5.f9518a, false));
    }

    public static cw0 h(a aVar, ky6 ky6) {
        return new cw0(kfb.a(aVar, ky6, s9n.c(), chh.f2799a, true));
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0086 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.s7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object convert(java.lang.Object r7) {
        /*
            r6 = this;
            android.database.Cursor r7 = (android.database.Cursor) r7
            if (r7 != 0) goto L_0x000a
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x0098
        L_0x000a:
            int r6 = r7.getCount()
            if (r6 > 0) goto L_0x0016
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            goto L_0x0098
        L_0x0016:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String r0 = "labelIds"
            int r0 = r7.getColumnIndex(r0)
        L_0x0021:
            boolean r1 = r7.moveToNext()
            if (r1 == 0) goto L_0x0098
            r1 = 0
            int r1 = r7.getInt(r1)
            r2 = 14
            int r2 = r7.getInt(r2)
            r3 = 1
            if (r2 == r3) goto L_0x0040
            r3 = 3
            if (r2 == r3) goto L_0x0039
            goto L_0x0021
        L_0x0039:
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.lxb.n0
            com.oplus.aiunit.vision.fue r1 = r2.c(r1)
            goto L_0x0046
        L_0x0040:
            com.oplus.aiunit.vision.fue r2 = com.oplus.aiunit.vision.uvb.q0
            com.oplus.aiunit.vision.fue r1 = r2.c(r1)
        L_0x0046:
            boolean r2 = r7.isNull(r0)
            r3 = 0
            if (r2 == 0) goto L_0x004f
            r2 = r3
            goto L_0x0053
        L_0x004f:
            java.lang.String r2 = r7.getString(r0)
        L_0x0053:
            if (r2 == 0) goto L_0x0082
            java.lang.String r4 = ","
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.util.List r2 = kotlin.text.StringsKt.G(r2, r4)
            if (r2 == 0) goto L_0x0082
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x006c:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L_0x0086
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Integer r5 = kotlin.text.StringsKt.toIntOrNull(r5)
            if (r5 == 0) goto L_0x006c
            r4.add(r5)
            goto L_0x006c
        L_0x0082:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L_0x0086:
            com.oplus.aiunit.vision.hg5 r2 = new com.oplus.aiunit.vision.hg5
            com.oplus.aiunit.vision.qwb r1 = com.oplus.aiunit.vision.qwb.j0(r1, r7)
            java.lang.String r5 = "loadOrUpdateItem(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r5)
            r2.<init>(r1, r4, r3)
            r6.add(r2)
            goto L_0x0021
        L_0x0098:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t28.convert(java.lang.Object):java.lang.Object");
    }
}
