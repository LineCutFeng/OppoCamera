package com.oplus.aiunit.vision;

import com.coloros.gallery3d.app.tab.TabFragment;
import com.coloros.gallery3d.app.tab.TabFragmentAdapter;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TabFragment.kt */
/* loaded from: classes5.dex */
public final class nql extends Lambda implements Function0<Unit> {
    final /* synthetic */ TabFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nql(TabFragment tabFragment) {
        super(0);
        this.this$0 = tabFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TabFragmentAdapter tabFragmentAdapter = this.this$0.h0;
        nda nda = null;
        if (tabFragmentAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentAdapter");
            tabFragmentAdapter = null;
        }
        TemplateFragment z = tabFragmentAdapter.z(0);
        if (z instanceof nda) {
            nda = (nda) z;
        }
        if (nda != null) {
            nda.L1(R$id.picked_exit_button_wrapper_view);
        }
    }
}
