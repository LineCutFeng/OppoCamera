package com.oplus.aiunit.vision;

import android.net.Uri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageExportViewModel.kt */
/* loaded from: classes8.dex */
public final class f94 extends Lambda implements Function0<String> {
    final /* synthetic */ long $mediaID;
    final /* synthetic */ Uri $result;
    final /* synthetic */ tt7 $saveFile;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f94(Uri uri, Uri uri2, long j, tt7 tt7) {
        super(0);
        this.$uri = uri;
        this.$result = uri2;
        this.$mediaID = j;
        this.$saveFile = tt7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[insertLocalMedia], uri=" + this.$uri + ", result:" + this.$result + ", mediaID=" + this.$mediaID + ", saveFile=" + this.$saveFile;
    }
}
