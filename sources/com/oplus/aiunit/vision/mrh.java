package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PresentationSystem.kt */
@SourceDebugExtension({"SMAP\nPresentationSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PresentationSystem.kt\ncom/oplus/gallery/cobox/systems/presentation/PresentationSystem$layoutManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,440:1\n69#2:441\n*S KotlinDebug\n*F\n+ 1 PresentationSystem.kt\ncom/oplus/gallery/cobox/systems/presentation/PresentationSystem$layoutManager$2\n*L\n71#1:441\n*E\n"})
/* loaded from: classes8.dex */
public final class mrh extends Lambda implements Function0<LayoutManager> {
    final /* synthetic */ nrh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mrh(nrh nrh) {
        super(0);
        this.this$0 = nrh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutManager invoke() {
        return (LayoutManager) a16.b(this.this$0).get("layout");
    }
}
