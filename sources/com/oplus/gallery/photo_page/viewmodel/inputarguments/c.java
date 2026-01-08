package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function0<String> {
    final /* synthetic */ PhotoInputArgumentsViewModel.DataSource $dataSource;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(PhotoInputArgumentsViewModel.DataSource dataSource) {
        super(0);
        this.$dataSource = dataSource;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] dataSource=" + this.$dataSource;
    }
}
