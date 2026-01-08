package com.oplus.gallery.settingpage;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GallerySearchIndexablesProvider.kt */
/* loaded from: classes10.dex */
public final class d extends Lambda implements Function0<String> {
    final /* synthetic */ Context $englishContext;
    final /* synthetic */ int $resId;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i, Context context) {
        super(0);
        this.$resId = i;
        this.$englishContext = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getEnglishString resId:" + this.$resId + " error, englishContext:" + this.$englishContext;
    }
}
