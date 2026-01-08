package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.monitor.DumpStage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
@SourceDebugExtension({"SMAP\nGeneralSceneFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralSceneFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSceneFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,813:1\n1940#2,14:814\n1855#2:828\n1855#2,2:829\n1856#2:831\n1855#2:832\n1855#2,2:833\n1856#2:835\n1855#2:836\n1855#2,2:837\n1856#2:839\n1549#2:840\n1620#2,3:841\n1855#2:844\n1855#2,2:845\n1856#2:847\n1360#2:848\n1446#2,5:849\n1855#2:854\n1855#2,2:855\n1856#2:857\n1747#2,3:858\n1855#2:861\n1855#2,2:862\n1856#2:864\n1855#2:865\n1855#2,2:866\n1856#2:868\n*S KotlinDebug\n*F\n+ 1 GeneralSceneFilter.kt\ncom/oplus/andes/photos/kit/search/filter/GeneralSceneFilter\n*L\n124#1:814,14\n137#1:828\n138#1:829,2\n137#1:831\n278#1:832\n279#1:833,2\n278#1:835\n311#1:836\n312#1:837,2\n311#1:839\n355#1:840\n355#1:841,3\n380#1:844\n381#1:845,2\n380#1:847\n431#1:848\n431#1:849,5\n459#1:854\n460#1:855,2\n459#1:857\n506#1:858,3\n544#1:861\n545#1:862,2\n544#1:864\n636#1:865\n637#1:866,2\n636#1:868\n*E\n"})
/* loaded from: classes7.dex */
public final class av8 {

    /* compiled from: GeneralSceneFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ oyc $lookupTable;
        final /* synthetic */ Function2<String, String, Boolean> $removeIf;
        final /* synthetic */ ev1<xt0, ? extends dv1> $response;

        /* compiled from: GeneralSceneFilter.kt */
        /* renamed from: com.oplus.aiunit.vision.av8$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0097a extends Lambda implements Function1<xt0, Boolean> {
            final /* synthetic */ oyc $lookupTable;
            final /* synthetic */ Function2<String, String, Boolean> $removeIf;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0097a(oyc oyc, Function2<? super String, ? super String, Boolean> function2) {
                super(1);
                this.$lookupTable = oyc;
                this.$removeIf = function2;
            }

            public final Boolean invoke(xt0 xt0) {
                Intrinsics.checkNotNullParameter(xt0, "it");
                nyc a2 = ((f5l) this.$lookupTable).a(xt0.f12256a);
                if (a2 == null) {
                    return Boolean.TRUE;
                }
                String str = a2.f;
                String str2 = "";
                if (str == null) {
                    str = str2;
                }
                String str3 = a2.e;
                if (str3 != null) {
                    str2 = str3;
                }
                return this.$removeIf.invoke(str, str2);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.lang.String, java.lang.Boolean> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ev1<xt0, ? extends dv1> ev1, oyc oyc, Function2<? super String, ? super String, Boolean> function2) {
            super(0);
            this.$response = ev1;
            this.$lookupTable = oyc;
            this.$removeIf = function2;
        }

        /* access modifiers changed from: private */
        public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
            Intrinsics.checkNotNullParameter(function1, "$tmp0");
            return ((Boolean) function1.invoke(obj)).booleanValue();
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$response.d.removeIf(new zu8(new C0097a(this.$lookupTable, this.$removeIf)));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:474:0x0b21, code lost:
        if ((!r5.isEmpty()) == true) goto L_0x0b25;
     */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x028c A[LOOP:7: B:100:0x0260->B:116:0x028c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:147:0x02ec  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02f3 A[LOOP:6: B:80:0x0219->B:151:0x02f3, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x0381  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0391  */
    /* JADX WARNING: Removed duplicated region for block: B:371:0x0779  */
    /* JADX WARNING: Removed duplicated region for block: B:373:0x077c  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x07a9  */
    /* JADX WARNING: Removed duplicated region for block: B:381:0x07bb  */
    /* JADX WARNING: Removed duplicated region for block: B:470:0x0b0a  */
    /* JADX WARNING: Removed duplicated region for block: B:471:0x0b17  */
    /* JADX WARNING: Removed duplicated region for block: B:473:0x0b1b  */
    /* JADX WARNING: Removed duplicated region for block: B:477:0x0b27  */
    /* JADX WARNING: Removed duplicated region for block: B:484:0x0b58  */
    /* JADX WARNING: Removed duplicated region for block: B:545:0x02f1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:547:0x028a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x0243  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(com.oplus.aiunit.vision.gbi r44, com.oplus.aiunit.vision.bbi r45) {
        /*
        // Method dump skipped, instructions count: 3302
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.av8.a(com.oplus.aiunit.vision.gbi, com.oplus.aiunit.vision.bbi):void");
    }

    public static void b(gbi gbi, bbi bbi) {
        Iterator it;
        f5l f5l;
        Iterator it2;
        ArrayList arrayList;
        boolean z;
        int i;
        bbi bbi2 = bbi;
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it3 = gbi.f4511a.iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((add) it3.next()).f1877a.iterator();
            while (it4.hasNext()) {
                ev1 ev1 = (ev1) it4.next();
                if (ev1 instanceof gvj) {
                    int size = ev1.d.size();
                    String simpleName = ev1.getClass().getSimpleName();
                    if (!(ev1 instanceof acd) && !(ev1 instanceof p03)) {
                        yzb.a("GeneralSceneFilter", "[filterResponseByIncompatibleLabel] 不需要不兼容标签过滤的响应类型: " + ev1.c());
                    } else if (ev1.d.isEmpty()) {
                        s13.c("[filterResponseByIncompatibleLabel][", simpleName, "] 数据为空，跳过过滤", "GeneralSceneFilter");
                    } else {
                        if (bbi2 != null) {
                            f5l = bbi2.d;
                        } else {
                            f5l = null;
                        }
                        if (bbi2 == null || f5l == null) {
                            it = it3;
                            s13.c("[filterResponseByIncompatibleLabel][", simpleName, "] lookupTable is null, skip incompatible label filter", "GeneralSceneFilter");
                        } else {
                            HashMap hashMap = new HashMap();
                            for (Map.Entry entry : bbi.e.entrySet()) {
                                String str = (String) entry.getKey();
                                List<String> list = (List) entry.getValue();
                                ArrayList arrayList2 = bbi2.b;
                                if (arrayList2 == null || arrayList2.isEmpty()) {
                                    it2 = it3;
                                    arrayList = new ArrayList();
                                } else {
                                    arrayList = new ArrayList();
                                    Iterator it5 = bbi2.b.iterator();
                                    while (it5.hasNext()) {
                                        rqj rqj = (rqj) it5.next();
                                        for (String str2 : list) {
                                            if (!rqj.c(str2)) {
                                                arrayList.add(str2);
                                            }
                                            it3 = it3;
                                        }
                                    }
                                    it2 = it3;
                                }
                                ArrayList arrayList3 = bbi2.b;
                                if (arrayList3 != null && !arrayList3.isEmpty()) {
                                    Iterator it6 = bbi2.b.iterator();
                                    while (it6.hasNext()) {
                                        if (((rqj) it6.next()).c(str)) {
                                            z = true;
                                            break;
                                        }
                                    }
                                }
                                z = false;
                                if (z && !arrayList.isEmpty()) {
                                    Integer num = (Integer) bbi.g.get(str);
                                    if (num == null) {
                                        i = -1;
                                    } else {
                                        i = num.intValue();
                                    }
                                    List list2 = (List) arrayList.stream().map(new rdc(bbi2, 2)).filter(new zai()).collect(Collectors.toList());
                                    if (i != -1 && !list2.isEmpty()) {
                                        Set set = (Set) hashMap.get(Integer.valueOf(i));
                                        if (set == null) {
                                            set = new HashSet();
                                        }
                                        set.addAll(list2);
                                        hashMap.put(Integer.valueOf(i), set);
                                    }
                                }
                                it3 = it2;
                            }
                            it = it3;
                            yzb.a("GeneralSceneFilter", "[filterResponseByIncompatibleLabel]incompatibleMap: " + hashMap);
                            Intrinsics.checkNotNull(hashMap);
                            if (!hashMap.isEmpty()) {
                                Set set2 = CollectionsKt.toSet(hashMap.keySet());
                                ArrayList arrayList4 = new ArrayList();
                                for (Set set3 : hashMap.values()) {
                                    Intrinsics.checkNotNull(set3);
                                    CollectionsKt__MutableCollectionsKt.addAll(arrayList4, CollectionsKt.toSet(set3));
                                }
                                Set set4 = CollectionsKt.toSet(arrayList4);
                                int i2 = ng1.f7584a;
                                ng1.b(DumpStage.FILTER, v83.a(ev1.getClass().getSimpleName(), "(", ev1.b, ")"), k03.b("filterResponseByIncompatibleLabel，kep = ", CollectionsKt___CollectionsKt.joinToString$default(set2, null, null, null, 0, null, null, 63, null), ",remove = ", CollectionsKt___CollectionsKt.joinToString$default(set4, null, null, null, 0, null, null, 63, null)), new gv8(ev1, f5l, set2, set4));
                            }
                        }
                        int size2 = ev1.d.size();
                        StringBuilder b = xr4.b("[filterIncompatibleLabel][", ev1.getClass().getSimpleName(), "] ", size, " -> ");
                        b.append(size2);
                        yzb.a("GeneralSceneFilter", b.toString());
                    }
                    it = it3;
                    int size2 = ev1.d.size();
                    StringBuilder b = xr4.b("[filterIncompatibleLabel][", ev1.getClass().getSimpleName(), "] ", size, " -> ");
                    b.append(size2);
                    yzb.a("GeneralSceneFilter", b.toString());
                } else {
                    it = it3;
                }
                it3 = it;
                bbi2 = bbi;
            }
            bbi2 = bbi;
        }
        yzb.a("GeneralSceneFilter", "[filterIncompatibleLabel] Incompatible label filtering completed, " + yzb.f(currentTimeMillis));
    }

    public static void c(gbi gbi, bbi bbi, String str, Function2 function2) {
        f5l f5l;
        yzb.a("GeneralSceneFilter", "filterOcrContent,content = " + str);
        if (bbi != null) {
            f5l = bbi.d;
        } else {
            f5l = null;
        }
        if (f5l != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it = gbi.f4511a.iterator();
            while (it.hasNext()) {
                Iterator it2 = ((add) it.next()).f1877a.iterator();
                while (it2.hasNext()) {
                    ev1 ev1 = (ev1) it2.next();
                    if (!ev1.d.isEmpty()) {
                        int size = ev1.d.size();
                        int i = ng1.f7584a;
                        ng1.b(DumpStage.FILTER, v83.a(ev1.getClass().getSimpleName(), "(", ev1.b, ")"), lda.b("filterOcrContent=", str), new a(ev1, f5l, function2));
                        String simpleName = ev1.getClass().getSimpleName();
                        int size2 = ev1.d.size();
                        StringBuilder b = xr4.b("[filterOcrContent] [", simpleName, "], ", size, " => ");
                        b.append(size2);
                        yzb.a("GeneralSceneFilter", b.toString());
                    }
                }
            }
            String f = yzb.f(currentTimeMillis);
            yzb.a("GeneralSceneFilter", "[filterOcrContent] filterOcrContent End, " + f);
        }
    }

    public static void d(gbi gbi, bbi bbi) {
        Iterator it;
        Iterator it2;
        boolean z;
        List list;
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it3 = gbi.f4511a.iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((add) it3.next()).f1877a.iterator();
            while (it4.hasNext()) {
                ev1 ev1 = (ev1) it4.next();
                if (ev1 instanceof gvj) {
                    int size = ev1.d.size();
                    String simpleName = ev1.getClass().getSimpleName();
                    if (ev1.d.isEmpty()) {
                        s13.c("[filterResponseByTextIntent][", simpleName, "] Data is empty, skip filtering", "GeneralSceneFilter");
                    } else if (bbi == null) {
                        s13.c("[filterResponseByTextIntent][", simpleName, "] queryParseData is null, skip filtering", "GeneralSceneFilter");
                    } else {
                        String str = bbi.f2293a;
                        if (str == null) {
                            str = "";
                        }
                        if (str.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            list = CollectionsKt.emptyList();
                            it = it3;
                            it2 = it4;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            Map<String, String> map = mr4.b;
                            Intrinsics.checkNotNullExpressionValue(map, "IMPORTANT_WORD_KEYWORD_DICT");
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                String key = entry.getKey();
                                String value = entry.getValue();
                                Intrinsics.checkNotNull(key);
                                if (StringsKt__StringsKt.contains(str, (CharSequence) key, true)) {
                                    yzb.a("GeneralSceneFilter", "[findTextIntentKeywordsInQuery] Found text intent key: " + key + " -> " + value);
                                    Intrinsics.checkNotNull(value);
                                    if (StringsKt__StringsKt.contains$default(value, "-", false, 2, (Object) null)) {
                                        arrayList.addAll(StringsKt__StringsKt.split$default(value, new String[]{"-"}, false, 0, 6, (Object) null));
                                    } else {
                                        arrayList.add(value);
                                    }
                                    it3 = it3;
                                    it4 = it4;
                                }
                            }
                            it = it3;
                            it2 = it4;
                            list = CollectionsKt.distinct(arrayList);
                            yzb.a("GeneralSceneFilter", "[findTextIntentKeywordsInQuery] Final matched keywords: " + list);
                        }
                        if (list.isEmpty()) {
                            s13.c("[filterResponseByTextIntent][", simpleName, "] No text intent keywords found in query, skip filtering", "GeneralSceneFilter");
                        } else {
                            f5l f5l = bbi.d;
                            if (f5l == null) {
                                s13.c("[filterResponseByTextIntent][", simpleName, "] lookupTable is null, skip filtering", "GeneralSceneFilter");
                            } else {
                                yzb.a("GeneralSceneFilter", "[filterResponseByTextIntent][" + simpleName + "] Found text intent keywords: " + list);
                                int i = ng1.f7584a;
                                DumpStage dumpStage = DumpStage.FILTER;
                                String a2 = v83.a(ev1.getClass().getSimpleName(), "(", ev1.b, ")");
                                ng1.b(dumpStage, a2, "filterResponseByTextIntent keywords = " + list, new lv8(ev1, f5l, list));
                            }
                        }
                        int size2 = ev1.d.size();
                        StringBuilder b = xr4.b("[filterTextIntent][", ev1.getClass().getSimpleName(), "] ", size, " -> ");
                        b.append(size2);
                        yzb.a("GeneralSceneFilter", b.toString());
                    }
                    it = it3;
                    it2 = it4;
                    int size2 = ev1.d.size();
                    StringBuilder b = xr4.b("[filterTextIntent][", ev1.getClass().getSimpleName(), "] ", size, " -> ");
                    b.append(size2);
                    yzb.a("GeneralSceneFilter", b.toString());
                } else {
                    it = it3;
                    it2 = it4;
                }
                it3 = it;
                it4 = it2;
            }
        }
        String f = yzb.f(currentTimeMillis);
        yzb.a("GeneralSceneFilter", "[filterTextIntent] Text intent keyword filtering completed " + f);
    }

    @JvmStatic
    public static final String e(bbi bbi) {
        if (bbi == null) {
            return null;
        }
        Iterator it = bbi.b.iterator();
        while (it.hasNext()) {
            for (chd chd : ((rqj) it.next()).e) {
                int size = chd.g.size();
                for (int i = 0; i < size; i++) {
                    Integer num = chd.g.get(i);
                    if (num != null && num.intValue() == 4096 && mv8.b.values().contains(chd.h.get(i))) {
                        return chd.h.get(i);
                    }
                }
            }
        }
        return null;
    }
}
