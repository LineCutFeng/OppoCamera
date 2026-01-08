package com.oplus.gallery.photo_page.viewmodel.pagemanagement;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageManagementViewModel.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<String> {
    public static final g INSTANCE = new g();

    public g() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isCurrentDisplaySupportForRefreshRateRequest] hardwareAbility#Screen is null? false will be returned.";
    }
}
