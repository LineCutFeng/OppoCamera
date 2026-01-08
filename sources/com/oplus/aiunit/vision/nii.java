package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecoveryEditingTask.kt */
@SourceDebugExtension({"SMAP\nRecoveryEditingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/RecoveryEditingTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1855#2,2:69\n*S KotlinDebug\n*F\n+ 1 RecoveryEditingTask.kt\ncom/oplus/gallery/photoeditor/editingvvm/output/task/RecoveryEditingTask\n*L\n59#1:69,2\n*E\n"})
/* loaded from: classes10.dex */
public final class nii extends jv1 {
    public final String b = "RecoveryEditingTask";
    public final ArrayList<jv1> c;

    /* compiled from: RecoveryEditingTask.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, task=EncryptionTask";
        }
    }

    /* compiled from: RecoveryEditingTask.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ jv1 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(jv1 jv1) {
            super(0);
            this.$it = jv1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "run, task=" + this.$it.getName();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nii(laj laj) {
        super(laj);
        Intrinsics.checkNotNullParameter(laj, "saveData");
        this.c = CollectionsKt.arrayListOf(new wai(laj), new rv8(laj), new gv4(laj), new c7i(laj), new xmh(laj), new omd(laj));
    }

    @Override // com.oplus.aiunit.vision.jv1
    public final void a() {
        b65 b65;
        Lazy lazy = aaj.f1841a;
        laj laj = this.f6060a;
        Object obj = laj.f6685a.get("KEY_DATA_SOURCE");
        Uri uri = null;
        if (obj instanceof b65) {
            b65 = (b65) obj;
        } else {
            b65 = null;
        }
        if (b65 != null) {
            uri = b65.f2226a;
        }
        if (aaj.c(uri)) {
            kg8.i("RecoveryEditingTask", a.INSTANCE, 2);
            new g87(laj).run();
            return;
        }
        for (jv1 jv1 : this.c) {
            kg8.i("RecoveryEditingTask", new b(jv1), 2);
            jv1.run();
        }
    }

    @Override // com.oplus.aiunit.vision.tka
    public final String getName() {
        return this.b;
    }
}
