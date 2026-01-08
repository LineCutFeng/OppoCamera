package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveExportImageTask.kt */
@SourceDebugExtension({"SMAP\nOliveExportImageTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveExportImageTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/OliveExportImageTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,69:1\n1855#2,2:70\n*S KotlinDebug\n*F\n+ 1 OliveExportImageTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/OliveExportImageTask\n*L\n60#1:70,2\n*E\n"})
/* loaded from: classes10.dex */
public final class wzd extends jv1 {
    public final String b = "OliveExportImageTask";
    public final ArrayList<tka> c;

    /* compiled from: OliveExportImageTask.kt */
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
            return "[OliveExportImageTask] run, task=" + this.$it.getName();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wzd(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.c = CollectionsKt.arrayListOf(new wai(laj), new rv8(laj), new vzd(laj), new tcj(laj), new raj(laj), new xzd(laj), new scj(laj, "KEY_TEMP_FILE"), new qcj(laj), new xmh(laj), new g87(laj));
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        for (tka tka : this.c) {
            kg8.i("OliveExportImageTask", new a(tka), 2);
            tka.run();
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
