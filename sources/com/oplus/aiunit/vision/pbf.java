package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class pbf extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoCastingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pbf(PhotoCastingSection photoCastingSection) {
        super(1);
        this.this$0 = photoCastingSection;
    }

    public final void invoke(int i) {
        if (Intrinsics.areEqual(this.this$0.D().P().h().f.getValue(), Boolean.TRUE)) {
            PhotoPlaybackViewModel U = this.this$0.D().U();
            FragmentActivity activity = ((PhotoFragment) this.this$0.f13946a.w1()).getActivity();
            if (U.q()) {
                U.w();
            } else {
                U.x(activity);
            }
        } else {
            kg8.l("PhotoCastingSection", 3, onb.a("[createOverlay], onItemClick: ", i, ". Video casting is not active."), null);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
