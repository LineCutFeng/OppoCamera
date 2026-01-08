package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.a;
import com.google.android.material.chip.ChipDrawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$xml;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.sharealbum.bean.Member;
import com.oplus.sharealbum.bean.User;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMemberViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class mek extends bob<rv1<Member>> {
    public final Fragment f;
    public ImageView g;
    public TextView h;
    public TextView i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mek(Context context, Fragment fragment) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = fragment;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new mek(context, this.f);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Member member;
        String str;
        boolean z;
        int i2;
        String str2;
        String str3;
        String str4;
        User user;
        String userName;
        User user2;
        User user3;
        User user4;
        User user5;
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
        TextView textView = 0;
        if (rv1 != null) {
            member = (Member) rv1.f9641a;
        } else {
            member = null;
        }
        TextView textView2 = this.i;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPhone");
            textView2 = null;
        }
        if (member == null || (user5 = member.getUser()) == null) {
            str = null;
        } else {
            str = user5.getPhone();
        }
        boolean z2 = true;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView2.setVisibility(i2);
        TextView textView3 = this.h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            textView3 = null;
        }
        String str5 = "";
        if (member == null || (user4 = member.getUser()) == null || (str2 = user4.getUserName()) == null) {
            str2 = str5;
        }
        textView3.setText(str2);
        TextView textView4 = this.i;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPhone");
            textView4 = null;
        }
        if (member == null || (user3 = member.getUser()) == null || (str3 = user3.getPhone()) == null) {
            str3 = str5;
        }
        textView4.setText(str3);
        fvi f = a.f(this.f);
        if (member == null || (user2 = member.getUser()) == null) {
            str4 = null;
        } else {
            str4 = user2.getImage();
        }
        qui<Drawable> k = f.k(str4);
        int i3 = R$drawable.album_ic_default_user;
        qui f2 = k.n(i3).f(i3);
        ImageView imageView = this.g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            imageView = null;
        }
        f2.D(imageView);
        if (!(member == null || (user = member.getUser()) == null || (userName = user.getUserName()) == null)) {
            str5 = userName;
        }
        if (member == null || 1 != member.getRole()) {
            z2 = false;
        }
        if (z2) {
            TextView textView5 = this.h;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            } else {
                textView = textView5;
            }
            int i4 = R$string.shared_album_creator;
            Context context = this.f4837a;
            String string = context.getString(i4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str6 = str5 + "  " + string;
            int length = str6.length() - string.length();
            int length2 = str6.length();
            ChipDrawable createFromResource = ChipDrawable.createFromResource(context, R$xml.chip_owner_text);
            Intrinsics.checkNotNullExpressionValue(createFromResource, "createFromResource(...)");
            createFromResource.setText(string);
            createFromResource.setBounds(0, 0, createFromResource.getIntrinsicWidth(), createFromResource.getIntrinsicHeight());
            ImageSpan imageSpan = new ImageSpan(createFromResource, 2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
            spannableStringBuilder.setSpan(imageSpan, length, length2, 33);
            textView.setText(spannableStringBuilder);
            return;
        }
        TextView textView6 = this.h;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
        } else {
            textView = textView6;
        }
        textView.setText(str5);
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_shared_album_members, viewGroup, false);
        View findViewById = inflate.findViewById(R$id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.g = (ImageView) findViewById;
        View findViewById2 = inflate.findViewById(R$id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.h = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R$id.tv_phone);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.i = (TextView) findViewById3;
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
