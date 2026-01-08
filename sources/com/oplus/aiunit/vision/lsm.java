package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TransformSystem.kt */
@SourceDebugExtension({"SMAP\nTransformSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem$layoutMgr$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,708:1\n69#2:709\n*S KotlinDebug\n*F\n+ 1 TransformSystem.kt\ncom/oplus/gallery/cobox/systems/transform/TransformSystem$layoutMgr$2\n*L\n87#1:709\n*E\n"})
/* loaded from: classes8.dex */
public final class lsm extends Lambda implements Function0<LayoutManager> {
    final /* synthetic */ orm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lsm(orm orm) {
        super(0);
        this.this$0 = orm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutManager invoke() {
        return (LayoutManager) a16.b(this.this$0).get("layout");
    }
}
