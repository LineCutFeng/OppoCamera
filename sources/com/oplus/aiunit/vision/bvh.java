package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.scene.Scene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewSheetSectionSet.kt */
/* loaded from: classes10.dex */
public final class bvh extends Lambda implements Function1<Scene, fia> {
    final /* synthetic */ orf $scenes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bvh(orf orf) {
        super(1);
        this.$scenes = orf;
    }

    public final fia invoke(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.$scenes.b(scene);
    }
}
