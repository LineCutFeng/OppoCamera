package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systems.fallback.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FallbackSystem.kt */
@SourceDebugExtension({"SMAP\nFallbackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$configManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,366:1\n69#2:367\n*S KotlinDebug\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$configManager$2\n*L\n57#1:367\n*E\n"})
/* loaded from: classes8.dex */
public final class pp7 extends Lambda implements Function0<t1> {
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pp7(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final t1 invoke() {
        return (t1) a16.b(this.this$0).get("configs");
    }
}
