package com.oplus.gallery.albumsetpage.allalbum.ui;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MainTabAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    public static final c INSTANCE = new c();

    public c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "showMenuIfNeed: activity is null || finishing || destroyed";
    }
}
