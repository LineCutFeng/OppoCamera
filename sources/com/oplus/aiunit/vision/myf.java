package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.liftandshift.PhotoLnSSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class myf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isDetailsSlidingUp;
    final /* synthetic */ boolean $isInDetailsMode;
    final /* synthetic */ boolean $isOliveLongPressHandling;
    final /* synthetic */ boolean $isScrollStateIdle;
    final /* synthetic */ PhotoLnSSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public myf(PhotoLnSSection photoLnSSection, boolean z, boolean z2, boolean z3, boolean z4) {
        super(0);
        this.this$0 = photoLnSSection;
        this.$isScrollStateIdle = z;
        this.$isOliveLongPressHandling = z2;
        this.$isDetailsSlidingUp = z3;
        this.$isInDetailsMode = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onLnSViewDataChanged] viewDataId changed or imageBound isEmpty or isPhotoSlotScaled=");
        PhotoLnSSection photoLnSSection = this.this$0;
        int i = PhotoLnSSection.F;
        sb.append(photoLnSSection.f0().c);
        sb.append(" isScrollStateIdle=");
        sb.append(this.$isScrollStateIdle);
        sb.append(" isOliveLongPressHandling=");
        sb.append(this.$isOliveLongPressHandling);
        sb.append(" isDetailsSlidingUp=");
        sb.append(this.$isDetailsSlidingUp);
        sb.append(" isInDetailsMode=");
        sb.append(this.$isInDetailsMode);
        return sb.toString();
    }
}
