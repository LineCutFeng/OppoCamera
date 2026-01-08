package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxImageLoader.kt */
/* loaded from: classes8.dex */
public final class i24 extends Lambda implements Function0<String> {
    final /* synthetic */ String $assetPath;
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i24(Throwable th, String str) {
        super(0);
        this.$it = th;
        this.$assetPath = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[loadAssetImage] error, errorMessage: ");
        sb.append(this.$it.getMessage());
        sb.append(", assetPath: ");
        return vdo.a(sb, this.$assetPath, ", suggestion: Need to check if the file exists And Is the resource loading method correct");
    }
}
