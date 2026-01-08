package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class g2b extends Lambda implements Function0<String> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ b65 $it;
    final /* synthetic */ String $mediaItemPath;
    final /* synthetic */ String $mediaSetPath;
    final /* synthetic */ int $rotation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g2b(b65 b65, int i, String str, String str2, String str3) {
        super(0);
        this.$it = b65;
        this.$rotation = i;
        this.$filePath = str;
        this.$mediaItemPath = str2;
        this.$mediaSetPath = str3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("collectDataSource, uri=");
        que que = que.b;
        sb.append(que.a(this.$it.f2226a.toString()));
        sb.append(", rotation:");
        sb.append(this.$rotation);
        sb.append(", filePath=");
        xr4.c(que, this.$filePath, sb, ", itemPath=");
        sb.append(this.$mediaItemPath);
        sb.append(", setPath=");
        sb.append(this.$mediaSetPath);
        return sb.toString();
    }
}
