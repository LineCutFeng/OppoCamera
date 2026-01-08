package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.widget.SlotView;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: PersonPetAlbumSetViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class sze extends lm0 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sze(Context context, ina ina, Function0<Boolean> function0, Function0<Boolean> function02) {
        super(context, false, ina, function0, function02, 0, 32);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "isMaskVisibleGet");
        Intrinsics.checkNotNullParameter(function02, "checkboxAnimEnableGet");
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: B */
    public final void e(BaseListViewHolder<AlbumViewData> baseListViewHolder, int i, AlbumViewData albumViewData) {
        boolean z;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        super.e(baseListViewHolder, i, albumViewData);
        View i2 = i();
        TextView textView = this.m;
        TextView textView2 = this.n;
        boolean b = rmn.b(h());
        SlotView slotView = this.l;
        if (slotView != null) {
            z = slotView.isChecked();
        } else {
            z = false;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msl(textView, true, textView2, true, z, b, i2, null), 3, null);
    }

    @Override // com.oplus.aiunit.vision.lm0, com.oplus.aiunit.vision.bob
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.album_item_person_pet, viewGroup, false);
        this.l = (SlotView) inflate.findViewById(R$id.base_album_set_item);
        this.m = (TextView) inflate.findViewById(R$id.albumset_title);
        this.n = (TextView) inflate.findViewById(R$id.albumset_detail);
        t(null);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(this.l, 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.lm0
    /* renamed from: v */
    public final bob<AlbumViewData> c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new sze(context, this.f, this.h, this.i);
    }
}
