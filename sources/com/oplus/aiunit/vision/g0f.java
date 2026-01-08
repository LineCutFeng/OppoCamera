package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetDetailAlbumFragment.kt */
/* loaded from: classes8.dex */
public final class g0f extends Lambda implements Function0<String> {
    final /* synthetic */ String $finalRelationShipName;
    final /* synthetic */ int $finalRelationShipType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g0f(String str, int i) {
        super(0);
        this.$finalRelationShipName = str;
        this.$finalRelationShipType = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "relationship result: finalRelationShipName=" + this.$finalRelationShipName + ",finalRelationShipType=" + this.$finalRelationShipType;
    }
}
