package com.oplus.gallery.photopager;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPager.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<String> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onCreateViewHolder] Empty holder, no PhotoSlot specified";
    }
}
