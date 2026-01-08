package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import com.oplus.gallery.explorepage.memories.MemoriesAlbumSetFragment;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ftc implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4274a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ftc(int i, Object obj, Object obj2) {
        this.f4274a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f4274a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MemoriesAlbumSetFragment memoriesAlbumSetFragment = (MemoriesAlbumSetFragment) obj2;
                MenuItem menuItem = (MenuItem) obj;
                int i2 = MemoriesAlbumSetFragment.L0;
                Intrinsics.checkNotNullParameter(memoriesAlbumSetFragment, "this$0");
                Intrinsics.checkNotNullParameter(menuItem, "$menuItem");
                bc3.a();
                memoriesAlbumSetFragment.onOptionsItemSelected(menuItem);
                return;
            default:
                StickerItem stickerItem = (StickerItem) obj2;
                StickerAdapter stickerAdapter = (StickerAdapter) obj;
                int i3 = StickerAdapter.StickerViewHolder.e;
                Intrinsics.checkNotNullParameter(stickerItem, "$stickerItem");
                Intrinsics.checkNotNullParameter(stickerAdapter, "this$0");
                if (!e8k.g()) {
                    if (TextUtils.equals(stickerItem.getName(), "sticker-enter-custom") || !stickerAdapter.h) {
                        stickerAdapter.c.W(stickerItem, MeicamStickerEffect.JSON_TYPE_NAME, null);
                        return;
                    } else {
                        stickerAdapter.c.M(stickerAdapter.i, false);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
