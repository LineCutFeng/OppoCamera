package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.oplus.gallery.explorepage.R$id;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: ExplorerItemDataBinding.kt */
/* loaded from: classes8.dex */
public final class of7 implements b8a<View, ac0> {
    @Override // com.oplus.aiunit.vision.b8a
    public final void a(View view, Object obj) {
        ac0 ac0 = (ac0) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ac0, "data");
        TextView textView = (TextView) view.findViewById(R$id.main_explorer_album_set_item_title_text);
        TextView textView2 = (TextView) view.findViewById(R$id.main_explorer_album_set_item_sub_title_text);
        ((ImageView) view.findViewById(R$id.main_explorer_album_set_item_image)).setImageDrawable(ac0.f1857a);
        textView.setText(ac0.b);
        textView2.setText(ac0.c);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new msl(textView, ac0.d, textView2, true, false, false, view, null), 3, null);
    }
}
