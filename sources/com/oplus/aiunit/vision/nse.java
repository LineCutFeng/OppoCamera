package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ParametricEditingTask.kt */
@SourceDebugExtension({"SMAP\nParametricEditingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParametricEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/ParametricEditingTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,78:1\n1855#2,2:79\n*S KotlinDebug\n*F\n+ 1 ParametricEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/ParametricEditingTask\n*L\n69#1:79,2\n*E\n"})
/* loaded from: classes10.dex */
public final class nse extends jv1 {
    public final String b = "ParametricEditingTask";
    public final List<jv1> c;

    /* compiled from: ParametricEditingTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ jv1 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(jv1 jv1) {
            super(0);
            this.$it = jv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, task=" + this.$it.getName();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nse(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.c = CollectionsKt.mutableListOf(new wai(laj), new rv8(laj), new ov4(laj), new tcj(laj), new raj(laj), new saj(laj), new kcj(laj), new scj(laj, "KEY_TEMP_FILE"), new qcj(laj), new paj(laj), new c7i(laj), new xmh(laj), new omd(laj));
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        for (jv1 jv1 : this.c) {
            kg8.i("ParametricEditingTask", new a(jv1), 2);
            jv1.run();
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
