package com.oplus.gallery.albumsetpage.travel.utils;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskFilesHelper.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $created;
    final /* synthetic */ File $parentDir;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z, File file) {
        super(0);
        this.$created = z;
        this.$parentDir = file;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "saveMapMaskBitmap, created directory: " + this.$created + ", path: " + this.$parentDir.getAbsolutePath();
    }
}
