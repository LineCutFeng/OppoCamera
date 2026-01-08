package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u16;
import com.oplus.backup.sdk.component.plugin.AbstractPlugin;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: BackupTask.kt */
@SourceDebugExtension({"SMAP\nBackupTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackupTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/BackupTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1549#2:76\n1620#2,3:77\n1549#2:80\n1620#2,3:81\n1549#2:84\n1620#2,3:85\n1#3:88\n*S KotlinDebug\n*F\n+ 1 BackupTask.kt\ncom/oplus/gallery/phoneclonepage/br/editinfo/BackupTask\n*L\n49#1:76\n49#1:77,3\n50#1:80\n50#1:81,3\n65#1:84\n65#1:85,3\n*E\n"})
/* loaded from: classes9.dex */
public final class ak1 extends hn1 {
    public final String f;
    public final AbstractPlugin g;
    public final List<lse> h;
    public final Function0<Boolean> i;
    public final Function1<Integer, Unit> j;

    /* compiled from: BackupTask.kt */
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
            return dic.a(this.$it, new StringBuilder("onBackupDatabase, data size = "));
        }
    }

    /* compiled from: BackupTask.kt */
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
            return cic.a(new StringBuilder("onBackupFile, cancel, current="), this.$index, ", return");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ak1(String str, AbstractPlugin abstractPlugin, ArrayList arrayList, u16.a aVar, Function1 function1) {
        super(str, abstractPlugin, arrayList, aVar, function1);
        Intrinsics.checkNotNullParameter(str, "rootPath");
        Intrinsics.checkNotNullParameter(abstractPlugin, "plugin");
        Intrinsics.checkNotNullParameter(arrayList, "dataList");
        Intrinsics.checkNotNullParameter(aVar, "cancelCondition");
        this.f = str;
        this.g = abstractPlugin;
        this.h = arrayList;
        this.i = aVar;
        this.j = function1;
    }

    @Override // com.oplus.aiunit.vision.hn1
    public final void a() {
        String h;
        List<lse> list = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (lse lse : list) {
            Intrinsics.checkNotNullParameter(lse, "<this>");
            arrayList.add(new w16(lse.f6900a, lse.b, lse.c, Integer.valueOf(lse.d), lse.e));
        }
        kg8.i("BackupTask", new a(arrayList), 2);
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (!(arrayList == null || (h = ydb.h(arrayList)) == null)) {
            String str = this.f;
            Intrinsics.checkNotNullParameter(str, "rootPath");
            ehc.o(this.g.getFileDescriptor(str + "/GallerySysData/Edit/edit_info_slow_motion_db.txt"), h);
        }
    }

    @Override // com.oplus.aiunit.vision.hn1
    public final d5i b() {
        boolean z;
        d5i b2 = super.b();
        if (b2.f3120a == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return b2;
        }
        List<lse> list = this.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (lse lse : list) {
            arrayList.add(x16.n(lse.e()));
        }
        List filterNotNull = CollectionsKt.filterNotNull(arrayList);
        List<tt7> list2 = filterNotNull;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (tt7 tt7 : list2) {
            String f = tt7.f();
            Intrinsics.checkNotNullExpressionValue(f, "getAbsolutePath(...)");
            arrayList2.add(x16.k(this.f, f));
        }
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            if (this.i.invoke().booleanValue()) {
                kg8.i("BaseBackupTask", new b(i), 2);
                return new d5i(2, RangesKt.coerceAtLeast(i - 1, 0));
            }
            ehc.a(this.g, (String) arrayList2.get(i), (tt7) filterNotNull.get(i));
            Function1<Integer, Unit> function1 = this.j;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i + 1));
            }
        }
        return new d5i(1, arrayList2.size());
    }
}
