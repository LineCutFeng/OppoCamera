package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetupSystem.kt */
@SourceDebugExtension({"SMAP\nSetupSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetupSystem.kt\ncom/oplus/gallery/cobox/systems/setup/SetupSystem$assetManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,659:1\n69#2:660\n*S KotlinDebug\n*F\n+ 1 SetupSystem.kt\ncom/oplus/gallery/cobox/systems/setup/SetupSystem$assetManager$2\n*L\n79#1:660\n*E\n"})
/* loaded from: classes8.dex */
public final class s3k extends Lambda implements Function0<m71> {
    final /* synthetic */ r3k this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s3k(r3k r3k) {
        super(0);
        this.this$0 = r3k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final m71 invoke() {
        return (m71) a16.b(this.this$0).get("assets");
    }
}
