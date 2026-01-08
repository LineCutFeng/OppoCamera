package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetAlbumSet.kt */
/* loaded from: classes8.dex */
public final class dye extends Lambda implements Function0<String> {
    final /* synthetic */ fue $path;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dye(fue fue) {
        super(0);
        this.$path = fue;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getPersonAlbum  personAlbum is null, path:" + this.$path;
    }
}
