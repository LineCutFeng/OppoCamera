package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class iwg extends Lambda implements Function0<Boolean> {
    final /* synthetic */ PhotoItemViewData $itemViewData;
    final /* synthetic */ t7l $reply;
    final /* synthetic */ vvg this$0;

    /* compiled from: PhotoSlotLoadingProxy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ t7l $reply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(t7l t7l) {
            super(0);
            this.$reply = t7l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return cic.a(new StringBuilder("[setSlotThumbnail] slot="), this.$reply.f10242a.b, ", photoPager is visible, startTransitionIfNeed");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iwg(vvg vvg, PhotoItemViewData photoItemViewData, t7l t7l) {
        super(0);
        this.this$0 = vvg;
        this.$itemViewData = photoItemViewData;
        this.$reply = t7l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        this.this$0.getClass();
        kg8.i("PhotoSlotLoadingProxy", new a(this.$reply), 2);
        this.this$0.r().remove(this.$itemViewData.c);
        vvg vvg = this.this$0;
        t7l t7l = this.$reply;
        vvg.getClass();
        o6m o6m = vvg.s(t7l).c;
        if (o6m != null) {
            o6m.h();
        }
        return Boolean.TRUE;
    }
}
