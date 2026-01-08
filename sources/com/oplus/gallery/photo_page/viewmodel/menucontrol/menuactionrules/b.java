package com.oplus.gallery.photo_page.viewmodel.menucontrol.menuactionrules;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuShareActionRule.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    public static final b INSTANCE = new b();

    public b() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[SafeShareCallback:handle] Fragment Has been recycled by GC, weak reference returned.";
    }
}
