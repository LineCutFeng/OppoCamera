package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
/* loaded from: classes10.dex */
public final class z29 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.LongRef $duration;
    final /* synthetic */ List<GifSynthesisDataManager.b> $oliveThumbnailDataList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z29(Ref.LongRef longRef, List<GifSynthesisDataManager.b> list) {
        super(0);
        this.$duration = longRef;
        this.$oliveThumbnailDataList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("loadOliveThumbnailDataList, duration=");
        sb.append(this.$duration.element);
        sb.append(",frame size=");
        return dic.a(this.$oliveThumbnailDataList, sb);
    }
}
