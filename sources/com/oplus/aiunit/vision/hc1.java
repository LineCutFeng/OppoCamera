package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AudioMixSystem.kt */
@SourceDebugExtension({"SMAP\nAudioMixSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioMixSystem.kt\ncom/oplus/gallery/cobox/systems/audiomix/AudioMixSystem$configManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,240:1\n69#2:241\n*S KotlinDebug\n*F\n+ 1 AudioMixSystem.kt\ncom/oplus/gallery/cobox/systems/audiomix/AudioMixSystem$configManager$2\n*L\n58#1:241\n*E\n"})
/* loaded from: classes8.dex */
public final class hc1 extends Lambda implements Function0<t1> {
    final /* synthetic */ gc1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hc1(gc1 gc1) {
        super(0);
        this.this$0 = gc1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final t1 invoke() {
        return (t1) a16.b(this.this$0).get("configs");
    }
}
