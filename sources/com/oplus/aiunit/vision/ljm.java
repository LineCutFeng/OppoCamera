package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.RelativeLayout;
import com.oplus.gallery.videoeditorpage.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class ljm extends Lambda implements Function0<RelativeLayout> {
    final /* synthetic */ View $rootView;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ljm(View view) {
        super(0);
        this.$rootView = view;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RelativeLayout invoke() {
        return (RelativeLayout) this.$rootView.findViewById(R$id.action_bar);
    }
}
