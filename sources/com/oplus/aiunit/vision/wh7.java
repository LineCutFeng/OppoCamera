package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.as7;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class wh7 extends Lambda implements Function0<String> {
    final /* synthetic */ String[] $copyFilePaths;
    final /* synthetic */ long $favoriteCount;
    final /* synthetic */ List<as7.a> $favoriteEntries;
    final /* synthetic */ Integer $successSyncCount;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.as7$a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wh7(Integer num, String[] strArr, long j, List<? extends as7.a> list) {
        super(0);
        this.$successSyncCount = num;
        this.$copyFilePaths = strArr;
        this.$favoriteCount = j;
        this.$favoriteEntries = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateGalleryDb], successSyncCount: " + this.$successSyncCount + " - copyFilesPaths.size: " + this.$copyFilePaths.length + "; favoriteCount: " + this.$favoriteCount + " - favoriteEntries.size: " + ((long) this.$favoriteEntries.size());
    }
}
