package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DBLogHelper.kt */
@SourceDebugExtension({"SMAP\nDBLogHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBLogHelper.kt\ncom/oplus/gallery/foundation/database/util/DBLogHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
/* loaded from: classes9.dex */
public final class g25 {
    public static void a(StringBuilder sb, String str, String[] strArr, eyj eyj) {
        if (eyj != null) {
            if (str != null) {
                sb.append(", selection: ");
                if (c(sb, str, eyj)) {
                    sb.append(", sArgs: ");
                    sb.append(f87.f(Arrays.toString(strArr)));
                    return;
                }
                return;
            }
            sb.append(", selection: null");
        }
    }

    public static void b(StringBuilder sb, ContentValues contentValues, eyj eyj) {
        if (eyj != null) {
            sb.append(", values: {");
            Set<String> keySet = contentValues.keySet();
            if (keySet == null || keySet.isEmpty()) {
                sb.append(" null }");
                return;
            }
            for (String str : keySet) {
                sb.append(str);
                sb.append("=");
                try {
                    Intrinsics.checkNotNull(str);
                    sb.append(eyj.c(contentValues, str));
                } catch (Exception e) {
                    sb.append("[covert error]");
                    kg8.o("DBLogHelper", "appendValuesLog error:", e);
                }
                sb.append(", ");
            }
            sb.delete(sb.length() - 2, sb.length());
            sb.append("}");
        }
    }

    public static boolean c(StringBuilder sb, String str, eyj eyj) {
        String str2;
        String[] a2;
        if (eyj == null) {
            return false;
        }
        if (!(str == null || (a2 = eyj.a()) == null)) {
            Iterator it = ArrayIteratorKt.iterator(a2);
            while (it.hasNext()) {
                str2 = (String) it.next();
                if (StringsKt__StringsKt.contains$default(str, str2, false, 2, (Object) null)) {
                    break;
                }
            }
        }
        str2 = null;
        if (str2 == null) {
            sb.append(str);
            return true;
        }
        sb.append("sensitive-field=");
        sb.append(str2);
        return false;
    }

    public static String d(String str, ContentValues contentValues, eyj eyj) {
        Intrinsics.checkNotNullParameter(str, "table");
        Intrinsics.checkNotNullParameter(contentValues, "values");
        StringBuilder sb = new StringBuilder("insert table: ");
        sb.append(str);
        b(sb, contentValues, eyj);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0024 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.bad e(byte[] r16) {
        /*
        // Method dump skipped, instructions count: 479
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.g25.e(byte[]):com.oplus.aiunit.vision.bad");
    }

    public static String f(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6, eyj eyj) {
        Intrinsics.checkNotNullParameter(str, "table");
        StringBuilder sb = new StringBuilder("query table: ");
        sb.append(str);
        sb.append(", projection: ");
        sb.append(Arrays.toString(strArr));
        a(sb, str2, strArr2, eyj);
        mu4.c(sb, ", groupBy: ", str3, ", having: ");
        c(sb, str4, eyj);
        sb.append(", sortOrder: ");
        sb.append(str5);
        sb.append(", limit: ");
        sb.append(str6);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static String g(String str, ContentValues contentValues, String str2, String[] strArr, eyj eyj) {
        Intrinsics.checkNotNullParameter(str, "table");
        Intrinsics.checkNotNullParameter(contentValues, "values");
        StringBuilder sb = new StringBuilder("update table: ");
        sb.append(str);
        a(sb, str2, strArr, eyj);
        b(sb, contentValues, eyj);
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
