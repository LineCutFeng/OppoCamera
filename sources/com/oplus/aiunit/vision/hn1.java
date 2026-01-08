package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u16;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: BaseBackupTask.kt */
@SourceDebugExtension({"SMAP\nBaseBackupTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBackupTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/BaseBackupTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1360#2:81\n1446#2,5:82\n1549#2:87\n1620#2,3:88\n1549#2:91\n1620#2,3:92\n1#3:95\n*S KotlinDebug\n*F\n+ 1 BaseBackupTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/BaseBackupTask\n*L\n56#1:81\n56#1:82,5\n57#1:87\n57#1:88,3\n70#1:91\n70#1:92,3\n*E\n"})
/* loaded from: classes9.dex */
public class hn1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f5142a;
    public final AbstractPlugin b;
    public final List<lse> c;
    public final Function0<Boolean> d;
    public final Function1<Integer, Unit> e;

    /* compiled from: BaseBackupTask.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<w16> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<w16> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("backupDatabase, data size = "));
        }
    }

    /* compiled from: BaseBackupTask.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i) {
            super(0);
            this.$index = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("backupFile, cancel base, current="), this.$index, ", return");
        }
    }

    public hn1(String str, AbstractPlugin abstractPlugin, List list, u16.a aVar, Function1 function1) {
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        Intrinsics.checkNotNullParameter(list, "dataList");
        Intrinsics.checkNotNullParameter(aVar, "cancelCondition");
        this.f5142a = str;
        this.b = abstractPlugin;
        this.c = list;
        this.d = aVar;
        this.e = function1;
    }

    public void a() {
        String h;
        List<lse> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (lse lse : list) {
            Intrinsics.checkNotNullParameter(lse, "<this>");
            arrayList.add(new w16(lse.f6900a, lse.b, lse.c, Integer.valueOf(lse.d), lse.e));
        }
        kg8.i("BaseBackupTask", new a(arrayList), 2);
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (!(arrayList == null || (h = ydb.h(arrayList)) == null)) {
            String str = this.f5142a;
            Intrinsics.checkNotNullParameter(str, "rootPath");
            ehc.o(this.b.getFileDescriptor(str + "/GallerySysData/Edit/edit_info_db.txt"), h);
        }
    }

    public d5i b() {
        ArrayList arrayList = new ArrayList();
        for (lse lse : this.c) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt.listOf((Object[]) new tt7[]{x16.n(lse.c()), x16.n(lse.a())}));
        }
        List filterNotNull = CollectionsKt.filterNotNull(arrayList);
        List<tt7> list = filterNotNull;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (tt7 tt7 : list) {
            arrayList2.add(x16.h(tt7, this.f5142a));
        }
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            if (this.d.invoke().booleanValue()) {
                kg8.i("BaseBackupTask", new b(i), 2);
                return new d5i(2, RangesKt.coerceAtLeast(i - 1, 0));
            }
            ehc.a(this.b, (String) arrayList2.get(i), (tt7) filterNotNull.get(i));
            Function1<Integer, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i + 1));
            }
        }
        return new d5i(1, filterNotNull.size());
    }

    public final d5i c() {
        boolean z = false;
        if (this.c.isEmpty()) {
            return new d5i(1, 0);
        }
        d5i b2 = b();
        if (b2.f3120a == 2) {
            z = true;
        }
        if (z) {
            return b2;
        }
        a();
        return new d5i(1, b2.b);
    }
}
