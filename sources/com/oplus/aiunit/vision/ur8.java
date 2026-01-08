package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.nz1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: GalleryScanPetProviderHelper.kt */
@SourceDebugExtension({"SMAP\nGalleryScanPetProviderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanPetProviderHelper.kt\ncom/oplus/gallery/framework/abilities/scan/model/GalleryScanPetProviderHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,804:1\n1855#2,2:805\n1855#2,2:807\n1855#2:809\n1856#2:811\n1855#2:812\n1855#2,2:813\n1856#2:815\n1855#2,2:816\n1855#2,2:818\n1855#2,2:820\n1855#2,2:822\n1855#2,2:824\n1#3:810\n*S KotlinDebug\n*F\n+ 1 GalleryScanPetProviderHelper.kt\ncom/oplus/gallery/framework/abilities/scan/model/GalleryScanPetProviderHelper\n*L\n196#1:805,2\n257#1:807,2\n352#1:809\n352#1:811\n381#1:812\n383#1:813,2\n381#1:815\n445#1:816,2\n484#1:818,2\n645#1:820,2\n679#1:822,2\n787#1:824,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ur8 {

    /* renamed from: a  reason: collision with root package name */
    public static final ur8 f10949a = new ur8();
    public static final String[] b = {"_id", "_data", "media_type", "thumb_width", "thumb_height", "group_id", "feature", "score", "final_score", "appear_mul", "pet_cover_score", "pet_cover_weight", "rect_left", "rect_top", "rect_right", "rect_bottom", "is_default_cover"};

    /* compiled from: GalleryScanPetProviderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "haveNotGroupPet,  fail. " + this.$it;
        }
    }

    public static void a(ArrayList arrayList, String str, ContentValues contentValues) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 42;
        aVar.e.put("no-notify", "1");
        aVar.g = str;
        aVar.f = new er8(contentValues, 0);
        h6n h6n = new h6n(aVar);
        Intrinsics.checkNotNull(h6n);
        arrayList.add(h6n);
    }

    @JvmStatic
    public static final boolean b() {
        Object obj;
        boolean z;
        Cursor cursor;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 0;
            aVar.b = 42;
            z = true;
            aVar.f = new String[]{"_id"};
            aVar.g = "_data IS NOT NULL AND invalid != 1  AND is_recycled != 1  AND feature IS NOT NULL AND group_id = 0";
            aVar.m = new e93();
            cursor = (Cursor) new ebi(aVar).a();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (cursor != null) {
            Intrinsics.checkNotNull(cursor);
            Cursor cursor2 = cursor;
            if (cursor2.getCount() <= 0) {
                z = false;
            }
            CloseableKt.closeFinally(cursor2, null);
            return z;
        }
        obj = Result.m99constructorimpl(null);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.s("GalleryScanPetProviderHelper", 3, null, new a(r2), 4);
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0086  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.oz1[] c(java.util.ArrayList r8) {
        /*
            java.lang.String r0 = "list"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isEmpty()
            java.lang.String r1 = "GalleryScanPetProviderHelper"
            r2 = 3
            r3 = 0
            if (r0 == 0) goto L_0x0015
            com.oplus.aiunit.vision.vr8 r8 = com.oplus.aiunit.vision.vr8.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r1, r2, r8)
            return r3
        L_0x0015:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        L_0x001e:
            boolean r4 = r8.hasNext()
            r5 = 0
            if (r4 == 0) goto L_0x0052
            java.lang.Object r4 = r8.next()
            com.oplus.aiunit.vision.v3f r4 = (com.oplus.aiunit.vision.v3f) r4
            com.oplus.aiunit.vision.x2b$a r6 = new com.oplus.aiunit.vision.x2b$a
            r6.<init>()
            r6.f6623a = r5
            r7 = 42
            r6.b = r7
            com.oplus.aiunit.vision.dr8 r7 = new com.oplus.aiunit.vision.dr8
            r7.<init>(r4, r5)
            r6.f = r7
            java.util.LinkedHashMap<java.lang.String, java.lang.String> r4 = r6.e
            java.lang.String r5 = "no-notify"
            java.lang.String r7 = "1"
            r4.put(r5, r7)
            com.oplus.aiunit.vision.x2b r4 = new com.oplus.aiunit.vision.x2b
            r4.<init>(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r0.add(r4)
            goto L_0x001e
        L_0x0052:
            kotlin.Result$Companion r8 = kotlin.Result.Companion     // Catch: all -> 0x0074
            com.oplus.aiunit.vision.nz1$a r8 = new com.oplus.aiunit.vision.nz1$a     // Catch: all -> 0x0074
            r8.<init>()     // Catch: all -> 0x0074
            r8.f6623a = r5     // Catch: all -> 0x0074
            r8.b(r0)     // Catch: all -> 0x0074
            com.oplus.aiunit.vision.nz1 r0 = new com.oplus.aiunit.vision.nz1     // Catch: all -> 0x0072
            r0.<init>(r8)     // Catch: all -> 0x0072
            com.oplus.aiunit.vision.oz1[] r8 = r0.a()     // Catch: all -> 0x0074
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x006e
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x006e
            goto L_0x0080
        L_0x006e:
            r0 = move-exception
            goto L_0x0076
        L_0x0070:
            r0 = r8
            goto L_0x0075
        L_0x0072:
            r8 = move-exception
            goto L_0x0070
        L_0x0074:
            r0 = move-exception
        L_0x0075:
            r8 = r3
        L_0x0076:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0080:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x008f
            com.oplus.aiunit.vision.wr8 r4 = new com.oplus.aiunit.vision.wr8
            r4.<init>(r0)
            r0 = 4
            com.oplus.aiunit.vision.kg8.s(r1, r2, r3, r4, r0)
        L_0x008f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ur8.c(java.util.ArrayList):com.oplus.aiunit.vision.oz1[]");
    }

    @JvmStatic
    public static final void d(ArrayList arrayList, boolean z) {
        Object obj;
        ArrayList arrayList2 = arrayList;
        Intrinsics.checkNotNullParameter(arrayList2, "list");
        if (arrayList.isEmpty()) {
            kg8.H("GalleryScanPetProviderHelper", 3, gs8.INSTANCE);
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        Ref.IntRef intRef = new Ref.IntRef();
        int i = 3;
        while (true) {
            int i2 = intRef.element;
            if (i2 < size) {
                int coerceAtMost = RangesKt.coerceAtMost(i2 + 50, size);
                intRef.element += 50;
                kg8.c("GalleryScanPetProviderHelper", i, new hs8(z, size, intRef, i2, coerceAtMost));
                List subList = arrayList2.subList(i2, coerceAtMost);
                f10949a.getClass();
                ContentValues contentValues = new ContentValues();
                ContentValues contentValues2 = new ContentValues();
                StringBuilder sb = null;
                StringBuilder sb2 = null;
                for (Iterator it = subList.iterator(); it.hasNext(); it = it) {
                    cq1 cq1 = (cq1) it.next();
                    if (cq1.g) {
                        if (sb2 == null) {
                            sb2 = wdo.a("_data IN (");
                            contentValues.put("invalid", Boolean.TRUE);
                            Boolean bool = Boolean.FALSE;
                            contentValues.put("is_chosen", bool);
                            if (z) {
                                contentValues.put("is_recycled", bool);
                            }
                        }
                        sb2.append("\"" + cq1.f + "\",");
                    } else {
                        if (sb == null) {
                            sb = wdo.a("_data IN (");
                            Boolean bool2 = Boolean.FALSE;
                            contentValues2.put("invalid", bool2);
                            if (z) {
                                contentValues2.put("is_recycled", bool2);
                            }
                        }
                        sb.append("\"" + cq1.f + "\",");
                    }
                }
                if (sb2 != null) {
                    sb2.deleteCharAt(sb2.length() - 1);
                    sb2.append(")");
                    kg8.c("GalleryScanPetProviderHelper", 3, new gr8(z, subList, sb2));
                    String sb3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                    a(arrayList3, sb3, contentValues);
                }
                if (sb != null) {
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(")");
                    kg8.c("GalleryScanPetProviderHelper", 3, new hr8(z, subList, sb));
                    String sb4 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
                    a(arrayList3, sb4, contentValues2);
                }
                i = 3;
                arrayList2 = arrayList;
            } else {
                try {
                    break;
                } catch (Throwable th) {
                    Result.Companion companion = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        Result.Companion companion2 = Result.Companion;
        nz1.a aVar = new nz1.a();
        aVar.f6623a = 0;
        aVar.b(arrayList3);
        obj = Result.m99constructorimpl(new nz1(aVar).a());
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("GalleryScanPetProviderHelper", 3, null, new is8(r0), 4);
        }
    }
}
