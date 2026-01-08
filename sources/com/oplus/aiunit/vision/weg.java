package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.addphoto.adapter.PhotoMenuThumbAdapter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuThumbAdapter.kt */
/* loaded from: classes10.dex */
public final class weg extends Lambda implements Function0<Integer> {
    final /* synthetic */ PhotoMenuThumbAdapter this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public weg(PhotoMenuThumbAdapter photoMenuThumbAdapter) {
        super(0);
        this.this$0 = photoMenuThumbAdapter;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        PhotoMenuThumbAdapter photoMenuThumbAdapter = this.this$0;
        return Integer.valueOf(photoMenuThumbAdapter.c == 0 ? photoMenuThumbAdapter.b.size() : 50);
    }
}
