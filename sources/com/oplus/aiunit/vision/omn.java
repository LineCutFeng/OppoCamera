package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.PageType;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.ViewPagerAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ViewPagerAdapter.kt */
/* loaded from: classes11.dex */
public final class omn extends Lambda implements Function2<PageType, mv1, Unit> {
    final /* synthetic */ AppUiResponder.b $uiConfig;
    final /* synthetic */ ViewPagerAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public omn(ViewPagerAdapter viewPagerAdapter, AppUiResponder.b bVar) {
        super(2);
        this.this$0 = viewPagerAdapter;
        this.$uiConfig = bVar;
    }

    public final void invoke(PageType pageType, mv1 mv1) {
        View findViewById;
        Intrinsics.checkNotNullParameter(pageType, "t");
        Intrinsics.checkNotNullParameter(mv1, "u");
        ViewGroup viewGroup = mv1.b;
        if (!(viewGroup == null || (findViewById = viewGroup.findViewById(R$id.text_effects_linearlayout_container)) == null)) {
            this.this$0.B(findViewById);
        }
        mv1.a(this.$uiConfig);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(PageType pageType, mv1 mv1) {
        invoke(pageType, mv1);
        return Unit.INSTANCE;
    }
}
