package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderingSystem.kt */
@SourceDebugExtension({"SMAP\nRenderingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem$presentationTransformPrebuild$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,597:1\n69#2:598\n*S KotlinDebug\n*F\n+ 1 RenderingSystem.kt\ncom/oplus/gallery/cobox/systems/rendering/RenderingSystem$presentationTransformPrebuild$2\n*L\n109#1:598\n*E\n"})
/* loaded from: classes8.dex */
public final class ysi extends Lambda implements Function0<fsh> {
    final /* synthetic */ usi this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ysi(usi usi) {
        super(0);
        this.this$0 = usi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final fsh invoke() {
        nph nph = (nph) a16.b(this.this$0).get("presentation");
        if (nph == null) {
            return null;
        }
        return new fsh(nph);
    }
}
