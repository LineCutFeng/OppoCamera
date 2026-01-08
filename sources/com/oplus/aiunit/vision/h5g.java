package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class h5g extends Lambda implements Function0<Unit> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> $resultSet;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> $resultSet;
        final /* synthetic */ PhotoMenuControlViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoMenuControlViewModel photoMenuControlViewModel, Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> map) {
            super(0);
            this.this$0 = photoMenuControlViewModel;
            this.$resultSet = map;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            com.oplus.gallery.photo_page.viewmodel.menucontrol.a h = PhotoMenuControlViewModel.h(this.this$0, R$id.action_cshot);
            this.$resultSet.put(Integer.valueOf(h.f14621a), h);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h5g(PhotoMenuControlViewModel photoMenuControlViewModel, qlc qlc, Map<Integer, com.oplus.gallery.photo_page.viewmodel.menucontrol.a> map) {
        super(0);
        this.this$0 = photoMenuControlViewModel;
        this.$mediaItem = qlc;
        this.$resultSet = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
        qlc qlc = this.$mediaItem;
        a aVar = new a(photoMenuControlViewModel, this.$resultSet);
        photoMenuControlViewModel.getClass();
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(aVar, "doIfSupports");
        if ((qlc instanceof qwb) && m65.I(((qwb) qlc).V)) {
            aVar.invoke();
        }
    }
}
