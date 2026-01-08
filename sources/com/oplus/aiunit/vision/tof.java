package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class tof extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $canSkipIfBothInvisible;
    final /* synthetic */ boolean $canSkipIfBothVisible;
    final /* synthetic */ String $id;
    final /* synthetic */ boolean $isShowingSameTag;
    final /* synthetic */ boolean $shouldDelayInvisible;
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tof(boolean z, boolean z2, String str, PhotoDetailsInfoSection photoDetailsInfoSection, boolean z3, boolean z4) {
        super(0);
        this.$shouldDelayInvisible = z;
        this.$isShowingSameTag = z2;
        this.$id = str;
        this.this$0 = photoDetailsInfoSection;
        this.$canSkipIfBothVisible = z3;
        this.$canSkipIfBothInvisible = z4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldSkipPhotoTagReplace] shouldDelayInvisible: " + this.$shouldDelayInvisible + ", isShowingSameTag: " + this.$isShowingSameTag + ", id: " + this.$id + ", idToRemoveTag: " + this.this$0.p + ", canSkipIfBothVisible: " + this.$canSkipIfBothVisible + ", canSkipIfBothInvisible: " + this.$canSkipIfBothInvisible;
    }
}
