package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.dmp.sdk.SearchManager;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.search.dmp.DMPAnalyzer$Category;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpAbility.kt */
@SourceDebugExtension({"SMAP\nDmpAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpAbility.kt\ncom/oplus/gallery/framework/abilities/search/dmp/DmpAbility\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,280:1\n1#2:281\n215#3:282\n216#3:286\n215#3:289\n216#3:293\n1747#4,3:283\n1855#4,2:287\n1747#4,3:290\n731#4,9:294\n37#5,2:303\n*S KotlinDebug\n*F\n+ 1 DmpAbility.kt\ncom/oplus/gallery/framework/abilities/search/dmp/DmpAbility\n*L\n133#1:282\n133#1:286\n242#1:289\n242#1:293\n135#1:283,3\n238#1:287,2\n243#1:290,3\n260#1:294,9\n260#1:303,2\n*E\n"})
/* loaded from: classes9.dex */
public final class jn5 implements p8a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5962a;
    public final qfb b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public HashSet<String> d;
    public HashSet<String> e;
    public HashSet<String> f;
    public HashSet<String> g;

    public jn5(Context context, qfb qfb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.f5962a = context;
        this.b = qfb;
    }

    public static final String b(jn5 jn5, HashMap hashMap) {
        jn5.getClass();
        if (hashMap == null) {
            return null;
        }
        return "Word=" + c(DMPAnalyzer$Category.Word.getValue(), hashMap) + ", Time=" + c(DMPAnalyzer$Category.Time.getValue(), hashMap) + ", Festival=" + c(DMPAnalyzer$Category.Festival.getValue(), hashMap) + ", Location=" + c(DMPAnalyzer$Category.Location.getValue(), hashMap) + ", Tags=" + c(DMPAnalyzer$Category.Tags.getValue(), hashMap) + ", Sensitive=" + c(DMPAnalyzer$Category.Sensitive.getValue(), hashMap);
    }

    public static final String c(String str, HashMap<String, HashSet<String>> hashMap) {
        Integer num;
        StringBuilder sb = new StringBuilder("[");
        HashSet<String> hashSet = hashMap.get(str);
        String str2 = null;
        if (hashSet != null) {
            num = Integer.valueOf(hashSet.size());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        HashSet<String> hashSet2 = hashMap.get(str);
        if (hashSet2 != null) {
            str2 = (String) CollectionsKt.firstOrNull(hashSet2);
        }
        return q15.a(sb, str2, ']');
    }

    @Override // com.oplus.aiunit.vision.p8a
    public final float a() {
        return 0.95f;
    }

    public final SearchManager d() {
        SearchManager instance = SearchManager.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "<get-searchManager>(...)");
        return instance;
    }
}
