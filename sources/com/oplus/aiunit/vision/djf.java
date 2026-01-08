package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import com.oplus.gallery.basebiz.transition.TransitionAnimStrategy;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$transitionManager$2\n+ 2 PhotoFragment.kt\ncom/oplus/gallery/photo_page/ui/PhotoFragment\n*L\n1#1,3052:1\n127#2:3053\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$transitionManager$2\n*L\n374#1:3053\n*E\n"})
/* loaded from: classes9.dex */
public final class djf extends Lambda implements Function0<PhotoPageTransitionManager> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;
    final /* synthetic */ PhotoContainerSection this$0;

    /* compiled from: PhotoContainerSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ TransitionAnimStrategy $animStrategy;
        final /* synthetic */ boolean $isFromOther;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TransitionAnimStrategy transitionAnimStrategy, boolean z) {
            super(0);
            this.$animStrategy = transitionAnimStrategy;
            this.$isFromOther = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[transitionManager] animationStrategy = " + this.$animStrategy.name() + " isFromOther = " + this.$isFromOther;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public djf(cla<PhotoFragment, PhotoViewModel> cla, PhotoContainerSection photoContainerSection) {
        super(0);
        this.$sectionPage = cla;
        this.this$0 = photoContainerSection;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        if (r0.c == true) goto L_0x001d;
     */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager invoke() {
        /*
            r10 = this;
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r0 = r10.$sectionPage
            java.lang.Object r0 = r0.B0()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r0
            com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel r0 = r0.J()
            androidx.lifecycle.MutableLiveData<com.oplus.gallery.basebiz.transition.InvokeFrom> r0 = r0.e
            java.lang.Object r0 = r0.getValue()
            com.oplus.gallery.basebiz.transition.InvokeFrom r0 = (com.oplus.gallery.basebiz.transition.InvokeFrom) r0
            if (r0 == 0) goto L_0x001c
            boolean r0 = r0.c
            r1 = 1
            if (r0 != r1) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r1 = 0
        L_0x001d:
            kotlin.Lazy r0 = com.oplus.aiunit.vision.dvm.f3441a
            if (r1 == 0) goto L_0x0024
            com.oplus.gallery.basebiz.transition.TransitionAnimStrategy r0 = com.oplus.gallery.basebiz.transition.TransitionAnimStrategy.NORMAL
            goto L_0x0037
        L_0x0024:
            kotlin.Lazy r0 = com.oplus.aiunit.vision.dvm.f3441a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x0035
            com.oplus.gallery.basebiz.transition.TransitionAnimStrategy r0 = com.oplus.gallery.basebiz.transition.TransitionAnimStrategy.RENDER
            goto L_0x0037
        L_0x0035:
            com.oplus.gallery.basebiz.transition.TransitionAnimStrategy r0 = com.oplus.gallery.basebiz.transition.TransitionAnimStrategy.NORMAL
        L_0x0037:
            com.oplus.aiunit.vision.djf$a r2 = new com.oplus.aiunit.vision.djf$a
            r2.<init>(r0, r1)
            java.lang.String r1 = "PhotoContainerSection"
            r3 = 3
            com.oplus.aiunit.vision.kg8.x(r1, r3, r2)
            com.oplus.aiunit.vision.evh r6 = new com.oplus.aiunit.vision.evh
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r1 = r10.this$0
            com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView r1 = r1.g
            java.lang.String r2 = "transitionView"
            r3 = 0
            if (r1 != 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r3
        L_0x0052:
            r6.<init>(r1, r0)
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r1 = r10.$sectionPage
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r4 = r10.this$0
            java.lang.Object r1 = r1.w1()
            com.oplus.gallery.photo_page.ui.PhotoFragment r1 = (com.oplus.gallery.photo_page.ui.PhotoFragment) r1
            com.oplus.gallery.foundation.arch.sectionpage.SectionSetManager r1 = r1.getSections()
            java.lang.Class<com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR> r5 = com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR.class
            com.oplus.aiunit.vision.zka r1 = r1.a(r5)
            if (r1 == 0) goto L_0x0084
            com.oplus.aiunit.vision.je2 r1 = new com.oplus.aiunit.vision.je2
            com.oplus.gallery.basebiz.transition.widget.PhotoClipBoundTransitionView r5 = r4.g
            if (r5 != 0) goto L_0x0075
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r5 = r3
        L_0x0075:
            java.lang.Object r2 = r4.D()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = (com.oplus.gallery.photo_page.viewmodel.PhotoViewModel) r2
            r1.<init>(r5, r2, r4)
            com.oplus.aiunit.vision.mc3 r1 = r1.e()
            r6.o = r1
        L_0x0084:
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r1 = r10.$sectionPage
            java.lang.Object r1 = r1.w1()
            r5 = r1
            androidx.fragment.app.Fragment r5 = (androidx.fragment.app.Fragment) r5
            com.oplus.aiunit.vision.pj1 r7 = new com.oplus.aiunit.vision.pj1
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r1 = r10.this$0
            android.view.View r1 = r1.e
            if (r1 != 0) goto L_0x009b
            java.lang.String r1 = "pageContainer"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            goto L_0x009c
        L_0x009b:
            r3 = r1
        L_0x009c:
            r7.<init>(r3, r0)
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r0 = r10.this$0
            com.oplus.aiunit.vision.rhf r8 = r0.x
            com.oplus.aiunit.vision.plg r9 = new com.oplus.aiunit.vision.plg
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r0 = r10.$sectionPage
            r9.<init>(r0)
            com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection r10 = r10.this$0
            com.oplus.aiunit.vision.rhf r10 = r10.x
            java.lang.String r0 = "onGetConstraintRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r9.l = r10
            java.lang.String r10 = "previewTransition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r10)
            r9.m = r6
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager r10 = new com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.djf.invoke():com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager");
    }
}
