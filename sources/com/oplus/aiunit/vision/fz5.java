package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$drawable;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.ui.binding.InviteDynamicViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import com.oplus.sharealbum.bean.InviteMsg;
import com.oplus.sharealbum.bean.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicInviteMsgViewDataBinding.kt */
/* loaded from: classes10.dex */
public final class fz5 extends bob<rv1<n06>> {
    public final Fragment f;
    public final Function2<? super String, ? super String, Unit> g;
    public final Function2<? super String, ? super String, Unit> h;

    /* compiled from: DynamicInviteMsgViewDataBinding.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ fz5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fz5 fz5) {
            super(2);
            this.this$0 = fz5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "userId");
            Function2<? super String, ? super String, Unit> function2 = this.this$0.g;
            if (function2 != null) {
                function2.invoke(str, str2);
            }
        }
    }

    /* compiled from: DynamicInviteMsgViewDataBinding.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ fz5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fz5 fz5) {
            super(2);
            this.this$0 = fz5;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "userId");
            Function2<? super String, ? super String, Unit> function2 = this.this$0.h;
            if (function2 != null) {
                function2.invoke(str, str2);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fz5(Context context, Fragment fragment, Function2<? super String, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function22) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = fragment;
        this.g = function2;
        this.h = function22;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new fz5(context, this.f, this.g, this.h);
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        InviteDynamicViewHolder inviteDynamicViewHolder;
        n06 n06;
        e9b e9b;
        InviteMsg inviteMsg;
        String str;
        BaseListViewHolder baseListViewHolder = (BaseListViewHolder) baseViewHolder;
        rv1 rv1 = (rv1) uln;
        Intrinsics.checkNotNullParameter(baseListViewHolder, "itemViewHolder");
        String str2 = null;
        if (baseListViewHolder instanceof InviteDynamicViewHolder) {
            inviteDynamicViewHolder = (InviteDynamicViewHolder) baseListViewHolder;
        } else {
            inviteDynamicViewHolder = null;
        }
        if (inviteDynamicViewHolder != null) {
            if (rv1 != null) {
                n06 = (n06) rv1.f9641a;
            } else {
                n06 = null;
            }
            if (n06 instanceof e9b) {
                e9b = (e9b) n06;
            } else {
                e9b = null;
            }
            if (e9b != null && (inviteMsg = e9b.b) != null) {
                fvi f = com.bumptech.glide.a.f(inviteDynamicViewHolder.d.f);
                User inviter = inviteMsg.getInviter();
                if (inviter != null) {
                    str2 = inviter.getImage();
                }
                qui<Drawable> k = f.k(str2);
                int i2 = R$drawable.album_ic_default_user;
                k.n(i2).f(i2).D(inviteDynamicViewHolder.g);
                View view = inviteDynamicViewHolder.f15517a;
                Context context = view.getContext();
                int i3 = R$string.shared_album_invite_to_join_album;
                Object[] objArr = new Object[2];
                User inviter2 = inviteMsg.getInviter();
                if (inviter2 == null || (str = inviter2.getUserName()) == null) {
                    str = "";
                }
                objArr[0] = str;
                objArr[1] = inviteMsg.getAlbumName();
                String string = context.getString(i3, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                inviteDynamicViewHolder.e.setText(string);
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                inviteDynamicViewHolder.f.setText(vck.b(inviteMsg.getInviteTime(), context2));
                inviteDynamicViewHolder.h.setOnClickListener(new e8c(1, inviteMsg, inviteDynamicViewHolder));
                inviteDynamicViewHolder.i.setOnClickListener(new vhc(2, inviteMsg, inviteDynamicViewHolder));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f4837a).inflate(R$layout.recycler_invite_dynamic, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.oplus.aiunit.vision.bob
    /* renamed from: k */
    public final BaseListViewHolder<rv1<n06>> f(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        p(j(viewGroup, i));
        InviteDynamicViewHolder inviteDynamicViewHolder = new InviteDynamicViewHolder(i(), this);
        inviteDynamicViewHolder.j = new a(this);
        inviteDynamicViewHolder.k = new b(this);
        return inviteDynamicViewHolder;
    }
}
