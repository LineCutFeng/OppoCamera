package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$taskManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,816:1\n69#2:817\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$taskManager$2\n*L\n123#1:817\n*E\n"})
/* loaded from: classes8.dex */
public final class d3l extends Lambda implements Function0<TaskManager> {
    final /* synthetic */ SpawnSystem this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d3l(SpawnSystem spawnSystem) {
        super(0);
        this.this$0 = spawnSystem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final TaskManager invoke() {
        return (TaskManager) a16.b(this.this$0).get("tasks");
    }
}
