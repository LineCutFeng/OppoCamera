package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class rh7 extends Lambda implements Function0<String> {
    final /* synthetic */ cq1 $imageInfo;
    final /* synthetic */ Ref.ObjectRef<String> $newFilePath;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rh7(Ref.ObjectRef<String> objectRef, cq1 cq1) {
        super(0);
        this.$newFilePath = objectRef;
        this.$imageInfo = cq1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<copySelectFiles> performCopyPic failed, newFilePath=");
        que que = que.b;
        xr4.c(que, this.$newFilePath.element, sb, " imageInfo.mFilePath=");
        sb.append(que.a(this.$imageInfo.f));
        sb.append(".return!");
        return sb.toString();
    }
}
