package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.a;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class i5g extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Map<Integer, a> $resultSet;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i5g(qlc qlc, PhotoMenuControlViewModel photoMenuControlViewModel, Map<Integer, a> map) {
        super(0);
        this.$mediaItem = qlc;
        this.this$0 = photoMenuControlViewModel;
        this.$resultSet = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!vlc.v(this.$mediaItem)) {
            a h = PhotoMenuControlViewModel.h(this.this$0, R$id.action_recycle);
            this.$resultSet.put(Integer.valueOf(h.f14621a), h);
        }
    }
}
