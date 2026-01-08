package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShutdownSystem.kt */
@SourceDebugExtension({"SMAP\nShutdownSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem$taskManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,99:1\n69#2:100\n*S KotlinDebug\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem$taskManager$2\n*L\n43#1:100\n*E\n"})
/* loaded from: classes8.dex */
public final class elk extends Lambda implements Function0<TaskManager> {
    final /* synthetic */ flk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public elk(flk flk) {
        super(0);
        this.this$0 = flk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final TaskManager invoke() {
        return (TaskManager) a16.b(this.this$0).get("tasks");
    }
}
