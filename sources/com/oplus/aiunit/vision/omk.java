package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.View;
import com.coloros.gallery3d.app.sidepane.ui.a;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.photoeditor.editingvvm.watermark.adapter.WatermarkTypeAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class omk implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8119a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ omk(int i, Object obj, Object obj2) {
        this.f8119a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f8119a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                a aVar = (a) obj2;
                AlbumViewData albumViewData = (AlbumViewData) obj;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(albumViewData, "$data");
                er4.a aVar2 = new er4.a(aVar.f4837a);
                aVar2.j(aVar2.c().getResources().getString(R$string.base_remove_from_side_navigation_the_album, albumViewData.getTitle()));
                aVar2.l(R$string.base_this_operation_not_delete_the_album);
                aVar2.o(aVar2.c().getString(R$string.base_side_pane_remove), new qmk(0, aVar, albumViewData));
                aVar2.f8573a.setNegativeButton(2132018804, (DialogInterface.OnClickListener) null);
                er4 k = aVar2.a();
                k.k();
                aVar.p = k;
                return;
            default:
                WatermarkTypeAdapter watermarkTypeAdapter = (WatermarkTypeAdapter) obj2;
                WatermarkTypeAdapter.WatermarkTypeViewHolder watermarkTypeViewHolder = (WatermarkTypeAdapter.WatermarkTypeViewHolder) obj;
                Intrinsics.checkNotNullParameter(watermarkTypeAdapter, "this$0");
                Intrinsics.checkNotNullParameter(watermarkTypeViewHolder, "$viewHolder");
                Intrinsics.checkNotNullParameter(view, "view");
                int id = view.getId();
                if (!watermarkTypeAdapter.A(id)) {
                    if (EditorLinearListView.D) {
                        sum.a("onClick, viewId: ", id, "WatermarkTypeAdapter", null);
                    }
                    watermarkTypeAdapter.b = id;
                    watermarkTypeAdapter.I(watermarkTypeViewHolder.getLayoutPosition(), view.getId(), view);
                    return;
                }
                return;
        }
    }
}
