package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class i extends Lambda implements Function0<String> {
    public static final i INSTANCE = new i();

    public i() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyRefreshRateRequest] window is null! Refresh set failed.";
    }
}
