package com.oplus.gallery.photo_page.viewmodel.dataloading;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class c0 extends Lambda implements Function0<String> {
    public static final c0 INSTANCE = new c0();

    public c0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[loadDataFromDataAbility] return invalid snapshot , cause data session is closed";
    }
}
