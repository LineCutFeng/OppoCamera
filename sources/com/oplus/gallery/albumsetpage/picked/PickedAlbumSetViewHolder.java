package com.oplus.gallery.albumsetpage.picked;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.basebiz.widget.SlotView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedAlbumSetViewDataBinding.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/picked/PickedAlbumSetViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPickedAlbumSetViewDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedAlbumSetViewDataBinding.kt\ncom/oplus/gallery/albumsetpage/picked/PickedAlbumSetViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,128:1\n1#2:129\n*E\n"})
/* loaded from: classes8.dex */
public final class PickedAlbumSetViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final TextView f13381a;
    public final SlotView b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PickedAlbumSetViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        View findViewById = view.findViewById(R$id.text_album_set_name);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.f13381a = (TextView) findViewById;
        View findViewById2 = view.findViewById(R$id.image_album_set_cover);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.b = (SlotView) findViewById2;
    }
}
