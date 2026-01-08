package com.oplus.aiunit.vision;

import com.google.gson.JsonIOException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class mqn extends Lambda implements Function0<String> {
    final /* synthetic */ JsonIOException $e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mqn(JsonIOException jsonIOException) {
        super(0);
        this.$e = jsonIOException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setSeriesPopupShowDate] error: " + this.$e;
    }
}
