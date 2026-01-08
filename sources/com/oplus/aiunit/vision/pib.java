package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;
import com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry;
import com.oplus.gallery.framework.abilities.search.cvgraph.p000enum.RelationType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: LabelGraphSearchAbility.kt */
@SourceDebugExtension({"SMAP\nLabelGraphSearchAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelGraphSearchAbility.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/LabelGraphSearchAbility\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,483:1\n1855#2,2:484\n1855#2,2:486\n1855#2,2:488\n1855#2,2:490\n1855#2:492\n1856#2:494\n1855#2,2:495\n1855#2,2:497\n1855#2,2:499\n1855#2,2:501\n1855#2,2:503\n1855#2,2:505\n1#3:493\n*S KotlinDebug\n*F\n+ 1 LabelGraphSearchAbility.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/LabelGraphSearchAbility\n*L\n114#1:484,2\n135#1:486,2\n204#1:488,2\n230#1:490,2\n316#1:492\n316#1:494\n324#1:495,2\n344#1:497,2\n353#1:499,2\n380#1:501,2\n388#1:503,2\n412#1:505,2\n*E\n"})
/* loaded from: classes9.dex */
public final class pib {
    public static volatile SQLiteDatabase b;
    public static volatile String c;

    /* renamed from: a  reason: collision with root package name */
    public static final pib f8516a = new pib();
    public static final Regex d = new Regex("^[.,]+|[.,]+$");

    @JvmStatic
    public static final HashMap a(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "singleKeyword");
        kg8.b("LabelGraphSearchAbility", 3, "accurateSearch Start accurateSearch. " + str);
        HashMap hashMap = new HashMap();
        if (b == null) {
            kg8.l("LabelGraphSearchAbility", 3, "accurateSearch cvDatabase is null ", null);
            return hashMap;
        }
        String e = e(str);
        long currentTimeMillis = System.currentTimeMillis();
        LabelQueryEntry labelQueryEntry = new LabelQueryEntry(e);
        qib.g(b, labelQueryEntry);
        kg8.b("LabelGraphSearchAbility", 3, "accurateSearch queryLabelOrSynonymWord end. " + labelQueryEntry.b);
        Iterator it = labelQueryEntry.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            ihb ihb = (ihb) it.next();
            if (i >= 5) {
                break;
            }
            ArrayList j = cjj.j(ihb.f5499a, context);
            if (j != null && (!j.isEmpty())) {
                hashMap.put(ihb.c, j);
                umj.b(ihb.d, ihb.c);
                i++;
            }
        }
        if (!z || i >= 5) {
            n4c.a(currentTimeMillis, new StringBuilder("accurateSearch, cost time is "), "LabelGraphSearchAbility");
            return hashMap;
        }
        qib.c(b, labelQueryEntry, RelationType.SYNONYM_TYPE);
        kg8.b("LabelGraphSearchAbility", 3, "accurateSearch queryCompletionWord end. " + labelQueryEntry.c);
        Iterator it2 = labelQueryEntry.c.iterator();
        while (it2.hasNext()) {
            ihb ihb2 = (ihb) it2.next();
            if (i >= 5) {
                break;
            }
            ArrayList j2 = cjj.j(ihb2.f5499a, context);
            if (j2 != null && (!j2.isEmpty())) {
                hashMap.put(ihb2.c, j2);
                umj.b(ihb2.d, ihb2.c);
                i++;
            }
        }
        kg8.i("LabelGraphSearchAbility", new mib(e, currentTimeMillis), 2);
        return hashMap;
    }

    @JvmStatic
    public static final boolean b(Context context) {
        boolean z;
        boolean z2;
        Boolean l6;
        Boolean l62;
        Intrinsics.checkNotNullParameter(context, "context");
        m7a m7a = SearchAbilityImpl.s;
        if (m7a == null || (l62 = m7a.l6("feature_is_support_label_graph", false)) == null) {
            z = false;
        } else {
            z = l62.booleanValue();
        }
        m7a m7a2 = SearchAbilityImpl.s;
        if (m7a2 == null || (l6 = m7a2.l6("feature_is_support_english_label_graph", false)) == null) {
            z2 = false;
        } else {
            z2 = l6.booleanValue();
        }
        kg8.b("LabelGraphSearchAbility", 3, x8b.a("checkAvailabilityForLabelGraph, isSupportLabelGraph = ", z, ", isSupportEnglishLabelGraph = ", z2));
        pib pib = f8516a;
        if (z) {
            return pib.d(jib.f5908a, context);
        }
        if (z2) {
            return pib.d(v87.f11134a, context);
        }
        return false;
    }

    public static void c(Context context, LabelQueryEntry labelQueryEntry, LinkedHashSet linkedHashSet) {
        boolean z;
        SQLiteDatabase sQLiteDatabase = b;
        Intrinsics.checkNotNullParameter(labelQueryEntry, AIAskManager.KEY_QUERY);
        if (labelQueryEntry.f14236a.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.l("LabelGraphSearchUtil", 3, "queryOtherLabelBeans, LabelQueryEntry.word is empty", null);
        } else {
            ArrayList arrayList = new ArrayList();
            ArrayList f = qib.f(sQLiteDatabase, labelQueryEntry.f14236a, RelationType.POSSIBLE_TYPE);
            if (!f.isEmpty()) {
                arrayList.addAll(f);
                kg8.b("LabelGraphSearchUtil", 3, "queryOtherLabelBeans Query possible label success. " + f);
            }
            ArrayList f2 = qib.f(sQLiteDatabase, labelQueryEntry.f14236a, RelationType.NEAR_TYPE);
            if (!f2.isEmpty()) {
                arrayList.addAll(f2);
                kg8.b("LabelGraphSearchUtil", 3, "queryOtherLabelBeans Query near label success. " + f2);
            }
            ArrayList f3 = qib.f(sQLiteDatabase, labelQueryEntry.f14236a, RelationType.DOWN_TYPE);
            if (!f3.isEmpty()) {
                arrayList.addAll(f3);
                kg8.b("LabelGraphSearchUtil", 3, "queryOtherLabelBeans Query up label success. " + f3);
            }
            LabelQueryEntry.QueryType queryType = LabelQueryEntry.QueryType.OTHER_WORD;
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (hashSet.add(Integer.valueOf(((ihb) next).f5499a))) {
                    arrayList2.add(next);
                }
            }
            labelQueryEntry.a(queryType, TypeIntrinsics.asMutableList(arrayList2));
        }
        kg8.b("LabelGraphSearchAbility", 3, "fuzzyQueryOtherLabelWord  queryOtherLabelBeans end. " + labelQueryEntry.d);
        Iterator it2 = labelQueryEntry.d.iterator();
        while (it2.hasNext()) {
            ihb ihb = (ihb) it2.next();
            if (linkedHashSet.size() < 3) {
                ArrayList j = cjj.j(ihb.f5499a, context);
                if (j != null && (!j.isEmpty())) {
                    umj.b(ihb.d, ihb.b);
                    linkedHashSet.add(ihb.b);
                }
            } else {
                return;
            }
        }
    }

    public static String e(String str) {
        Boolean l6;
        m7a m7a = SearchAbilityImpl.s;
        boolean z = false;
        if (!(m7a == null || (l6 = m7a.l6("feature_is_support_english_label_graph", false)) == null)) {
            z = l6.booleanValue();
        }
        if (z) {
            return d.replace(str, "");
        }
        return str;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:42:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x0052 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0075  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String f(int r5) {
        /*
            net.sqlcipher.database.SQLiteDatabase r0 = com.oplus.aiunit.vision.pib.b
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch: all -> 0x0054
            r2 = 1
            java.lang.String[] r2 = new java.lang.String[r2]     // Catch: all -> 0x0054
            java.lang.String r3 = java.lang.String.valueOf(r5)     // Catch: all -> 0x0054
            r4 = 0
            r2[r4] = r3     // Catch: all -> 0x0054
            java.lang.String r3 = "SELECT tag FROM tag WHERE tag_id = ?"
            if (r0 == 0) goto L_0x004c
            net.sqlcipher.Cursor r0 = r0.rawQuery(r3, r2)     // Catch: all -> 0x0054
            if (r0 == 0) goto L_0x004c
            int r2 = r0.getCount()     // Catch: all -> 0x0039
            if (r2 <= 0) goto L_0x003b
            boolean r2 = r0.moveToFirst()     // Catch: all -> 0x0039
            if (r2 == 0) goto L_0x003b
            java.lang.String r2 = "tag"
            int r2 = r0.getColumnIndex(r2)     // Catch: all -> 0x0039
            java.lang.String r2 = r0.getString(r2)     // Catch: all -> 0x0039
            com.oplus.aiunit.vision.ihb r3 = new com.oplus.aiunit.vision.ihb     // Catch: all -> 0x0039
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: all -> 0x0039
            r3.<init>(r5, r2, r2)     // Catch: all -> 0x0039
            goto L_0x003c
        L_0x0039:
            r5 = move-exception
            goto L_0x0046
        L_0x003b:
            r3 = r1
        L_0x003c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0044
            kotlin.io.CloseableKt.closeFinally(r0, r1)     // Catch: all -> 0x0052
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0052
            goto L_0x004d
        L_0x0044:
            r5 = move-exception
            r1 = r3
        L_0x0046:
            throw r5     // Catch: all -> 0x0047
        L_0x0047:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r5)     // Catch: all -> 0x0054
            throw r2     // Catch: all -> 0x0054
        L_0x004c:
            r3 = r1
        L_0x004d:
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0052
            goto L_0x0060
        L_0x0052:
            r5 = move-exception
            goto L_0x0056
        L_0x0054:
            r5 = move-exception
            r3 = r1
        L_0x0056:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m99constructorimpl(r5)
        L_0x0060:
            java.lang.Throwable r5 = kotlin.Result.m102exceptionOrNullimpl(r5)
            r0 = 3
            java.lang.String r1 = "LabelGraphSearchUtil"
            if (r5 == 0) goto L_0x006f
            java.lang.String r2 = "queryLabelBeanByLabelId, error "
            com.oplus.aiunit.vision.kg8.l(r1, r0, r2, r5)
        L_0x006f:
            boolean r5 = com.oplus.aiunit.vision.bi8.V()
            if (r5 == 0) goto L_0x0087
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r2 = "queryLabelBeanByLabelId tag table query result: "
            r5.<init>(r2)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            com.oplus.aiunit.vision.kg8.b(r1, r0, r5)
        L_0x0087:
            if (r3 == 0) goto L_0x008d
            java.lang.String r5 = r3.b
            if (r5 != 0) goto L_0x008f
        L_0x008d:
            java.lang.String r5 = ""
        L_0x008f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pib.f(int):java.lang.String");
    }

    public final boolean d(qq1 qq1, Context context) {
        if (b == null || !Intrinsics.areEqual(c, qq1.f())) {
            synchronized (this) {
                if (b == null || !Intrinsics.areEqual(c, qq1.f())) {
                    b = fib.b(qq1, context);
                    c = qq1.f();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        if (b != null) {
            return true;
        }
        return false;
    }
}
