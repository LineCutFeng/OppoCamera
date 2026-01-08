package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DeleteProtectProcessor.kt */
/* loaded from: classes10.dex */
public final class cd5 extends Lambda implements Function0<String> {
    final /* synthetic */ String $appName;
    final /* synthetic */ ArrayList<String> $originalPaths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cd5(String str, ArrayList<String> arrayList) {
        super(0);
        this.$appName = str;
        this.$originalPaths = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("insertRecycleBin: appName = ");
        xr4.c(que.b, this.$appName, sb, ", size = ");
        return z53.b(this.$originalPaths, sb);
    }
}
