package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: NormalEditingTask.kt */
@SourceDebugExtension({"SMAP\nNormalEditingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NormalEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/NormalEditingTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n1855#2,2:72\n*S KotlinDebug\n*F\n+ 1 NormalEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/NormalEditingTask\n*L\n63#1:72,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ild extends jv1 {
    public final String b = "NormalEditingTask";
    public final ArrayList<tka> c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ild(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.c = CollectionsKt.arrayListOf(new wai(laj), new rv8(laj), new tcj(laj), new raj(laj), new saj(laj), new kcj(laj), new scj(laj, "KEY_TEMP_FILE"), new qcj(laj), new y4i(laj), new xmh(laj), new omd(laj), new g87(laj));
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        for (tka tka : this.c) {
            tka.run();
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
