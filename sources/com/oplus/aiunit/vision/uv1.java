package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class uv1 extends Lambda implements Function2<Integer, Integer, Unit> {
    final /* synthetic */ tv1<ShortcutAlbumSetViewModel> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(tv1<ShortcutAlbumSetViewModel> tv1) {
        super(2);
        this.this$0 = tv1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2) {
        ShortcutAlbumSetViewModel shortcutAlbumSetViewModel = this.this$0.f;
        if (shortcutAlbumSetViewModel != null) {
            shortcutAlbumSetViewModel.setVisibleRange(i, i2);
        }
    }
}
