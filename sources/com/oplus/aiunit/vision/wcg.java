package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class wcg extends Lambda implements Function0<y6f> {
    final /* synthetic */ v6f $photoBottomMenu;
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;
    final /* synthetic */ PhotoMenuSection this$0;

    /* compiled from: PhotoMenuSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cla<PhotoFragment, PhotoViewModel> cla) {
            super(1);
            this.$sectionPage = cla;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            PhotoMenuControlViewModel.v(this.$sectionPage.B0().L(), i, false, null, 6);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wcg(cla<PhotoFragment, PhotoViewModel> cla, v6f v6f, PhotoMenuSection photoMenuSection) {
        super(0);
        this.$sectionPage = cla;
        this.$photoBottomMenu = v6f;
        this.this$0 = photoMenuSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final y6f invoke() {
        return new y6f(this.$sectionPage, this.$photoBottomMenu, this.this$0.i0(), new a(this.$sectionPage), this.this$0.d);
    }
}
