package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShutdownSystem.kt */
@SourceDebugExtension({"SMAP\nShutdownSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem$destroyRenderTargets$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1855#2,2:100\n1855#2,2:102\n*S KotlinDebug\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem$destroyRenderTargets$1\n*L\n76#1:100,2\n77#1:102,2\n*E\n"})
/* loaded from: classes8.dex */
public final class zkk extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<zri> $recyclingRenderTargets;
    final /* synthetic */ msi $renderingManager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zkk(List<zri> list, msi msi) {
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
            msi2.R(zri2);
        }
    }
}
