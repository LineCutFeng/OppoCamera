package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.explorepage.R$id;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ExplorerTabFragment.kt */
/* loaded from: classes8.dex */
public final class bg7 extends Lambda implements Function1<ViewGroup, View> {
    public static final bg7 INSTANCE = new bg7();

    public bg7() {
        super(1);
    }

    public final View invoke(ViewGroup viewGroup) {
        View inflate = z63.a(viewGroup, "it").inflate(R$layout.main_explorer_album_set_item, viewGroup, false);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(inflate.findViewById(R$id.main_explorer_album_set_item_image), 0));
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
