package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.ui.EditShortcutAlbumSetFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;

/* compiled from: EditShortcutAlbumSetFragment.kt */
/* loaded from: classes8.dex */
public final class h36 implements AlbumRecycleView.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditShortcutAlbumSetFragment f4898a;

    public h36(EditShortcutAlbumSetFragment editShortcutAlbumSetFragment) {
        this.f4898a = editShortcutAlbumSetFragment;
    }

    @Override // com.oplus.gallery.basebiz.widget.AlbumRecycleView.a
    public final void a(int i) {
        TemplateFragment.a aVar;
        EditShortcutAlbumSetFragment editShortcutAlbumSetFragment = this.f4898a;
        if (editShortcutAlbumSetFragment.e0 <= 0 && (aVar = editShortcutAlbumSetFragment.T) != null) {
            aVar.V(i);
        }
    }
}
