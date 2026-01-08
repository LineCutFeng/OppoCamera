package com.oplus.aiunit.vision;

import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PoiUpdateJob.kt */
/* loaded from: classes8.dex */
public final class ygh extends Lambda implements Function0<String> {
    final /* synthetic */ List<File> $files;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends java.io.File> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ygh(List<? extends File> list) {
        super(0);
        this.$files = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$files, new StringBuilder("loadPoiFile, poiFilesSize: "));
    }
}
