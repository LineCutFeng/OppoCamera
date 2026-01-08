package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoContainerSection.kt */
@SourceDebugExtension({"SMAP\nPhotoContainerSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$updateBottomBlurViewLayout$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,3052:1\n1#2:3053\n368#3:3054\n*S KotlinDebug\n*F\n+ 1 PhotoContainerSection.kt\ncom/oplus/gallery/photo_page/ui/section/pagecontainer/PhotoContainerSection$updateBottomBlurViewLayout$1\n*L\n1082#1:3054\n*E\n"})
/* loaded from: classes9.dex */
public final class hjf extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hjf(PhotoContainerSection photoContainerSection) {
        super(0);
        this.this$0 = photoContainerSection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        if (PhotoContainerSection.c0(this.this$0).S().c0.getValue().booleanValue()) {
            q.c(PhotoContainerSection.c0(this.this$0).S());
        }
        Integer value = PhotoContainerSection.c0(this.this$0).L().S.getValue();
        if (value == null) {
            value = 0;
        }
        value.intValue();
        PhotoMenuSection s0 = this.this$0.s0();
        if (s0 != null) {
            s0.f0();
        }
        this.this$0.getClass();
        if (PhotoContainerSection.c0(this.this$0).S().a0.getValue() == null) {
            return null;
        }
        this.this$0.getClass();
        return null;
    }
}
