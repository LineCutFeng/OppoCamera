package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseShortcutRVSection.kt */
/* loaded from: classes8.dex */
public final class zv1 extends Lambda implements Function0<String> {
    final /* synthetic */ tv1<ShortcutAlbumSetViewModel> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zv1(tv1<ShortcutAlbumSetViewModel> tv1) {
        super(0);
        this.this$0 = tv1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("removeAllItemDecorations, itemDecorationCount = ");
        COUIRecyclerView cOUIRecyclerView = this.this$0.d;
        sb.append(cOUIRecyclerView != null ? Integer.valueOf(cOUIRecyclerView.getItemDecorationCount()) : null);
        return sb.toString();
    }
}
