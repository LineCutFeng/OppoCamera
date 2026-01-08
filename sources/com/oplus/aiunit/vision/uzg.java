package com.oplus.aiunit.vision;

import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoThumbLineSection.kt */
/* loaded from: classes9.dex */
public final class uzg extends Lambda implements Function1<ViewPager.g, Unit> {
    final /* synthetic */ PhotoThumbLineSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uzg(PhotoThumbLineSection photoThumbLineSection) {
        super(1);
        this.this$0 = photoThumbLineSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ViewPager.g gVar) {
        invoke(gVar);
        return Unit.INSTANCE;
    }

    public final void invoke(ViewPager.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, Constants.METHOD_CALLBACK);
        PhotoPagerSection g0 = this.this$0.g0();
        if (g0 != null) {
            g0.D0(gVar);
        }
    }
}
