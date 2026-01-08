package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class egd extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ xfd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public egd(xfd xfd) {
        super(1);
        this.this$0 = xfd;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        MyAlbumSetViewModel myAlbumSetViewModel = this.this$0.m;
        if (myAlbumSetViewModel != null) {
            myAlbumSetViewModel.isActive = z;
        }
    }
}
