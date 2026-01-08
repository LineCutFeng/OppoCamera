package com.oplus.gallery.albumsetpage.selection.pictures.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumSetTabViewModel.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ SelectionAlbumSetTabViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(SelectionAlbumSetTabViewModel selectionAlbumSetTabViewModel) {
        super(0);
        this.this$0 = selectionAlbumSetTabViewModel;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onCreateVirtualModel: mode=" + this.this$0.U;
    }
}
