package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.editingvvm.sticker.adapter.StickerAdapter;
import com.oplus.gallery.photoeditor.editingvvm.sticker.data.StickerItem;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class i1l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5322a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i1l(int i, Object obj, Object obj2) {
        this.f5322a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f5322a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                k1l k1l = (k1l) obj2;
                fue fue = (fue) obj;
                Intrinsics.checkNotNullParameter(k1l, "this$0");
                Intrinsics.checkNotNullParameter(fue, "$path");
                if (e8k.g()) {
                    kg8.c("SortPreviewViewDataBinding", 3, j1l.INSTANCE);
                    return;
                }
                ovi ovi = k1l.c;
                if (ovi != null) {
                    ovi.d(fue);
                    return;
                }
                return;
            case 1:
                kg4 kg4 = (kg4) obj2;
                cg4 cg4 = (cg4) obj;
                Intrinsics.checkNotNullParameter(kg4, "this$0");
                Intrinsics.checkNotNullParameter(cg4, "$data");
                kg4.b.invoke(cg4);
                return;
            default:
                StickerAdapter stickerAdapter = (StickerAdapter) obj2;
                StickerItem stickerItem = (StickerItem) obj;
                int i2 = StickerAdapter.StickerViewHolder.e;
                Intrinsics.checkNotNullParameter(stickerAdapter, "this$0");
                Intrinsics.checkNotNullParameter(stickerItem, "$stickerItem");
                stickerAdapter.c.W(stickerItem, "delete_sticker", null);
                return;
        }
    }
}
