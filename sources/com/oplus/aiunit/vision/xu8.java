package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class xu8 extends Lambda implements Function2<String, String, Boolean> {
    final /* synthetic */ String $personName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xu8(String str) {
        super(2);
        this.$personName = str;
    }

    public final Boolean invoke(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "ocrContent");
        Intrinsics.checkNotNullParameter(str2, "captionContent");
        return Boolean.valueOf(!(StringsKt__StringsKt.contains(str2, (CharSequence) this.$personName, true) | StringsKt__StringsKt.contains(str, (CharSequence) this.$personName, true)));
    }
}
