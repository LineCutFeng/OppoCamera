package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseOliveEditingTask.kt */
@SourceDebugExtension({"SMAP\nBaseOliveEditingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOliveEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/BaseOliveEditingTask\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n17#2,5:151\n22#2:158\n1855#3,2:156\n*S KotlinDebug\n*F\n+ 1 BaseOliveEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/BaseOliveEditingTask\n*L\n137#1:151,5\n137#1:158\n138#1:156,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class ps1 extends jv1 {
    public final List<tka> b = CollectionsKt.emptyList();
    public final List<tka> c = CollectionsKt.emptyList();
    public final List<tka> d = CollectionsKt.emptyList();
    public final List<tka> e = CollectionsKt.emptyList();
    public final List<tka> f = CollectionsKt.emptyList();
    public final List<tka> g = CollectionsKt.emptyList();

    /* compiled from: BaseOliveEditingTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tka $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tka tka) {
            super(0);
            this.$it = tka;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, " + this.$it.getName();
        }
    }

    /* compiled from: BaseOliveEditingTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$it = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, costTime=" + this.$it;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        boolean z;
        List<tka> list;
        long currentTimeMillis = System.currentTimeMillis();
        laj laj = this.f6060a;
        m1e m1e = (m1e) laj.a("KEY_OLIVE_DATA", "BaseOliveEditingTask");
        kg8.c("BaseOliveEditingTask", 3, new us1(m1e));
        Boolean bool = (Boolean) laj.a("KEY_OLIVE_VIDEO_CHANGED", "BaseOliveEditingTask");
        boolean z2 = false;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if (z) {
            kg8.s("BaseOliveEditingTask", 3, null, vs1.INSTANCE, 4);
            list = d();
        } else if (m1e == null) {
            kg8.s("BaseOliveEditingTask", 3, null, ws1.INSTANCE, 4);
            list = CollectionsKt.emptyList();
        } else {
            Boolean bool2 = (Boolean) laj.a("key_olive_cover_changed", "BaseOliveEditingTask");
            if (bool2 != null) {
                z2 = bool2.booleanValue();
            }
            if (!z2) {
                kg8.s("BaseOliveEditingTask", 3, null, xs1.INSTANCE, 4);
                list = d();
            } else if (!m1e.c) {
                kg8.s("BaseOliveEditingTask", 3, null, qs1.INSTANCE, 4);
                list = c();
            } else if (!m1e.e) {
                kg8.s("BaseOliveEditingTask", 3, null, rs1.INSTANCE, 4);
                list = f();
            } else if (m1e.d) {
                kg8.s("BaseOliveEditingTask", 3, null, ss1.INSTANCE, 4);
                list = g();
            } else {
                kg8.s("BaseOliveEditingTask", 3, null, ts1.INSTANCE, 4);
                list = e();
            }
        }
        for (tka tka : list) {
            kg8.c(getName(), 3, new a(tka));
            tka.run();
        }
        kg8.c(getName(), 3, new b(System.currentTimeMillis() - currentTimeMillis));
    }

    public abstract List<tka> c();

    public abstract List<tka> d();

    public abstract List<tka> e();

    public abstract List<tka> f();

    public abstract List<tka> g();
}
