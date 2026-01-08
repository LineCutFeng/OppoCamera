package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpQuery.kt */
@SourceDebugExtension({"SMAP\nDmpQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpQuery.kt\ncom/oplus/gallery/framework/abilities/search/query/DmpQuery\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,358:1\n26#2:359\n37#3,2:360\n37#3,2:362\n*S KotlinDebug\n*F\n+ 1 DmpQuery.kt\ncom/oplus/gallery/framework/abilities/search/query/DmpQuery\n*L\n139#1:359\n266#1:360,2\n296#1:362,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zn5 implements o9i {

    /* renamed from: a  reason: collision with root package name */
    public final Bundle f13064a;

    public zn5(Bundle bundle) {
        this.f13064a = bundle;
    }

    public static void b(int i, String str, Object[] objArr) {
        String str2;
        long currentTimeMillis = System.currentTimeMillis();
        if (str != null) {
            String[] strArr = (String[]) yj3.b("\\|", str, 0).toArray(new String[0]);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArr) {
                int parseInt = Integer.parseInt(str3);
                if (zhb.m) {
                    str2 = zhb.e(parseInt);
                } else {
                    zhb.l.getClass();
                    List<String> list = t87.f10248a.get(Integer.valueOf(parseInt));
                    if (list == null || list.isEmpty()) {
                        str2 = null;
                    } else {
                        str2 = list.get(0);
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                    sb.append("|");
                }
            }
            int lastIndexOf = sb.lastIndexOf("|");
            if (lastIndexOf != -1) {
                sb.deleteCharAt(lastIndexOf);
            }
            objArr[i] = sb.toString();
        }
        if (bi8.V()) {
            StringBuilder sb2 = new StringBuilder("[mappingEnglishTags], getTags cost time:");
            kg8 kg8 = kg8.f6299a;
            xn.c(currentTimeMillis, sb2, "Search.DmpQuery", null);
        }
    }

    public static void c(int i, int i2, String str, Object[] objArr) {
        long currentTimeMillis = System.currentTimeMillis();
        String q = g48.p().q((long) i2);
        if (bi8.V()) {
            StringBuilder sb = new StringBuilder("[mappingNoteName], getNoteName costTime:");
            kg8 kg8 = kg8.f6299a;
            xn.c(currentTimeMillis, sb, "Search.DmpQuery", null);
        }
        if (q != null) {
            objArr[i] = q;
        } else {
            objArr[i] = str;
        }
    }

    public static void d(int i, String str, Object[] objArr) {
        long currentTimeMillis = System.currentTimeMillis();
        if (str != null) {
            String[] strArr = (String[]) yj3.b("\\|", str, 0).toArray(new String[0]);
            StringBuilder sb = new StringBuilder();
            for (String str2 : strArr) {
                String e = zhb.e(Integer.parseInt(str2));
                if (!TextUtils.isEmpty(e)) {
                    sb.append(e);
                    sb.append("|");
                }
            }
            int lastIndexOf = sb.lastIndexOf("|");
            if (lastIndexOf != -1) {
                sb.deleteCharAt(lastIndexOf);
            }
            objArr[i] = sb.toString();
        }
        if (bi8.V()) {
            StringBuilder sb2 = new StringBuilder("[mappingTags], getTags cost time:");
            kg8 kg8 = kg8.f6299a;
            xn.c(currentTimeMillis, sb2, "Search.DmpQuery", null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r3v25, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v27, types: [T, java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r3v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v31, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: long : 0x0150: INVOKE  (r11v4 long A[REMOVE]) = (r0v30 android.database.Cursor), (r3v16 int) type: INTERFACE call: android.database.Cursor.getLong(int):long), (wrap: char : ?: SGET   com.oplus.dmp.sdk.search.bean.v2.FileHighlighter.PARAMS_DIVIDER char)] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01b5  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.o9i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor a() {
        /*
        // Method dump skipped, instructions count: 509
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zn5.a():android.database.MatrixCursor");
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a8 A[Catch: all -> 0x010d, TryCatch #2 {all -> 0x0116, blocks: (B:3:0x0007, B:39:0x00fe, B:43:0x0109, B:4:0x0021, B:6:0x0026, B:9:0x002e, B:10:0x0062, B:12:0x0068, B:15:0x0071, B:18:0x007f, B:21:0x008b, B:29:0x00a8, B:30:0x00b3, B:31:0x00b9, B:32:0x00c0, B:34:0x00ca, B:36:0x00e7, B:37:0x00f4, B:41:0x0102), top: B:50:0x0007 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b3 A[Catch: all -> 0x010d, TryCatch #2 {all -> 0x0116, blocks: (B:3:0x0007, B:39:0x00fe, B:43:0x0109, B:4:0x0021, B:6:0x0026, B:9:0x002e, B:10:0x0062, B:12:0x0068, B:15:0x0071, B:18:0x007f, B:21:0x008b, B:29:0x00a8, B:30:0x00b3, B:31:0x00b9, B:32:0x00c0, B:34:0x00ca, B:36:0x00e7, B:37:0x00f4, B:41:0x0102), top: B:50:0x0007 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.MatrixCursor e(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String[] r25) {
        /*
        // Method dump skipped, instructions count: 298
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zn5.e(java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):android.database.MatrixCursor");
    }
}
