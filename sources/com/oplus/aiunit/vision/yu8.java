package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class yu8 extends Lambda implements Function2<String, String, Boolean> {
    final /* synthetic */ String $formatedPlate;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yu8(String str) {
        super(2);
        this.$formatedPlate = str;
    }

    public final Boolean invoke(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "ocrContent");
        Intrinsics.checkNotNullParameter(str2, "captionContent");
        return Boolean.valueOf(!(StringsKt__StringsKt.contains(StringsKt__StringsJVMKt.replace$default(str2, "·", "", false, 4, (Object) null), (CharSequence) this.$formatedPlate, true) | StringsKt__StringsKt.contains(StringsKt__StringsJVMKt.replace$default(str, "·", "", false, 4, (Object) null), (CharSequence) this.$formatedPlate, true)));
    }
}
