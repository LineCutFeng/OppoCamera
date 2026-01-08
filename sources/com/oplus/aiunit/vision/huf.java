package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.coui.appcompat.progressbar.COUILottieLoadingView;
import com.oplus.aiunit.vision.ntf;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.section.photofunctional.PhotoFunctionalSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoFunctionalSection.kt */
/* loaded from: classes9.dex */
public final class huf extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ PhotoFunctionalSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public huf(PhotoFunctionalSection photoFunctionalSection, View view) {
        super(0);
        this.this$0 = photoFunctionalSection;
        this.$view = view;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(PhotoFunctionalSection photoFunctionalSection, View view, int i, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(photoFunctionalSection, "this$0");
        Intrinsics.checkNotNullParameter(view, "inflatedView");
        photoFunctionalSection.g = (COUILottieLoadingView) view.findViewById(R$id.func_photo_loading);
        photoFunctionalSection.h = new ntf.c(view, null, 56);
        photoFunctionalSection.D().T().o.observe(photoFunctionalSection, new PhotoFunctionalSection.h(new ytf(photoFunctionalSection)));
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.g == null) {
            Context context = this.$view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            new AsyncLayoutInflater(c95.i(context)).inflate(R$layout.photo_loading_tips, null, new s8n(this.this$0));
        }
    }
}
