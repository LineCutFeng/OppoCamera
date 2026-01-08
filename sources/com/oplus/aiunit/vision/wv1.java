package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class wv1 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ tv1<ShortcutAlbumSetViewModel> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wv1(tv1<ShortcutAlbumSetViewModel> tv1) {
        super(1);
        this.this$0 = tv1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        this.this$0.j.setValue(num);
    }
}
