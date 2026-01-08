package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$destroyRenderTargets$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,816:1\n1855#2,2:817\n1855#2,2:819\n1855#2,2:821\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$destroyRenderTargets$1\n*L\n213#1:817,2\n214#1:819,2\n215#1:821,2\n*E\n"})
/* loaded from: classes8.dex */
public final class u2l extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<zri> $recyclingRenderTargets;
    final /* synthetic */ msi $renderingManager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u2l(List<zri> list, msi msi) {
        super(0);
        this.$recyclingRenderTargets = list;
        this.$renderingManager = msi;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        msi msi = this.$renderingManager;
        for (zri zri : this.$recyclingRenderTargets) {
            msi.H(zri);
        }
        msi msi2 = this.$renderingManager;
        for (zri zri2 : this.$recyclingRenderTargets) {
            msi2.p0(zri2);
        }
        msi msi3 = this.$renderingManager;
        for (zri zri3 : this.$recyclingRenderTargets) {
            msi3.R(zri3);
        }
    }
}
