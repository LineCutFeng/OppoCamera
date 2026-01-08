package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.cache.IContent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaCache.kt */
/* loaded from: classes9.dex */
public final class eic extends Lambda implements Function0<String> {
    final /* synthetic */ IContent $content;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eic(IContent iContent) {
        super(0);
        this.$content = iContent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "putContent, " + this.$content + " is not the specified type：TextureContent|BitmapContent...";
    }
}
