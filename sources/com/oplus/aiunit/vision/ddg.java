package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.basebiz.helper.ailighting.AiLightingGuideDialogBuilder;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.ui.section.photomenu.PhotoMenuSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSection.kt */
/* loaded from: classes9.dex */
public final class ddg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoMenuSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ddg(PhotoMenuSection photoMenuSection) {
        super(1);
        this.this$0 = photoMenuSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Integer value;
        Context B;
        PhotoMenuSection photoMenuSection = this.this$0;
        cla<PageArch, PageViewModel> cla = photoMenuSection.f13946a;
        PhotoInputArgumentsViewModel.c value2 = ((PhotoViewModel) cla.B0()).J().n.getValue();
        if ((value2 != null && value2.D == 0) && !photoMenuSection.u && cla.d().getCurrentState() == Lifecycle.State.RESUMED && (value = ((PhotoViewModel) cla.B0()).S().v.getValue()) != null && value.intValue() == 0) {
            InvokeFrom value3 = ((PhotoViewModel) cla.B0()).J().e.getValue();
            if (!Intrinsics.areEqual(value3 != null ? value3.b : null, "recent_delete_page")) {
                boolean e = bq4.e("feature_ai_lighting_recomend_popup_shown", false, 4);
                T value4 = photoMenuSection.D().T().w.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) value4).booleanValue();
                if (!e && !booleanValue && !Intrinsics.areEqual(((PhotoViewModel) cla.B0()).L().w.getValue(), Boolean.TRUE) && photoMenuSection.v == null && (B = photoMenuSection.B()) != null) {
                    AiLightingGuideDialogBuilder aiLightingGuideDialogBuilder = new AiLightingGuideDialogBuilder(B, new zcg(photoMenuSection));
                    aiLightingGuideDialogBuilder.show();
                    photoMenuSection.v = aiLightingGuideDialogBuilder;
                }
            }
        }
    }
}
