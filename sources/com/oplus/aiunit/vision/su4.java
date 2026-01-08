package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CopyFileHelper.kt */
/* loaded from: classes8.dex */
public final class su4 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<String> $paths;
    final /* synthetic */ int $progress;
    final /* synthetic */ Ref.IntRef $scanCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public su4(Ref.IntRef intRef, ArrayList<String> arrayList, int i) {
        super(0);
        this.$scanCount = intRef;
        this.$paths = arrayList;
        this.$progress = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("executeFilePathSync, scanFile, scanCount: ");
        sb.append(this.$scanCount.element);
        sb.append(" totalCount: ");
        u4c.b(this.$paths, sb, " progress: ");
        sb.append(this.$progress);
        return sb.toString();
    }
}
