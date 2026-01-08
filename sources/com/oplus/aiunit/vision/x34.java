package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.msi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxRenderingManager.kt */
@SourceDebugExtension({"SMAP\nCoBoxRenderingManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager$buildMaskContent$1$4\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n*L\n1#1,502:1\n41#2,5:503\n*S KotlinDebug\n*F\n+ 1 CoBoxRenderingManager.kt\ncom/oplus/gallery/cobox/systemdependencies/rendering/CoBoxRenderingManager$buildMaskContent$1$4\n*L\n364#1:503,5\n*E\n"})
/* loaded from: classes8.dex */
public final class x34 extends Lambda implements Function1<oac, Unit> {
    final /* synthetic */ lac $maskIdGenerator;
    final /* synthetic */ asi $maskTarget;
    final /* synthetic */ Function3<oac, asi, msi.a, Unit> $renderingScope;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function3<? super com.oplus.aiunit.vision.oac, ? super com.oplus.aiunit.vision.asi, ? super com.oplus.aiunit.vision.msi$a, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x34(Function3<? super oac, ? super asi, ? super msi.a, Unit> function3, asi asi, lac lac) {
        super(1);
        this.$renderingScope = function3;
        this.$maskTarget = asi;
        this.$maskIdGenerator = lac;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(oac oac) {
        invoke(oac);
        return Unit.INSTANCE;
    }

    public final void invoke(oac oac) {
        Intrinsics.checkNotNullParameter(oac, "$this$useMaskTechnology");
        Function3<oac, asi, msi.a, Unit> function3 = this.$renderingScope;
        asi asi = this.$maskTarget;
        lac lac = this.$maskIdGenerator;
        gj.a("renderMaskContent");
        try {
            function3.invoke(oac, asi, lac);
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }
}
