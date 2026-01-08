package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumAccountInviteFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumAccountInviteFragment.kt */
/* loaded from: classes10.dex */
public final class tbk extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ SharedAlbumAccountInviteFragment this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tbk(SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment) {
        super(1);
        this.this$0 = sharedAlbumAccountInviteFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment = this.this$0;
        int i = SharedAlbumAccountInviteFragment.q0;
        sharedAlbumAccountInviteFragment.E3();
        if (this.this$0.getTargetFragment() == null || this.this$0.getTargetRequestCode() == 0) {
            FragmentActivity requireActivity = this.this$0.requireActivity();
            Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
            String name = this.this$0.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean unused = ((BaseActivity) requireActivity).u(1, name);
            SharedAlbumAccountInviteFragment sharedAlbumAccountInviteFragment2 = this.this$0;
            SharedAlbumResponse sharedAlbumResponse = sharedAlbumAccountInviteFragment2.D3().d;
            if (sharedAlbumResponse == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedAlbum");
                sharedAlbumResponse = null;
            }
            Intrinsics.checkNotNull(num);
            yck.c(sharedAlbumAccountInviteFragment2, sharedAlbumResponse, num.intValue());
            return;
        }
        Fragment targetFragment = this.this$0.getTargetFragment();
        if (targetFragment != null) {
            int targetRequestCode = this.this$0.getTargetRequestCode();
            Intent intent = new Intent();
            Intrinsics.checkNotNull(num);
            intent.putExtra("bundle_member_tab", num.intValue());
            Unit unit = Unit.INSTANCE;
            targetFragment.onActivityResult(targetRequestCode, -1, intent);
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
    }
}
