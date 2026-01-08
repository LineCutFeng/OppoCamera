package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupDataHelper.kt */
/* loaded from: classes8.dex */
public final class a2f extends Lambda implements Function0<String> {
    final /* synthetic */ fue $albumPath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a2f(fue fue) {
        super(0);
        this.$albumPath = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadGroupItemMap personPetGroupAlbum is null, albumPath:" + this.$albumPath;
    }
}
