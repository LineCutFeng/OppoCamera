package com.oplus.aiunit.vision;

import com.google.gson.JsonArray;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySyncAlbumCompatible.kt */
/* loaded from: classes9.dex */
public final class ut8 extends Lambda implements Function0<String> {
    final /* synthetic */ JsonArray $jsonArray;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ut8(JsonArray jsonArray) {
        super(0);
        this.$jsonArray = jsonArray;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "processBackupResultFromServer, json. jsonArray = " + this.$jsonArray;
    }
}
