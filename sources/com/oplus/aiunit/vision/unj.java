package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SectionSeekBarTextLayout.kt */
/* loaded from: classes11.dex */
public final class unj extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<String> $tempTextList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public unj(ArrayList<String> arrayList) {
        super(0);
        this.$tempTextList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$tempTextList, new StringBuilder("[updateTexts] textListSize: "));
    }
}
