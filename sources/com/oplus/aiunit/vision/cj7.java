package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ExportSystem.kt */
@SourceDebugExtension({"SMAP\nExportSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportSystem.kt\ncom/oplus/gallery/cobox/systems/export/ExportSystem$configManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,156:1\n69#2:157\n*S KotlinDebug\n*F\n+ 1 ExportSystem.kt\ncom/oplus/gallery/cobox/systems/export/ExportSystem$configManager$2\n*L\n55#1:157\n*E\n"})
/* loaded from: classes8.dex */
public final class cj7 extends Lambda implements Function0<t1> {
    final /* synthetic */ bj7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cj7(bj7 bj7) {
        super(0);
        this.this$0 = bj7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final t1 invoke() {
        return (t1) a16.b(this.this$0).get("configs");
    }
}
