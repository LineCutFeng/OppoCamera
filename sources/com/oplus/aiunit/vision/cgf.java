package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class cgf extends Lambda implements Function0<Boolean> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $enable;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$enable = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[couldEnableRenderSpringAnim] enable state is " + this.$enable;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cgf(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        InvokeFrom value = this.$sectionPage.B0().J().e.getValue();
        boolean z = true;
        boolean z2 = value != null && value.c;
        Lazy lazy = dvm.f3441a;
        if (z2 || !bq4.e("is_support_render_spring_anim", false, 6)) {
            z = false;
        }
        kg8.c("PhotoContainerSection", 3, new a(z));
        return Boolean.valueOf(z);
    }
}
