package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxImageLoader.kt */
/* loaded from: classes8.dex */
public final class k24 extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k24(Throwable th, String str) {
        super(0);
        this.$it = th;
        this.$filePath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadFileImage] error, errorMessage: ");
        sb.append(this.$it.getMessage());
        sb.append(", filePath: ");
        return vdo.a(sb, this.$filePath, ", suggestion: Need to check if the file exists And Is the resource loading method correct");
    }
}
