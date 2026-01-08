package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PlaybackSystem.kt */
@SourceDebugExtension({"SMAP\nPlaybackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaybackSystem.kt\ncom/oplus/gallery/cobox/systems/playback/PlaybackSystem$assetManager$2\n+ 2 System.kt\ncom/oplus/gallery/cobox/ecs/system/EcsSystem\n*L\n1#1,349:1\n69#2:350\n*S KotlinDebug\n*F\n+ 1 PlaybackSystem.kt\ncom/oplus/gallery/cobox/systems/playback/PlaybackSystem$assetManager$2\n*L\n105#1:350\n*E\n"})
/* loaded from: classes8.dex */
public final class zch extends Lambda implements Function0<m71> {
    final /* synthetic */ hdh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zch(hdh hdh) {
        super(0);
        this.this$0 = hdh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final m71 invoke() {
        return (m71) a16.b(this.this$0).get("assets");
    }
}
