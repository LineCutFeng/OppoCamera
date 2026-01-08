package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuGetVideoFrameActionRule.kt */
/* loaded from: classes8.dex */
public final class v9g extends Lambda implements Function1<ag2, Unit> {
    final /* synthetic */ q9g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v9g(q9g q9g) {
        super(1);
        this.this$0 = q9g;
    }

    public final void invoke(ag2 ag2) {
        Integer num;
        Intrinsics.checkNotNullParameter(ag2, TrackHelper.KEY_ACTION_NAME);
        Bundle bundle = ag2.b;
        String string = bundle != null ? bundle.getString(GalleryOpenProvider.SET_PATH) : null;
        Bundle bundle2 = ag2.b;
        String string2 = bundle2 != null ? bundle2.getString("item_path") : null;
        if (string == null) {
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[toastCaptureIntoBubbleWindow] Cannot preview captured image because its set path is missing", null);
        } else if (string2 == null) {
            kg8.o("PhotoMenuGetVideoFrameActionRule", "[toastCaptureIntoBubbleWindow] Cannot preview captured image because its item path is missing", null);
        } else {
            q9g q9g = this.this$0;
            BaseFragment baseFragment = q9g.k;
            int c = e65.c(baseFragment.getActivity());
            pkh pkh = new pkh("router://picture3d/picture_fragment");
            String str = "SCREENSHOT PICTURE FRAGMENT" + System.currentTimeMillis();
            Bundle bundle3 = new Bundle();
            bundle3.putString("media-item-path", string2);
            bundle3.putString("media-set-path", string);
            bundle3.putBoolean("key_enter_photo_animate", false);
            bundle3.putString("media_model_type", "/Local/LocalAlbum");
            bundle3.putString("current_page", "photo_page");
            PhotoViewModel photoViewModel = q9g.c;
            PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
            bundle3.putString("chain_from", value != null ? value.C : null);
            PhotoInputArgumentsViewModel.c value2 = photoViewModel.J().n.getValue();
            if (!(value2 == null || (num = value2.s) == null)) {
                bundle3.putInt("init_screen_orientation", num.intValue());
            }
            bundle3.putBoolean("display_set_cover_menu", true);
            Unit unit = Unit.INSTANCE;
            BaseFragment.D2(baseFragment, null, c, pkh, str, null, bundle3, null, 81);
            q9g q9g2 = this.this$0;
            q9g2.getClass();
            Intrinsics.checkNotNullParameter("click_screenshot ", "touchEventValue");
            d65.g(q9g2.c.a0(), "click_screenshot ", null, 6);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ag2 ag2) {
        invoke(ag2);
        return Unit.INSTANCE;
    }
}
