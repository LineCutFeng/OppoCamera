package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class tdg extends Lambda implements Function0<seg> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;
    final /* synthetic */ PhotoMenuSection this$0;

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ PhotoMenuSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoMenuSection photoMenuSection) {
            super(0);
            this.this$0 = photoMenuSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            e value = this.this$0.D().S().z.getValue();
            boolean z = false;
            boolean z2 = value != null ? value.f14636a : false;
            Boolean value2 = this.this$0.D().L().w.getValue();
            if (value2 == null) {
                value2 = Boolean.FALSE;
            }
            boolean booleanValue = value2.booleanValue();
            if (z2 && !booleanValue) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tdg(cla<PhotoFragment, PhotoViewModel> cla, PhotoMenuSection photoMenuSection) {
        super(0);
        this.$sectionPage = cla;
        this.this$0 = photoMenuSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final seg invoke() {
        Context requireContext = this.$sectionPage.w1().requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return new seg(requireContext, new a(this.this$0));
    }
}
