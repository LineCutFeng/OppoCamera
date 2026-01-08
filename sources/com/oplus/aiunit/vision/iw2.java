package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class iw2 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ int $mediaId;
    final /* synthetic */ int $photoStatus;
    final /* synthetic */ int $photoType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iw2(int i, int i2, int i3) {
        super(1);
        this.$mediaId = i;
        this.$photoStatus = i2;
        this.$photoType = i3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
        bundle.putInt(GalleryOpenProvider.COLUMN_MEDIA_ID, this.$mediaId);
        bundle.putInt("photo_state", this.$photoStatus);
        bundle.putInt("photo_type", this.$photoType);
    }
}
