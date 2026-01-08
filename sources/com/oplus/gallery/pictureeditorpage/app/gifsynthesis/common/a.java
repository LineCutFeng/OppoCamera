package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GifSynthesisDataManager.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ GifSynthesisDataManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(GifSynthesisDataManager gifSynthesisDataManager) {
        super(0);
        this.this$0 = gifSynthesisDataManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initializeFromIntent, jumpType = " + this.this$0.f.f15273a + ", imageUri = " + this.this$0.b + ", invalidImageCount = " + this.this$0.e;
    }
}
