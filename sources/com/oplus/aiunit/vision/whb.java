package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.vision.tjb;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.framework.abilities.search.cvgraph.bean.LabelQueryEntry;
import com.oplus.gallery.framework.abilities.search.cvgraph.p000enum.RelationType;
import com.platform.usercenter.sdk.verifysystembasic.data.AcOperateType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LabelCompletion.kt */
@SourceDebugExtension({"SMAP\nLabelCompletion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LabelCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/LabelCompletion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1#2:242\n215#3:243\n216#3:246\n1855#4,2:244\n1855#4,2:247\n1549#4:249\n1620#4,3:250\n*S KotlinDebug\n*F\n+ 1 LabelCompletion.kt\ncom/oplus/gallery/framework/abilities/search/completion/LabelCompletion\n*L\n171#1:243\n171#1:246\n172#1:244,2\n189#1:247,2\n207#1:249\n207#1:250,3\n*E\n"})
/* loaded from: classes9.dex */
public final class whb extends eo1 {
    public static final LinkedHashMap d = new LinkedHashMap();
    public final Context c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public whb(Context context, qfb qfb) {
        super(context, qfb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.c = context;
    }

    public static LinkedHashMap e(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object obj;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        pib pib = pib.f8516a;
        Intrinsics.checkNotNullParameter(str, "queryString");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit  queryString is empty!");
            return new LinkedHashMap();
        }
        kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit  queryString: ".concat(str));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LabelQueryEntry labelQueryEntry = new LabelQueryEntry(str);
        qib.g(pib.b, labelQueryEntry);
        Iterator it = labelQueryEntry.b.iterator();
        while (it.hasNext()) {
            ihb ihb = (ihb) it.next();
            Integer valueOf = Integer.valueOf(ihb.f5499a);
            String str2 = ihb.c;
            if (str2.length() == 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8) {
                str2 = ihb.b;
            }
            linkedHashMap.putIfAbsent(valueOf, str2);
            String str3 = ihb.c;
            if (str3.length() == 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                str3 = ihb.b;
            }
            umj.b(ihb.d, str3);
        }
        kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit queryLabelOrSynonymWord end. " + labelQueryEntry.b);
        qib.c(pib.b, labelQueryEntry, RelationType.SYNONYM_TYPE);
        Iterator it2 = labelQueryEntry.c.iterator();
        while (it2.hasNext()) {
            ihb ihb2 = (ihb) it2.next();
            Iterator it3 = labelQueryEntry.c.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (Intrinsics.areEqual(((ihb) obj).c, ihb2.b)) {
                    break;
                }
            }
            ihb ihb3 = (ihb) obj;
            if (ihb3 == null || Intrinsics.areEqual(ihb3, ihb2)) {
                String str4 = ihb2.c;
                if (str4.length() == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    str4 = ihb2.b;
                }
                if (!linkedHashMap.containsValue(str4)) {
                    linkedHashMap.putIfAbsent(Integer.valueOf(ihb2.f5499a), str4);
                    String str5 = ihb2.c;
                    if (str5.length() == 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        str5 = ihb2.b;
                    }
                    umj.b(ihb2.d, str5);
                }
            }
        }
        kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit queryCompletionWord end. " + labelQueryEntry.c);
        if (linkedHashMap.isEmpty()) {
            qib.d(pib.b, labelQueryEntry);
            Iterator it4 = labelQueryEntry.b.iterator();
            while (it4.hasNext()) {
                ihb ihb4 = (ihb) it4.next();
                Integer valueOf2 = Integer.valueOf(ihb4.f5499a);
                String str6 = ihb4.c;
                if (str6.length() == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    str6 = ihb4.b;
                }
                linkedHashMap.putIfAbsent(valueOf2, str6);
                String str7 = ihb4.c;
                if (str7.length() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    str7 = ihb4.b;
                }
                umj.b(ihb4.d, str7);
            }
            kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit  queryCorrectingWord end. " + labelQueryEntry.b);
            if (!linkedHashMap.isEmpty()) {
                qib.c(pib.b, labelQueryEntry, RelationType.CORRECTING_TYPE);
                Iterator it5 = labelQueryEntry.c.iterator();
                while (it5.hasNext()) {
                    ihb ihb5 = (ihb) it5.next();
                    Integer valueOf3 = Integer.valueOf(ihb5.f5499a);
                    String str8 = ihb5.c;
                    if (str8.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        str8 = ihb5.b;
                    }
                    linkedHashMap.putIfAbsent(valueOf3, str8);
                    String str9 = ihb5.c;
                    if (str9.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str9 = ihb5.b;
                    }
                    umj.b(ihb5.d, str9);
                }
                kg8.b("LabelGraphSearchAbility", 3, "queryCompletionForKit  queryCompletionWord end. " + labelQueryEntry.c);
            }
        }
        return linkedHashMap;
    }

    public static ArrayList h(String str, LinkedHashMap linkedHashMap) {
        List<Pair> list = MapsKt.toList(linkedHashMap);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Pair pair : list) {
            arrayList.add(new y9i((String) pair.getSecond(), 4096, String.valueOf(((Number) pair.getFirst()).intValue()), str));
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.eo1, com.oplus.aiunit.vision.f7a
    public final List a(Bundle bundle, String str) {
        boolean z;
        LinkedHashMap linkedHashMap;
        LinkedHashMap linkedHashMap2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Label.complete");
        long currentTimeMillis = System.currentTimeMillis();
        String string = bundle.getString(AcOperateType.COMPLETE_TYPE, "");
        if (pib.b(this.c) || (bi8.V() && yij.d)) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(string, "correct")) {
            if (z) {
                Intrinsics.checkNotNullParameter(str, "word");
                if (str.length() == 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    kg8.b("LabelGraphSearchAbility", 3, "wordCorrectionForKit  word is empty!");
                    linkedHashMap = new LinkedHashMap();
                } else {
                    linkedHashMap = new LinkedHashMap();
                    LabelQueryEntry labelQueryEntry = new LabelQueryEntry(str);
                    qib.d(pib.b, labelQueryEntry);
                    Iterator it = labelQueryEntry.b.iterator();
                    while (it.hasNext()) {
                        ihb ihb = (ihb) it.next();
                        Integer valueOf = Integer.valueOf(ihb.f5499a);
                        String str2 = ihb.c;
                        if (str2.length() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            str2 = ihb.b;
                        }
                        linkedHashMap.putIfAbsent(valueOf, str2);
                        String str3 = ihb.c;
                        if (str3.length() == 0) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        if (z9) {
                            str3 = ihb.b;
                        }
                        umj.b(ihb.d, str3);
                    }
                    kg8.b("LabelGraphSearchAbility", 3, "wordCorrectionForKit  queryCorrectingWord end. " + labelQueryEntry.b);
                }
            } else {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.putAll(g(str));
                linkedHashMap = linkedHashMap2;
            }
        } else if (!Intrinsics.areEqual(string, "complete_syn_cor")) {
            linkedHashMap = z ? e(str) : f(str);
        } else if (z) {
            Intrinsics.checkNotNullParameter(str, "word");
            if (str.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.b("LabelGraphSearchAbility", 3, "wordCompletionForKit  word is empty!");
                linkedHashMap = new LinkedHashMap();
            } else {
                kg8.b("LabelGraphSearchAbility", 3, "wordCompletionForKit  queryString: ".concat(str));
                linkedHashMap = new LinkedHashMap();
                LabelQueryEntry labelQueryEntry2 = new LabelQueryEntry(str);
                qib.g(pib.b, labelQueryEntry2);
                Iterator it2 = labelQueryEntry2.b.iterator();
                while (it2.hasNext()) {
                    ihb ihb2 = (ihb) it2.next();
                    Integer valueOf2 = Integer.valueOf(ihb2.f5499a);
                    String str4 = ihb2.c;
                    if (str4.length() == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        str4 = ihb2.b;
                    }
                    linkedHashMap.putIfAbsent(valueOf2, str4);
                    String str5 = ihb2.c;
                    if (str5.length() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        str5 = ihb2.b;
                    }
                    umj.b(ihb2.d, str5);
                }
                kg8.b("LabelGraphSearchAbility", 3, "wordCompletionForKit queryLabelOrSynonymWord end. " + labelQueryEntry2.b);
                if (linkedHashMap.isEmpty()) {
                    qib.d(pib.b, labelQueryEntry2);
                    Iterator it3 = labelQueryEntry2.b.iterator();
                    while (it3.hasNext()) {
                        ihb ihb3 = (ihb) it3.next();
                        Integer valueOf3 = Integer.valueOf(ihb3.f5499a);
                        String str6 = ihb3.c;
                        if (str6.length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            str6 = ihb3.b;
                        }
                        linkedHashMap.putIfAbsent(valueOf3, str6);
                        String str7 = ihb3.c;
                        if (str7.length() == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            str7 = ihb3.b;
                        }
                        umj.b(ihb3.d, str7);
                    }
                    kg8.b("LabelGraphSearchAbility", 3, "wordCompletionForKit  queryCorrectingWord end. " + labelQueryEntry2.b);
                }
            }
        } else {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(g(str));
            linkedHashMap = linkedHashMap2;
        }
        LinkedHashMap linkedHashMap3 = d;
        linkedHashMap3.clear();
        linkedHashMap3.putAll(linkedHashMap);
        kg8.e("Search.LabelCompletion", "[queryComplete] costTime:" + (System.currentTimeMillis() - currentTimeMillis) + ", query:" + str + ", completeLabels:" + linkedHashMap3, null);
        qi8.g();
        return h(str, linkedHashMap3);
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final int b() {
        return 4;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public final ArrayList c(String str) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        qi8.d("Label.complete");
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap2 = d;
        linkedHashMap2.clear();
        if (pib.b(this.c) || (bi8.V() && yij.d)) {
            linkedHashMap = e(str);
        } else {
            linkedHashMap = f(str);
        }
        linkedHashMap2.putAll(linkedHashMap);
        kg8.e("Search.LabelCompletion", "[complete] costTime:" + (System.currentTimeMillis() - currentTimeMillis), null);
        qi8.g();
        kg8.e("Search.LabelCompletion", "[queryComplete] query:" + str + ", completeLabels:" + linkedHashMap, null);
        return h(str, linkedHashMap);
    }

    public final LinkedHashMap f(String str) {
        wij d2 = d(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ConcurrentHashMap<Integer, List<String>> concurrentHashMap = this.b.h;
        if (concurrentHashMap != null) {
            Set<Map.Entry<Integer, List<String>>> entrySet = concurrentHashMap.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet, "<get-entries>(...)");
            Iterator<T> it = entrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Intrinsics.checkNotNull(entry);
                Integer num = (Integer) entry.getKey();
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String str2 = (String) it2.next();
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                            String lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (d2.b(lowerCase, str) && str2.length() != str.length()) {
                                Intrinsics.checkNotNull(num);
                                linkedHashMap2.put(num, str2);
                                break;
                            }
                        }
                    }
                }
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(g(str));
        return linkedHashMap;
    }

    public final LinkedHashMap g(String str) {
        HashMap<Integer, HashSet<Integer>> hashMap;
        Object obj;
        mfb mfb = this.b;
        if (mfb.i == null) {
            return new LinkedHashMap();
        }
        tjb f = tjb.f();
        ConcurrentHashMap<Integer, HashSet<Integer>> concurrentHashMap = mfb.i;
        if (concurrentHashMap != null) {
            hashMap = new HashMap<>(concurrentHashMap);
        } else {
            hashMap = null;
        }
        tjb.a m = f.m(str, hashMap);
        if (m == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, List<String>> hashMap2 = m.f10375a;
        if (hashMap2 != null) {
            for (Map.Entry<String, List<String>> entry : hashMap2.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                Intrinsics.checkNotNull(value);
                for (String str2 : value) {
                    try {
                        Result.Companion companion = Result.Companion;
                        Intrinsics.checkNotNull(str2);
                        Integer valueOf = Integer.valueOf(Integer.parseInt(str2));
                        Intrinsics.checkNotNull(key);
                        linkedHashMap.put(valueOf, key);
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r2 = Result.m102exceptionOrNullimpl(obj);
                    if (r2 != null) {
                        kg8.o("Search.LabelCompletion", "[getMatchLabelIdToLabelNameMap] labelId.toInt() error: ", r2);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
