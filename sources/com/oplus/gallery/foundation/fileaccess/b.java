package com.oplus.gallery.foundation.fileaccess;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryFileProvider.kt */
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<String> {
    public static final b INSTANCE = new b();

    public b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFileProviderUri] file not exists!";
    }
}
