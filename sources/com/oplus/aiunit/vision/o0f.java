package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PersonPetGroupAlbum.kt */
/* loaded from: classes8.dex */
public final class o0f extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $limitCount;
    final /* synthetic */ Ref.IntRef $limitStart;
    final /* synthetic */ boolean $needMemoriesItem;
    final /* synthetic */ boolean $needRevert;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0f(Ref.IntRef intRef, Ref.IntRef intRef2, boolean z, boolean z2) {
        super(0);
        this.$limitStart = intRef;
        this.$limitCount = intRef2;
        this.$needMemoriesItem = z;
        this.$needRevert = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getMediaItem,  start:" + this.$limitStart.element + ", count:" + this.$limitCount.element + ", needMemoriesItem:" + this.$needMemoriesItem + ", needRevert:" + this.$needRevert;
    }
}
