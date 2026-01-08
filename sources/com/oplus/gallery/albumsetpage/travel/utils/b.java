package com.oplus.gallery.albumsetpage.travel.utils;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskFilesHelper.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ File $tempFile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(File file) {
        super(0);
        this.$tempFile = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveMapMaskBitmap, temp bitmap saved successfully to: " + this.$tempFile.getAbsolutePath();
    }
}
