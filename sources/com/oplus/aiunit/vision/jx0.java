package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimatingSystem.kt */
@SourceDebugExtension({"SMAP\nAnimatingSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatingSystem.kt\ncom/oplus/gallery/cobox/systems/animating/AnimatingSystem$layoutManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,197:1\n69#2:198\n*S KotlinDebug\n*F\n+ 1 AnimatingSystem.kt\ncom/oplus/gallery/cobox/systems/animating/AnimatingSystem$layoutManager$2\n*L\n58#1:198\n*E\n"})
/* loaded from: classes8.dex */
public final class jx0 extends Lambda implements Function0<LayoutManager> {
    final /* synthetic */ ix0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jx0(ix0 ix0) {
        super(0);
        this.this$0 = ix0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LayoutManager invoke() {
        return (LayoutManager) a16.b(this.this$0).get("layout");
    }
}
