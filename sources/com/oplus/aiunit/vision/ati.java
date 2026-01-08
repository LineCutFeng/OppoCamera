package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class ati extends Lambda implements Function0<String> {
    final /* synthetic */ ra7 $entity;
    final /* synthetic */ wj4 $maskColor;
    final /* synthetic */ int $maskId;
    final /* synthetic */ tii $maskRegion;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ati(ra7 ra7, int i, wj4 wj4, tii tii) {
        super(0);
        this.$entity = ra7;
        this.$maskId = i;
        this.$maskColor = wj4;
        this.$maskRegion = tii;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String name = this.$entity.getName();
        int i = this.$maskId;
        wj4 wj4 = this.$maskColor;
        tii tii = this.$maskRegion;
        StringBuilder b = xr4.b("[renderEntityMask] entity=", name, ", maskId=", i, ", maskColor=");
        b.append(wj4);
        b.append(", maskRegion=");
        b.append(tii);
        return b.toString();
    }
}
