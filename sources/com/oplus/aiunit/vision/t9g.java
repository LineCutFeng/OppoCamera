package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
/* loaded from: classes8.dex */
public final class t9g extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ qlc $parentMediaItem;
    final /* synthetic */ PhotoItemViewData $viewData;
    final /* synthetic */ q9g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t9g(q9g q9g, PhotoItemViewData photoItemViewData, qlc qlc, Function0<Unit> function0) {
        super(0);
        this.this$0 = q9g;
        this.$viewData = photoItemViewData;
        this.$parentMediaItem = qlc;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        View decorView;
        q9g q9g = this.this$0;
        PhotoItemViewData photoItemViewData = this.$viewData;
        qlc qlc = this.$parentMediaItem;
        Function0<Unit> function0 = this.$onDone;
        Window h2 = q9g.k.h2();
        if (!(h2 == null || (decorView = h2.getDecorView()) == null)) {
            Context context = decorView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ugj ugj = new ugj((float) decorView.getContext().getResources().getDimensionPixelSize(R$dimen.picture3d_video_frame_flash_bg_width), (float) ogj.b(context));
            ugj.start();
            decorView.setForeground(ugj);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(q9g.c, Dispatchers.getIO(), null, new r9g(q9g, photoItemViewData, function0, qlc, null), 2, null);
    }
}
