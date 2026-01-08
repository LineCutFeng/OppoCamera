package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import com.oplus.aiunit.vision.u16;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RestoreTask.kt */
@SourceDebugExtension({"SMAP\nRestoreTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestoreTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/RestoreTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,158:1\n1603#2,9:159\n1855#2:168\n1856#2:170\n1612#2:171\n766#2:173\n857#2,2:174\n1603#2,9:176\n1855#2:185\n1856#2:187\n1612#2:188\n1603#2,9:190\n1855#2:199\n1856#2:201\n1612#2:202\n1360#2:204\n1446#2,5:205\n1549#2:210\n1620#2,3:211\n1549#2:214\n1620#2,3:215\n1549#2:218\n1620#2,3:219\n1#3:169\n1#3:172\n1#3:186\n1#3:189\n1#3:200\n1#3:203\n*S KotlinDebug\n*F\n+ 1 RestoreTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/RestoreTask\n*L\n65#1:159,9\n65#1:168\n65#1:170\n65#1:171\n68#1:173\n68#1:174,2\n72#1:176,9\n72#1:185\n72#1:187\n72#1:188\n80#1:190,9\n80#1:199\n80#1:201\n80#1:202\n100#1:204\n100#1:205,5\n101#1:210\n101#1:211,3\n127#1:214\n127#1:215,3\n128#1:218\n128#1:219,3\n65#1:169\n72#1:186\n80#1:200\n*E\n"})
/* loaded from: classes9.dex */
public final class mzi {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7390a;
    public final String b;
    public final AbstractPlugin c;
    public final List<lse> d;
    public final Function0<Boolean> e;
    public final Function1<Integer, Unit> f;

    public mzi(Context context, String str, AbstractPlugin abstractPlugin, List list, u16.a aVar, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        Intrinsics.checkNotNullParameter(list, "dataList");
        Intrinsics.checkNotNullParameter(aVar, "cancelCondition");
        this.f7390a = context;
        this.b = str;
        this.c = abstractPlugin;
        this.d = list;
        this.e = aVar;
        this.f = function1;
    }

    public final d5i a() {
        String str;
        d5i d5i;
        boolean z;
        d5i d5i2;
        Iterable iterable;
        Set<lse> set;
        oz1[] oz1Arr;
        h6n h6n;
        List<lse> list = this.d;
        int i = 0;
        if (list.isEmpty()) {
            return new d5i(1, 0);
        }
        Function0<Boolean> function0 = this.e;
        if (function0.invoke().booleanValue()) {
            kg8.o("RestoreTask", "restoreDatabase, cancel call, return", null);
        } else {
            List<lse> list2 = list;
            ArrayList arrayList = new ArrayList();
            for (lse lse : list2) {
                String str2 = lse.f6900a;
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
            wse.f11839a.getClass();
            ArrayList d = wse.d("_data", arrayList);
            if (d == null || (iterable = CollectionsKt___CollectionsKt.toHashSet(d)) == null) {
                iterable = SetsKt.emptySet();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                if (CollectionsKt.contains(iterable, ((lse) obj).f6900a)) {
                    arrayList2.add(obj);
                }
            }
            Set set2 = CollectionsKt.toSet(arrayList2);
            if (!set2.isEmpty()) {
                set = set2;
            } else {
                set = null;
            }
            if (set != null) {
                ArrayList arrayList3 = new ArrayList();
                for (lse lse2 : set) {
                    String str3 = lse2.f6900a;
                    if (str3 != null) {
                        wse wse = wse.f11839a;
                        ContentValues i2 = x16.i(lse2);
                        wse.getClass();
                        h6n = wse.f(str3, i2);
                    } else {
                        h6n = null;
                    }
                    if (h6n != null) {
                        arrayList3.add(h6n);
                    }
                }
                wse.f11839a.getClass();
                oz1Arr = wse.b(arrayList3);
            } else {
                oz1Arr = null;
            }
            ArrayList arrayList4 = new ArrayList();
            for (lse lse3 : CollectionsKt.minus((Iterable) list2, (Iterable) set2)) {
                wse wse2 = wse.f11839a;
                ContentValues i3 = x16.i(lse3);
                wse2.getClass();
                x2b e = wse.e(i3);
                if (e != null) {
                    arrayList4.add(e);
                }
            }
            wse.f11839a.getClass();
            kg8.i("RestoreTask", new fzi(this, set2, oz1Arr, wse.a(arrayList4)), 2);
        }
        List<lse> list3 = list;
        ArrayList arrayList5 = new ArrayList();
        for (lse lse4 : list3) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList5, CollectionsKt.listOf((Object[]) new tt7[]{x16.n(lse4.c()), x16.n(lse4.a())}));
        }
        List filterNotNull = CollectionsKt.filterNotNull(arrayList5);
        List list4 = filterNotNull;
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
        Iterator it = list4.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            str = this.b;
            if (!hasNext) {
                break;
            }
            arrayList6.add(x16.h((tt7) it.next(), str));
        }
        Context context = this.f7390a;
        Intrinsics.checkNotNullParameter(context, "context");
        String f = new tt7(context.getFilesDir(), "edit/parametric/files").f();
        Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
        boolean s = pv7.s(f);
        Function1<Integer, Unit> function1 = this.f;
        AbstractPlugin abstractPlugin = this.c;
        if (s) {
            kg8.i("RestoreTask", new gzi(filterNotNull), 2);
            int size = filterNotNull.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    d5i = new d5i(1, filterNotNull.size());
                    break;
                } else if (function0.invoke().booleanValue()) {
                    kg8.i("RestoreTask", new hzi(i4), 2);
                    d5i = new d5i(2, i);
                    break;
                } else {
                    tt7 tt7 = (tt7) filterNotNull.get(i4);
                    if (!tt7.e()) {
                        if (!ehc.b(abstractPlugin, (String) arrayList6.get(i4), tt7)) {
                            kg8.u("RestoreTask", null, new izi(tt7), 2);
                        }
                        if (function1 != null) {
                            function1.invoke(Integer.valueOf(i4 + 1));
                        }
                    }
                    i4++;
                    i = 0;
                }
            }
        } else {
            kg8.o("RestoreTask", "restoreBaseFile, target dir not exist, return", null);
            d5i = new d5i(3, 0);
        }
        if (d5i.f3120a == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return d5i;
        }
        ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        for (lse lse5 : list3) {
            arrayList7.add(x16.n(lse5.e()));
        }
        List filterNotNull2 = CollectionsKt.filterNotNull(arrayList7);
        List<tt7> list5 = filterNotNull2;
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
        for (tt7 tt72 : list5) {
            String f2 = tt72.f();
            Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
            arrayList8.add(x16.k(str, f2));
        }
        kg8.i("RestoreTask", new jzi(filterNotNull2), 2);
        int size2 = filterNotNull2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                d5i2 = new d5i(1, filterNotNull2.size());
                break;
            } else if (function0.invoke().booleanValue()) {
                kg8.i("RestoreTask", new kzi(i5), 2);
                d5i2 = new d5i(2, 0);
                break;
            } else {
                tt7 tt73 = (tt7) filterNotNull2.get(i5);
                if (!tt73.e()) {
                    if (!pv7.s(tt73.n().f())) {
                        kg8.o("RestoreTask", "OriginResFileRecoveryTask.restoreFile, target dir not exist, return", null);
                        d5i2 = new d5i(3, 0);
                        break;
                    }
                    if (!ehc.b(abstractPlugin, (String) arrayList8.get(i5), tt73)) {
                        kg8.u("RestoreTask", null, new lzi(tt73), 2);
                    }
                    if (function1 != null) {
                        function1.invoke(Integer.valueOf(i5 + 1));
                    }
                }
                i5++;
            }
        }
        return d5i2;
    }
}
