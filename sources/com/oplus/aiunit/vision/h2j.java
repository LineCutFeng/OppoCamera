package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.android.providers.downloads.Downloads;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: RestrictWatermarkMasterResourceDataHelper.kt */
@SourceDebugExtension({"SMAP\nRestrictWatermarkMasterResourceDataHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestrictWatermarkMasterResourceDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterResourceDataHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,426:1\n288#2,2:427\n288#2,2:435\n288#2,2:437\n1#3:429\n13374#4,3:430\n37#5,2:433\n*S KotlinDebug\n*F\n+ 1 RestrictWatermarkMasterResourceDataHelper.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/dbhelper/RestrictWatermarkMasterResourceDataHelper\n*L\n86#1:427,2\n316#1:435,2\n372#1:437,2\n273#1:430,3\n282#1:433,2\n*E\n"})
/* loaded from: classes9.dex */
public final class h2j {

    /* renamed from: a */
    public static final h2j f4894a = new h2j();

    public static ContentValues a(f3j f3j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("res_id", f3j.f3952a);
        contentValues.put("res_name", f3j.b);
        contentValues.put("res_type", Integer.valueOf(f3j.c));
        contentValues.put("res_url", f3j.d);
        contentValues.put("res_md5", f3j.e);
        contentValues.put("res_filepath", f3j.f);
        contentValues.put("belong_to_style_id", f3j.g);
        contentValues.put("version", f3j.i);
        return contentValues;
    }

    public static void c(f3j f3j) {
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        if (f3j.f3952a != null) {
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 5;
            aVar.b = 5;
            aVar.f = new d2j(f3j, 0);
            q15.c(aVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:53:0x009d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.f3j f(com.oplus.aiunit.vision.h2j r5, java.lang.String r6, java.lang.String r7, boolean r8, int r9) {
        /*
            r0 = r9 & 2
            if (r0 == 0) goto L_0x0006
            java.lang.String r7 = ""
        L_0x0006:
            r0 = 4
            r9 = r9 & r0
            r1 = 0
            if (r9 == 0) goto L_0x000c
            r8 = r1
        L_0x000c:
            r5.getClass()
            java.lang.String r9 = "md5"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r9)
            java.lang.String r9 = "resId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r9)
            int r9 = r7.length()
            r2 = 1
            if (r9 != 0) goto L_0x0023
            r9 = r2
            goto L_0x0024
        L_0x0023:
            r9 = r1
        L_0x0024:
            java.lang.String r3 = "res_md5 = ? "
            r4 = 0
            if (r9 == 0) goto L_0x0068
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.util.List r5 = i(r5, r3, r6, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0038:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0065
            java.lang.Object r6 = r5.next()
            r7 = r6
            com.oplus.aiunit.vision.f3j r7 = (com.oplus.aiunit.vision.f3j) r7
            java.lang.String r9 = "_p3"
            if (r8 == 0) goto L_0x0054
            java.lang.String r7 = r7.f3952a
            if (r7 == 0) goto L_0x0061
            boolean r7 = kotlin.text.StringsKt.i(r7, r9)
            if (r7 != r2) goto L_0x0061
            goto L_0x005f
        L_0x0054:
            java.lang.String r7 = r7.f3952a
            if (r7 == 0) goto L_0x0061
            boolean r7 = kotlin.text.StringsKt.i(r7, r9)
            r7 = r7 ^ r2
            if (r7 != r2) goto L_0x0061
        L_0x005f:
            r7 = r2
            goto L_0x0062
        L_0x0061:
            r7 = r1
        L_0x0062:
            if (r7 == 0) goto L_0x0038
            r4 = r6
        L_0x0065:
            com.oplus.aiunit.vision.f3j r4 = (com.oplus.aiunit.vision.f3j) r4
            goto L_0x00a0
        L_0x0068:
            java.lang.String[] r6 = new java.lang.String[]{r6}
            java.util.List r5 = i(r5, r3, r6, r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0076:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x009e
            java.lang.Object r6 = r5.next()
            r8 = r6
            com.oplus.aiunit.vision.f3j r8 = (com.oplus.aiunit.vision.f3j) r8
            java.lang.String r9 = r8.f3952a
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r7)
            if (r9 != 0) goto L_0x009a
            java.lang.String r8 = r8.f
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0095
            r8 = r2
            goto L_0x0096
        L_0x0095:
            r8 = r1
        L_0x0096:
            if (r8 == 0) goto L_0x009a
            r8 = r2
            goto L_0x009b
        L_0x009a:
            r8 = r1
        L_0x009b:
            if (r8 == 0) goto L_0x0076
            r4 = r6
        L_0x009e:
            com.oplus.aiunit.vision.f3j r4 = (com.oplus.aiunit.vision.f3j) r4
        L_0x00a0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h2j.f(com.oplus.aiunit.vision.h2j, java.lang.String, java.lang.String, boolean, int):com.oplus.aiunit.vision.f3j");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0034 A[Catch: all -> 0x011b, TryCatch #2 {all -> 0x011b, blocks: (B:3:0x0008, B:5:0x0018, B:12:0x0026, B:21:0x0034, B:23:0x003a, B:27:0x0043, B:28:0x0045, B:30:0x0059, B:37:0x0105, B:38:0x0112, B:39:0x0116, B:31:0x005f, B:32:0x009e, B:34:0x00a4), top: B:50:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0043 A[Catch: all -> 0x011b, TryCatch #2 {all -> 0x011b, blocks: (B:3:0x0008, B:5:0x0018, B:12:0x0026, B:21:0x0034, B:23:0x003a, B:27:0x0043, B:28:0x0045, B:30:0x0059, B:37:0x0105, B:38:0x0112, B:39:0x0116, B:31:0x005f, B:32:0x009e, B:34:0x00a4), top: B:50:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0059 A[Catch: all -> 0x011b, TRY_LEAVE, TryCatch #2 {all -> 0x011b, blocks: (B:3:0x0008, B:5:0x0018, B:12:0x0026, B:21:0x0034, B:23:0x003a, B:27:0x0043, B:28:0x0045, B:30:0x0059, B:37:0x0105, B:38:0x0112, B:39:0x0116, B:31:0x005f, B:32:0x009e, B:34:0x00a4), top: B:50:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0112 A[Catch: all -> 0x011b, TryCatch #2 {all -> 0x011b, blocks: (B:3:0x0008, B:5:0x0018, B:12:0x0026, B:21:0x0034, B:23:0x003a, B:27:0x0043, B:28:0x0045, B:30:0x0059, B:37:0x0105, B:38:0x0112, B:39:0x0116, B:31:0x005f, B:32:0x009e, B:34:0x00a4), top: B:50:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0143  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List h(java.lang.String r25, java.lang.String r26, java.lang.String[] r27) {
        /*
        // Method dump skipped, instructions count: 327
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h2j.h(java.lang.String, java.lang.String, java.lang.String[]):java.util.List");
    }

    public static /* synthetic */ List i(h2j h2j, String str, String[] strArr, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            strArr = null;
        }
        h2j.getClass();
        return h(str, null, strArr);
    }

    public static f3j m(h2j h2j, String str) {
        h2j.getClass();
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        f3j l = h2j.l(str, false);
        if (l != null) {
            return l;
        }
        Intrinsics.checkNotNullParameter(str, "filePath");
        return (f3j) CollectionsKt.firstOrNull((List<? extends Object>) i(h2j, "res_filepath = ? ", new String[]{str}, 4));
    }

    public static void o(h2j h2j, f3j f3j) {
        String str = "res_id == \"" + f3j.f3952a + Typography.quote;
        h2j.getClass();
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        Intrinsics.checkNotNullParameter(str, "where");
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 5;
        aVar.b = 5;
        aVar.g = str;
        aVar.f = new gc5(f3j, 1);
        Integer a2 = new h6n(aVar).a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        a2.intValue();
    }

    public final f3j b(String str) {
        Intrinsics.checkNotNullParameter(str, "resId");
        return (f3j) CollectionsKt.firstOrNull((List<? extends Object>) i(this, "res_id = ? ", new String[]{str}, 4));
    }

    public final void d(f3j f3j, boolean z) {
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        String str = f3j.f3952a;
        if (str != null) {
            if (((f3j) CollectionsKt.firstOrNull((List<? extends Object>) i(this, "res_id = ? ", new String[]{str}, 4))) != null) {
                o(f4894a, f3j);
            } else if (z) {
                c(f3j.a(f3j, null, null, null, null, 511));
            } else {
                e(f3j.a(f3j, null, null, null, null, 511));
            }
        }
    }

    public final boolean e(f3j f3j) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(f3j, Downloads.Impl.COLUMN_APP_DATA);
        String str = f3j.f3952a;
        if (str == null) {
            return false;
        }
        boolean z3 = true;
        if (f3j.d.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String str2 = f3j.e;
            if (str2.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                f3j f = f(this, str2, str, false, 4);
                if (f != null) {
                    if (f.f.length() <= 0) {
                        z3 = false;
                    }
                    if (z3 && !Intrinsics.areEqual(str, f.f3952a)) {
                        h2j h2j = f4894a;
                        if (h2j.g(str) == null) {
                            c(f3j.a(f3j, null, f.b, null, f.f, 477));
                        } else {
                            o(h2j, f3j.a(f3j, null, f.b, null, f.f, 477));
                        }
                    }
                } else {
                    f3j g = g(str);
                    if (g == null) {
                        c(f3j.a(f3j, null, null, null, null, 511));
                        return true;
                    } else if (!Intrinsics.areEqual(g.e, str2)) {
                        o(this, f3j.a(f3j, null, null, f3j.e, "", 463));
                        return true;
                    } else if (StringsKt.isBlank(g.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final f3j g(String str) {
        Intrinsics.checkNotNullParameter(str, "resId");
        return (f3j) CollectionsKt.firstOrNull((List<? extends Object>) i(this, "res_id = ? ", new String[]{str}, 4));
    }

    public final f3j j(String str) {
        Intrinsics.checkNotNullParameter(str, "resName");
        return (f3j) CollectionsKt.firstOrNull((List<? extends Object>) i(this, "res_name = ? ", new String[]{str}, 4));
    }

    public final List<f3j> k(RestrictWatermarkResourceType... restrictWatermarkResourceTypeArr) {
        Intrinsics.checkNotNullParameter(restrictWatermarkResourceTypeArr, "types");
        ArrayList arrayList = new ArrayList();
        int length = restrictWatermarkResourceTypeArr.length;
        String str = "";
        int i = 0;
        int i2 = 0;
        while (i < length) {
            RestrictWatermarkResourceType restrictWatermarkResourceType = restrictWatermarkResourceTypeArr[i];
            int i3 = i2 + 1;
            str = eq.a(str, "res_type = ? ");
            arrayList.add(String.valueOf(restrictWatermarkResourceType.getValue()));
            if (i2 != ArraysKt.getLastIndex(restrictWatermarkResourceTypeArr)) {
                str = eq.a(str, " OR ");
            }
            i++;
            i2 = i3;
        }
        return i(this, str, (String[]) arrayList.toArray(new String[0]), 4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0046 A[EDGE_INSN: B:20:0x0046->B:18:0x0046 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.f3j l(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r0 = 4
            java.lang.String r1 = "res_url = ? "
            java.util.List r3 = i(r3, r1, r4, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0018:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0045
            java.lang.Object r4 = r3.next()
            r0 = r4
            com.oplus.aiunit.vision.f3j r0 = (com.oplus.aiunit.vision.f3j) r0
            java.lang.String r1 = "_p3"
            r2 = 1
            if (r5 == 0) goto L_0x0035
            java.lang.String r0 = r0.f3952a
            if (r0 == 0) goto L_0x0041
            boolean r0 = kotlin.text.StringsKt.i(r0, r1)
            if (r0 != r2) goto L_0x0041
            goto L_0x0042
        L_0x0035:
            java.lang.String r0 = r0.f3952a
            if (r0 == 0) goto L_0x0041
            boolean r0 = kotlin.text.StringsKt.i(r0, r1)
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r2 = 0
        L_0x0042:
            if (r2 == 0) goto L_0x0018
            goto L_0x0046
        L_0x0045:
            r4 = 0
        L_0x0046:
            com.oplus.aiunit.vision.f3j r4 = (com.oplus.aiunit.vision.f3j) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.h2j.l(java.lang.String, boolean):com.oplus.aiunit.vision.f3j");
    }

    public final String n(String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "md5");
        Intrinsics.checkNotNullParameter(str2, "resId");
        String str4 = null;
        boolean z = false;
        f3j f = f(this, str, null, false, 6);
        if (f != null) {
            str3 = f.f;
        } else {
            str3 = null;
        }
        if (str3 == null || str3.length() == 0) {
            z = true;
        }
        if (!z) {
            return str3;
        }
        f3j g = g(str2);
        if (g != null) {
            str4 = g.f;
        }
        return str4;
    }
}
