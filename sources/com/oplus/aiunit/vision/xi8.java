package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.pictureeditorpage.GalleryActionTransitActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryActionTransitActivity.kt */
/* loaded from: classes10.dex */
public final class xi8 extends Lambda implements Function1<Intent, Unit> {
    final /* synthetic */ GalleryActionTransitActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xi8(GalleryActionTransitActivity galleryActionTransitActivity) {
        super(1);
        this.this$0 = galleryActionTransitActivity;
    }

    public final void invoke(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        intent.setDataAndType(this.this$0.getIntent().getData(), this.this$0.getIntent().getType());
        intent.setFlags(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
        invoke(intent);
        return Unit.INSTANCE;
    }
}
