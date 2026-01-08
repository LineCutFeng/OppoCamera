package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry;
import com.oplus.gallery.framework.abilities.search.cvgraph.p000enum.RelationType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import net.sqlcipher.Cursor;
import net.sqlcipher.database.SQLiteDatabase;

/* compiled from: LabelGraphSearchUtil.kt */
@SourceDebugExtension({"SMAP\nLabelGraphSearchUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelGraphSearchUtil.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/db/LabelGraphSearchUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n1855#2,2:554\n1655#2,8:556\n1655#2,8:564\n1855#2,2:572\n*S KotlinDebug\n*F\n+ 1 LabelGraphSearchUtil.kt\ncom/oplus/gallery/framework/abilities/search/cvgraph/db/LabelGraphSearchUtil\n*L\n137#1:554,2\n151#1:556,8\n222#1:564,8\n326#1:572,2\n*E\n"})
/* loaded from: classes9.dex */
public final class qib {

    /* compiled from: LabelGraphSearchUtil.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9003a;

        static {
            int[] iArr = new int[RelationType.values().length];
            try {
                iArr[RelationType.POSSIBLE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RelationType.NEAR_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RelationType.UP_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RelationType.DOWN_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RelationType.CORRECTING_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RelationType.COMPLETION_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RelationType.SYNONYM_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RelationType.INFORMALITY_SYNONYM_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f9003a = iArr;
        }
    }

    @JvmStatic
    public static final String a(String str) {
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "%", "\\%", false, 4, (Object) null), "_", "\\_", false, 4, (Object) null);
    }

    @JvmStatic
    public static final int b(RelationType relationType) {
        switch (a.f9003a[relationType.ordinal()]) {
            case 1:
                return 9;
            case 2:
                return 6;
            case 3:
                return 7;
            case 4:
                return 8;
            case 5:
                return 3;
            case 6:
                return 5;
            case 7:
                return 1;
            case 8:
                return 10;
            default:
                return 0;
        }
    }

    @JvmStatic
    public static final void c(SQLiteDatabase sQLiteDatabase, LabelQueryEntry labelQueryEntry, RelationType relationType) {
        boolean z;
        Object obj;
        Object obj2;
        Cursor rawQuery;
        Unit unit;
        Cursor rawQuery2;
        Intrinsics.checkNotNullParameter(labelQueryEntry, "labelQueryEntry");
        Intrinsics.checkNotNullParameter(relationType, "type");
        if (labelQueryEntry.f14236a.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Unit unit2 = null;
        if (z) {
            kg8.l("LabelGraphSearchUtil", 3, "queryCompletionWord, LabelQueryEntry.word is empty", null);
            return;
        }
        t58.c(new StringBuilder("queryCompletionWord Start query completion label. queryWord："), labelQueryEntry.f14236a, "LabelGraphSearchUtil", 3);
        String str = labelQueryEntry.f14236a;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            String[] strArr = {"%" + a(str) + '%', a(str)};
            if (sQLiteDatabase == null || (rawQuery2 = sQLiteDatabase.rawQuery("SELECT tag_id, tag FROM tag WHERE tag LIKE ? AND tag != ?", strArr)) == null) {
                unit = null;
            } else if (rawQuery2.getCount() <= 0 || !rawQuery2.moveToFirst()) {
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery2, null);
                unit = Unit.INSTANCE;
            } else {
                int columnIndex = rawQuery2.getColumnIndex("tag_id");
                int columnIndex2 = rawQuery2.getColumnIndex(TriggerEvent.NOTIFICATION_TAG);
                do {
                    int i = rawQuery2.getInt(columnIndex);
                    String string = rawQuery2.getString(columnIndex2);
                    Intrinsics.checkNotNull(string);
                    ihb ihb = new ihb(i, string, string);
                    ihb.d = 5;
                    arrayList.add(ihb);
                } while (rawQuery2.moveToNext());
                Unit unit3 = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery2, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.l("LabelGraphSearchUtil", 3, "queryLabelBeansByFuzzy, error", r1);
        }
        kg8.b("LabelGraphSearchUtil", 3, "queryCompletionWord End of query completion label. size：" + arrayList.size());
        String str2 = labelQueryEntry.f14236a;
        ArrayList arrayList2 = new ArrayList();
        try {
            String[] strArr2 = {"%" + a(str2) + '%', a(str2)};
            StringBuilder sb = new StringBuilder("SELECT word_a, word_b, relation_type FROM tag_graph WHERE word_b LIKE ? AND word_a != ? AND relation_type = ");
            sb.append(RelationType.SYNONYM_TYPE.getValue());
            String sb2 = sb.toString();
            if (!(sQLiteDatabase == null || (rawQuery = sQLiteDatabase.rawQuery(sb2, strArr2)) == null)) {
                if (rawQuery.getCount() <= 0 || !rawQuery.moveToFirst()) {
                    Unit unit4 = Unit.INSTANCE;
                    CloseableKt.closeFinally(rawQuery, null);
                    unit2 = Unit.INSTANCE;
                } else {
                    int columnIndex3 = rawQuery.getColumnIndex("word_a");
                    int columnIndex4 = rawQuery.getColumnIndex("word_b");
                    int columnIndex5 = rawQuery.getColumnIndex("relation_type");
                    do {
                        String string2 = rawQuery.getString(columnIndex3);
                        String string3 = rawQuery.getString(columnIndex4);
                        int i2 = rawQuery.getInt(columnIndex5);
                        Intrinsics.checkNotNull(string2);
                        Intrinsics.checkNotNull(string3);
                        bib bib = new bib(string2, string3, i2);
                        if (!arrayList2.contains(bib)) {
                            arrayList2.add(bib);
                        }
                    } while (rawQuery.moveToNext());
                    Unit unit4 = Unit.INSTANCE;
                    CloseableKt.closeFinally(rawQuery, null);
                    unit2 = Unit.INSTANCE;
                }
            }
            obj2 = Result.m99constructorimpl(unit2);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
        if (r0 != null) {
            kg8.l("LabelGraphSearchUtil", 3, "queryLabelGraphBeansByFuzzy, error ", r0);
        }
        kg8.b("LabelGraphSearchUtil", 3, "queryCompletionWord End of query completion label graph. size：" + arrayList2.size());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            bib bib2 = (bib) it.next();
            ihb e = e(sQLiteDatabase, bib2.f2381a);
            if (e != null) {
                String str3 = bib2.b;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                e.c = str3;
                if (relationType == RelationType.CORRECTING_TYPE) {
                    e.d = 4;
                } else if (relationType == RelationType.SYNONYM_TYPE) {
                    e.d = 2;
                }
                arrayList.add(e);
            }
        }
        if (!arrayList.isEmpty()) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (hashSet.add(Integer.valueOf(((ihb) next).f5499a))) {
                    arrayList3.add(next);
                }
            }
            List<ihb> mutableList = CollectionsKt.toMutableList((Collection) arrayList3);
            kg8.b("LabelGraphSearchUtil", 3, "queryCompletionWord End of distinct of labels. size：" + arrayList.size());
            ihb ihb2 = (ihb) CollectionsKt.firstOrNull((List<? extends Object>) labelQueryEntry.b);
            if (ihb2 != null) {
                int i3 = ihb2.f5499a;
                String str4 = ihb2.b;
                mutableList.remove(new ihb(i3, str4, str4));
            }
            kg8.b("LabelGraphSearchUtil", 3, "queryCompletionWord End of distinct of labelBeans. size：" + arrayList.size());
            labelQueryEntry.a(LabelQueryEntry.QueryType.COMPLETION_WORD, mutableList);
        }
        kg8.b("LabelGraphSearchUtil", 3, "queryCompletionWord End of query all completion label. completionLabelBeans：" + labelQueryEntry.c);
    }

    @JvmStatic
    public static final void d(SQLiteDatabase sQLiteDatabase, LabelQueryEntry labelQueryEntry) {
        boolean z;
        Intrinsics.checkNotNullParameter(labelQueryEntry, "labelQueryEntry");
        if (labelQueryEntry.f14236a.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.l("LabelGraphSearchUtil", 3, "queryCorrectingWord, LabelQueryEntry.word is empty", null);
            return;
        }
        t58.c(new StringBuilder("Start correcting label. query word："), labelQueryEntry.f14236a, "LabelGraphSearchUtil", 3);
        String str = labelQueryEntry.f14236a;
        RelationType relationType = RelationType.CORRECTING_TYPE;
        ihb ihb = (ihb) CollectionsKt.firstOrNull((List<? extends Object>) f(sQLiteDatabase, str, relationType));
        if (ihb != null) {
            ihb.d = b(relationType);
            labelQueryEntry.a(LabelQueryEntry.QueryType.LABEL_WORD, CollectionsKt.mutableListOf(ihb));
            String str2 = ihb.b;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            labelQueryEntry.f14236a = str2;
        }
        kg8.b("LabelGraphSearchUtil", 3, "queryCorrectingWord End of query correcting label. labelQuery：" + labelQueryEntry);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:33:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x005a */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: com.oplus.aiunit.vision.ihb */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007d  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.ihb e(net.sqlcipher.database.SQLiteDatabase r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "labelName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x005c
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: all -> 0x005c
            java.lang.String r1 = "SELECT tag_id, tag FROM tag WHERE tag = ? COLLATE NOCASE"
            if (r3 == 0) goto L_0x0054
            net.sqlcipher.Cursor r3 = r3.rawQuery(r1, r4)     // Catch: all -> 0x005c
            if (r3 == 0) goto L_0x0054
            int r4 = r3.getCount()     // Catch: all -> 0x0041
            if (r4 <= 0) goto L_0x0043
            boolean r4 = r3.moveToFirst()     // Catch: all -> 0x0041
            if (r4 == 0) goto L_0x0043
            java.lang.String r4 = "tag_id"
            int r4 = r3.getColumnIndex(r4)     // Catch: all -> 0x0041
            int r4 = r3.getInt(r4)     // Catch: all -> 0x0041
            java.lang.String r1 = "tag"
            int r1 = r3.getColumnIndex(r1)     // Catch: all -> 0x0041
            java.lang.String r1 = r3.getString(r1)     // Catch: all -> 0x0041
            com.oplus.aiunit.vision.ihb r2 = new com.oplus.aiunit.vision.ihb     // Catch: all -> 0x0041
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: all -> 0x0041
            r2.<init>(r4, r1, r1)     // Catch: all -> 0x0041
            goto L_0x0044
        L_0x0041:
            r4 = move-exception
            goto L_0x004e
        L_0x0043:
            r2 = r0
        L_0x0044:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: all -> 0x004c
            kotlin.io.CloseableKt.closeFinally(r3, r0)     // Catch: all -> 0x005a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x005a
            goto L_0x0055
        L_0x004c:
            r4 = move-exception
            r0 = r2
        L_0x004e:
            throw r4     // Catch: all -> 0x004f
        L_0x004f:
            r1 = move-exception
            kotlin.io.CloseableKt.closeFinally(r3, r4)     // Catch: all -> 0x005c
            throw r1     // Catch: all -> 0x005c
        L_0x0054:
            r2 = r0
        L_0x0055:
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x005a
            goto L_0x0068
        L_0x005a:
            r3 = move-exception
            goto L_0x005e
        L_0x005c:
            r3 = move-exception
            r2 = r0
        L_0x005e:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x0068:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            r4 = 3
            java.lang.String r0 = "LabelGraphSearchUtil"
            if (r3 == 0) goto L_0x0077
            java.lang.String r1 = "queryLabelBeanByLabelName, error "
            com.oplus.aiunit.vision.kg8.l(r0, r4, r1, r3)
        L_0x0077:
            boolean r3 = com.oplus.aiunit.vision.bi8.V()
            if (r3 == 0) goto L_0x008f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "queryLabelBeanByLabelName tag table query result: "
            r3.<init>(r1)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            com.oplus.aiunit.vision.kg8.b(r0, r4, r3)
        L_0x008f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qib.e(net.sqlcipher.database.SQLiteDatabase, java.lang.String):com.oplus.aiunit.vision.ihb");
    }

    @JvmStatic
    public static final ArrayList f(SQLiteDatabase sQLiteDatabase, String str, RelationType relationType) {
        Object obj;
        Cursor rawQuery;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            Object[] objArr = {str, Integer.valueOf(relationType.getValue())};
            Unit unit = null;
            if (!(sQLiteDatabase == null || (rawQuery = sQLiteDatabase.rawQuery("SELECT word_a FROM tag_graph WHERE word_b = ? AND relation_type = ?", objArr)) == null)) {
                if (rawQuery.getCount() > 0 && rawQuery.moveToFirst()) {
                    int columnIndex = rawQuery.getColumnIndex("word_a");
                    do {
                        String string = rawQuery.getString(columnIndex);
                        Intrinsics.checkNotNull(string);
                        bib bib = new bib(string, str, relationType.getValue());
                        if (!arrayList2.contains(bib)) {
                            arrayList2.add(bib);
                        }
                    } while (rawQuery.moveToNext());
                    kg8.e("LabelGraphSearchUtil", "queryLabelGraph tag_graph table query result word_b: " + str + " relation_type: " + relationType.getValue() + " labelGraphBeans: " + arrayList2, null);
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(rawQuery, null);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r11 = Result.m102exceptionOrNullimpl(obj);
        if (r11 != null) {
            kg8.l("LabelGraphSearchUtil", 3, "queryLabelGraph, error ", r11);
        }
        if (!arrayList2.isEmpty()) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ihb e = e(sQLiteDatabase, ((bib) it.next()).f2381a);
                if (e != null) {
                    e.d = b(relationType);
                    arrayList.add(e);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x006a  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void g(net.sqlcipher.database.SQLiteDatabase r6, com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry r7) {
        /*
            java.lang.String r0 = "labelQueryEntry"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.f14236a
            int r0 = r0.length()
            if (r0 != 0) goto L_0x000f
            r0 = 1
            goto L_0x0010
        L_0x000f:
            r0 = 0
        L_0x0010:
            r1 = 0
            java.lang.String r2 = "LabelGraphSearchUtil"
            r3 = 3
            if (r0 == 0) goto L_0x001d
            java.lang.String r6 = "queryLabelOrSynonymWord, LabelQueryEntry.word is empty"
            com.oplus.aiunit.vision.kg8.l(r2, r3, r6, r1)
            return
        L_0x001d:
            java.lang.String r0 = r7.f14236a
            com.oplus.aiunit.vision.ihb r0 = e(r6, r0)
            if (r0 != 0) goto L_0x0067
            java.lang.String r0 = "queryLabelOrSynonymWord, queryLabelBeanByLabelName is empty"
            com.oplus.aiunit.vision.kg8.b(r2, r3, r0)
            java.lang.String r0 = r7.f14236a
            com.oplus.gallery.framework.abilities.search.cvgraph.enum.RelationType r4 = com.oplus.gallery.framework.abilities.search.cvgraph.p000enum.RelationType.SYNONYM_TYPE
            java.util.ArrayList r0 = f(r6, r0, r4)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.oplus.aiunit.vision.ihb r0 = (com.oplus.aiunit.vision.ihb) r0
            java.lang.String r4 = "<set-?>"
            if (r0 == 0) goto L_0x0045
            java.lang.String r5 = r7.f14236a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r4)
            r0.c = r5
            goto L_0x0046
        L_0x0045:
            r0 = r1
        L_0x0046:
            if (r0 != 0) goto L_0x0067
            java.lang.String r0 = "queryLabelOrSynonymWord, queryLabelBeanBy SYNONYM_TYPE is empty"
            com.oplus.aiunit.vision.kg8.b(r2, r3, r0)
            java.lang.String r0 = r7.f14236a
            com.oplus.gallery.framework.abilities.search.cvgraph.enum.RelationType r5 = com.oplus.gallery.framework.abilities.search.cvgraph.p000enum.RelationType.INFORMALITY_SYNONYM_TYPE
            java.util.ArrayList r6 = f(r6, r0, r5)
            java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
            com.oplus.aiunit.vision.ihb r6 = (com.oplus.aiunit.vision.ihb) r6
            if (r6 == 0) goto L_0x0068
            java.lang.String r0 = r7.f14236a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r4)
            r6.c = r0
            r1 = r6
            goto L_0x0068
        L_0x0067:
            r1 = r0
        L_0x0068:
            if (r1 == 0) goto L_0x0089
            com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry$QueryType r6 = com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry.QueryType.LABEL_WORD
            com.oplus.aiunit.vision.ihb[] r0 = new com.oplus.aiunit.vision.ihb[]{r1}
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            r7.a(r6, r0)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "queryLabelOrSynonymWord, query success. label: "
            r6.<init>(r7)
            r6.append(r1)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.b(r2, r3, r6)
        L_0x0089:
            java.lang.String r6 = "queryLabelOrSynonymWord, query end."
            com.oplus.aiunit.vision.kg8.b(r2, r3, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qib.g(net.sqlcipher.database.SQLiteDatabase, com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry):void");
    }
}
