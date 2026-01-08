package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class do8 extends Lambda implements Function0<String> {
    final /* synthetic */ int $albumSetType;
    final /* synthetic */ ArrayList<fue> $groupIdList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public do8(int i, ArrayList<fue> arrayList) {
        super(0);
        this.$albumSetType = i;
        this.$groupIdList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "createPersonPetGroup, albumSetType=" + this.$albumSetType + ", groupIdList=" + this.$groupIdList;
    }
}
