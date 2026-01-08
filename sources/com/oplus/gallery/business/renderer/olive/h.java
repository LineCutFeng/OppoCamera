package com.oplus.gallery.business.renderer.olive;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class h extends Lambda implements Function0<Unit> {
    final /* synthetic */ AVController $avController;
    final /* synthetic */ int $what;
    final /* synthetic */ b this$0;

    /* compiled from: OLiveStateOperator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AVController $avController;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AVController aVController) {
            super(0);
            this.$avController = aVController;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onOLivePlayerInfo] aVController = " + this.$avController.hashCode() + ", what = INFO_SEEK_COMPLETE";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(b bVar, int i, AVController aVController) {
        super(0);
        this.this$0 = bVar;
        this.$what = i;
        this.$avController = aVController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        b bVar = this.this$0;
        if ((bVar.e != AVController.PlaybackState.PREPARING && -16777210 == this.$what) && bVar.d() && !this.this$0.b().d() && this.this$0.c() == b.f.RENDERER) {
            kg8.i("OLiveStateOperator", new a(this.$avController), 2);
            b.g(this.this$0, OLiveStateRequest.COVER_TO_VIDEO);
            this.$avController.l(AVPlayer.VideoPlayType.SUB);
        }
    }
}
