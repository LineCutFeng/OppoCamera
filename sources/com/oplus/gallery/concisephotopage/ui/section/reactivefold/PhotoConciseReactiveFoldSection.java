package com.oplus.gallery.concisephotopage.ui.section.reactivefold;

import android.view.View;
import com.oplus.aiunit.vision.aoj;
import com.oplus.aiunit.vision.iff;
import com.oplus.gallery.photo_page.ui.AbstractPhotoSection;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoConciseReactiveFoldSection.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/reactivefold/PhotoConciseReactiveFoldSection;", "Lcom/oplus/gallery/photo_page/ui/AbstractPhotoSection;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoConciseReactiveFoldSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoConciseReactiveFoldSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/reactivefold/PhotoConciseReactiveFoldSection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n1#2:130\n1855#3,2:131\n*S KotlinDebug\n*F\n+ 1 PhotoConciseReactiveFoldSection.kt\ncom/oplus/gallery/concisephotopage/ui/section/reactivefold/PhotoConciseReactiveFoldSection\n*L\n114#1:131,2\n*E\n"})
/* loaded from: classes8.dex */
public final class PhotoConciseReactiveFoldSection extends AbstractPhotoSection {
    public final PhotoReactiveFoldViewModel d = D().W();
    public final iff e = new iff(this);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoConciseReactiveFoldSection(aoj aoj) {
        super(aoj);
        Intrinsics.checkNotNullParameter(aoj, "sectionPage");
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void I() {
        this.d.d.removeObserver(this.e);
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.AbsSection
    public final void S(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d.d.observe(this, this.e);
    }
}
