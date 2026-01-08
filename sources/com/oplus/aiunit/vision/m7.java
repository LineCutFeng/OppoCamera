package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class m7 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, List<String>> $faceInfoMirrorMap;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7(Map<String, ? extends List<String>> map) {
        super(0);
        this.$faceInfoMirrorMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$faceInfoMirrorMap, new StringBuilder("executeVerifying: before verifying, faceInfoMirrorMap size = "));
    }
}
