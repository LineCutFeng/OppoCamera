package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestoreTask.kt */
/* loaded from: classes9.dex */
public final class gzi extends Lambda implements Function0<String> {
    final /* synthetic */ List<tt7> $appFileList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.tt7> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gzi(List<? extends tt7> list) {
        super(0);
        this.$appFileList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$appFileList, new StringBuilder("restoreBaseFile, appFileList="));
    }
}
