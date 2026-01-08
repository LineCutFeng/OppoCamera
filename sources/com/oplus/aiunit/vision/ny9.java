package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeyOafCast.kt */
/* loaded from: classes9.dex */
public final class ny9 extends Lambda implements Function0<String> {
    final /* synthetic */ String $albumArtUri;
    final /* synthetic */ boolean $autoExit;
    final /* synthetic */ String $curResUriStr;
    final /* synthetic */ String $lastSentUriStrBeforeSend;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ny9(String str, String str2, String str3, boolean z) {
        super(0);
        this.$lastSentUriStrBeforeSend = str;
        this.$curResUriStr = str2;
        this.$albumArtUri = str3;
        this.$autoExit = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateCurrentCastRes lastResStr=" + this.$lastSentUriStrBeforeSend + " curResUri=" + this.$curResUriStr + " albumArtUri=" + this.$albumArtUri + " autoExit=" + this.$autoExit;
    }
}
