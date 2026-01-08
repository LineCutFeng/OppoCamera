package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DefaultRenderer.kt */
@SourceDebugExtension({"SMAP\nDefaultRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/DefaultRenderer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1855#2,2:38\n*S KotlinDebug\n*F\n+ 1 DefaultRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/DefaultRenderer\n*L\n25#1:38,2\n*E\n"})
/* loaded from: classes9.dex */
public final class sb5 extends ksi {
    public sb5() {
        super("DefaultRender");
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        for (gsi gsi : this.h) {
            gsi.f(eri, o69);
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
