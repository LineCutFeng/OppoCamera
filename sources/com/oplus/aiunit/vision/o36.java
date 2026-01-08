package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class o36 extends Lambda implements Function0<Unit> {
    final /* synthetic */ RecyclerView.ItemAnimator $oldItemAnimator;
    final /* synthetic */ EditShortcutAlbumSetFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment, RecyclerView.ItemAnimator itemAnimator) {
        super(0);
        this.this$0 = editShortcutAlbumSetFragment;
        this.$oldItemAnimator = itemAnimator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AlbumRecycleView albumRecycleView = this.this$0.f0;
        if (albumRecycleView != null) {
            albumRecycleView.setItemAnimator(this.$oldItemAnimator);
        }
    }
}
