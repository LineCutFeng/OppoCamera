package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$layoutManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,816:1\n69#2:817\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$layoutManager$2\n*L\n125#1:817\n*E\n"})
/* loaded from: classes8.dex */
public final class x2l extends Lambda implements Function0<LayoutManager> {
    final /* synthetic */ SpawnSystem this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x2l(SpawnSystem spawnSystem) {
        super(0);
        this.this$0 = spawnSystem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutManager invoke() {
        return (LayoutManager) a16.b(this.this$0).get("layout");
    }
}
