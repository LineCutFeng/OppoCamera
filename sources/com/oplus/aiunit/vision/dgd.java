package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MyAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: MyAlbumsViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class dgd extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ xfd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dgd(xfd xfd) {
        super(2);
        this.this$0 = xfd;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        xfd xfd = this.this$0;
        xfd.k = i;
        xfd.l = i2;
        MyAlbumSetViewModel myAlbumSetViewModel = xfd.m;
        if (myAlbumSetViewModel != null) {
            myAlbumSetViewModel.setVisibleRange(i, i2);
        }
    }
}
