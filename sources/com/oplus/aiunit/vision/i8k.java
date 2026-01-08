package com.oplus.aiunit.vision;

import com.oplus.interconnect.share.sdk.data.Alignment;
import com.oplus.interconnect.share.sdk.data.LineType;
import com.oplus.interconnect.share.sdk.data.TextLine;
import com.oplus.interconnect.share.sdk.data.Thumbnail;
import com.oplus.interconnect.share.sdk.data.ThumbnailTemplate;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

/* compiled from: ShareMediaVideoInfo.kt */
/* loaded from: classes8.dex */
public final class i8k extends e8k {
    public final Integer c;
    public final Lazy d = LazyKt.lazy(h8k.INSTANCE);

    public i8k(Integer num) {
        super(0);
        this.c = num;
    }

    @Override // com.oplus.aiunit.vision.e8k
    public final List<TextLine> a() {
        int i;
        Thumbnail thumbnail = new Thumbnail(null, (String) this.d.getValue(), ThumbnailTemplate.THUMBNAIL_FULL_IMG);
        LineType lineType = LineType.TOP_LINE_TYPE;
        String[] strArr = exk.f3887a;
        Integer num = this.c;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        return CollectionsKt.listOf(new TextLine(lineType, exk.c((long) i), thumbnail, Alignment.LEFT));
    }
}
