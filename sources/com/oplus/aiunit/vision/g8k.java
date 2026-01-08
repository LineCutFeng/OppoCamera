package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.interconnect.share.sdk.data.Alignment;
import com.oplus.interconnect.share.sdk.data.LineType;
import com.oplus.interconnect.share.sdk.data.TextLine;
import com.oplus.interconnect.share.sdk.data.Thumbnail;
import com.oplus.interconnect.share.sdk.data.ThumbnailTemplate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareMediaOliveInfo.kt */
/* loaded from: classes8.dex */
public final class g8k extends e8k {
    public final Lazy c = LazyKt.lazy(f8k.INSTANCE);

    public g8k() {
        super(0);
    }

    @Override // com.oplus.aiunit.vision.e8k
    public final List<TextLine> a() {
        Context context = null;
        Thumbnail thumbnail = new Thumbnail(null, (String) this.c.getValue(), ThumbnailTemplate.THUMBNAIL_FULL_IMG);
        LineType lineType = LineType.TOP_LINE_TYPE;
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return CollectionsKt.listOf(new TextLine(lineType, context.getString(R$string.base_olive_title), thumbnail, Alignment.LEFT));
    }
}
