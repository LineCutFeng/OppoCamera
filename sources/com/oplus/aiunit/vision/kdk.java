package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.a;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$color;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumInviteViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class kdk extends bob<rv1<InviteMsg>> {
    public static final /* synthetic */ int m = 0;
    public final Fragment f;
    public final Function2<View, InviteMsg, Unit> g;
    public ImageView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public ImageView l;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super android.view.View, ? super com.oplus.sharealbum.bean.InviteMsg, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kdk(Context context, Fragment fragment, Function2<? super View, ? super InviteMsg, Unit> function2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(function2, "onInformationClick");
        this.f = fragment;
        this.g = function2;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new kdk(context, this.f, this.g);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        InviteMsg inviteMsg;
        Integer num;
        String str;
        Integer num2;
        int i2;
        boolean z;
        int i3;
        String str2;
        User invitee;
        String str3;
        User invitee2;
        String userName;
        User invitee3;
        User invitee4;
        String realPhone;
        boolean z2;
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
        ImageView imageView = this.l;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivInformation");
            imageView = null;
        }
        boolean z3 = true;
        imageView.setOnClickListener(new whc(1, rv1, this));
        if (rv1 != null) {
            inviteMsg = (InviteMsg) rv1.f9641a;
        } else {
            inviteMsg = null;
        }
        TextView textView = this.k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView = null;
        }
        if (inviteMsg != null) {
            num = Integer.valueOf(inviteMsg.getStatus());
        } else {
            num = null;
        }
        Context context = this.f4837a;
        String str4 = "";
        if (num != null && num.intValue() == 1) {
            str = context.getString(R$string.shared_album_confirmed);
        } else {
            if (num == null || num.intValue() != 2) {
                if ((num != null && num.intValue() == 3) || (num != null && num.intValue() == 5)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    str = context.getString(R$string.shared_album_confirmed);
                } else if (num != null && num.intValue() == 4) {
                    str = context.getString(R$string.shared_album_invalid_invitation);
                } else if (num != null && num.intValue() == 10) {
                    str = context.getString(R$string.shared_album_invitation_expired);
                }
            }
            str = str4;
        }
        Intrinsics.checkNotNull(str);
        textView.setText(str);
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView2 = null;
        }
        if (inviteMsg != null) {
            num2 = Integer.valueOf(inviteMsg.getStatus());
        } else {
            num2 = null;
        }
        if (num2 != null && num2.intValue() == 4) {
            i2 = context.getColor(R$color.black_per_30);
        } else if (num2 != null && num2.intValue() == 10) {
            i2 = context.getColor(R$color.album_shared_delete_dialog_warn);
        } else {
            i2 = context.getColor(R$color.black_per_85);
        }
        textView2.setTextColor(i2);
        ImageView imageView3 = this.l;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivInformation");
            imageView3 = null;
        }
        if (inviteMsg == null || inviteMsg.getOldVersion() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView3.setVisibility(i3);
        if (!(inviteMsg == null || inviteMsg.getStatus() == 4)) {
            z3 = false;
        }
        if (z3) {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPhone");
                textView3 = null;
            }
            textView3.setVisibility(8);
            TextView textView4 = this.i;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
                textView4 = null;
            }
            if (!(inviteMsg == null || (invitee4 = inviteMsg.getInvitee()) == null || (realPhone = invitee4.getRealPhone()) == null)) {
                str4 = realPhone;
            }
            textView4.setText(str4);
        } else {
            TextView textView5 = this.j;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPhone");
                textView5 = null;
            }
            textView5.setVisibility(0);
            TextView textView6 = this.j;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPhone");
                textView6 = null;
            }
            if (inviteMsg == null || (invitee3 = inviteMsg.getInvitee()) == null || (str3 = invitee3.getPhone()) == null) {
                str3 = str4;
            }
            textView6.setText(str3);
            TextView textView7 = this.i;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
                textView7 = null;
            }
            if (!(inviteMsg == null || (invitee2 = inviteMsg.getInvitee()) == null || (userName = invitee2.getUserName()) == null)) {
                str4 = userName;
            }
            textView7.setText(str4);
        }
        fvi f = a.f(this.f);
        if (inviteMsg == null || (invitee = inviteMsg.getInvitee()) == null) {
            str2 = null;
        } else {
            str2 = invitee.getImage();
        }
        qui<Drawable> k = f.k(str2);
        int i4 = R$drawable.album_ic_default_user;
        qui f2 = k.n(i4).f(i4);
        ImageView imageView4 = this.h;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            imageView2 = imageView4;
        }
        f2.D(imageView2);
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_shared_album_invite, viewGroup, false);
        View findViewById = inflate.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.h = (ImageView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.i = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R$id.tv_phone);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.j = (TextView) findViewById3;
        View findViewById4 = inflate.findViewById(R$id.tv_status);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.k = (TextView) findViewById4;
        View findViewById5 = inflate.findViewById(R$id.iv_information);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.l = (ImageView) findViewById5;
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
