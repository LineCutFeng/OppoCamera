package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.bdk;
import com.oplus.aiunit.vision.cdk;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.ddk;
import com.oplus.aiunit.vision.edk;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.kdk;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rv1;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.yjd;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$raw;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.sharealbum.bean.InviteMsg;
import com.support.dialog.R$style;
import com.support.tips.R$id;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SharedAlbumInviteListFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumInviteListFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/sharealbum/bean/InviteMsg;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumInviteMsgViewModel;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSharedAlbumInviteListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumInviteListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumInviteListFragment\n+ 2 NoLineClickSpan.kt\ncom/oplus/gallery/standard_lib/ui/view/NoLineClickSpanKt\n*L\n1#1,222:1\n122#2,14:223\n*S KotlinDebug\n*F\n+ 1 SharedAlbumInviteListFragment.kt\ncom/oplus/gallery/sharedalbumpage/ui/SharedAlbumInviteListFragment\n*L\n203#1:223,14\n*E\n"})
/* loaded from: classes10.dex */
public final class SharedAlbumInviteListFragment extends BaseSharedAlbumTabListFragment<InviteMsg, rv1<InviteMsg>, SharedAlbumInviteMsgViewModel> {
    public static final /* synthetic */ int W = 0;
    public final Lazy U = LazyKt.lazy(new c(this));
    public final Lazy V = LazyKt.lazy(new b(this));

    /* compiled from: SharedAlbumInviteListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<View, InviteMsg, Unit> {
        final /* synthetic */ SharedAlbumInviteListFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumInviteListFragment sharedAlbumInviteListFragment) {
            super(2);
            this.this$0 = sharedAlbumInviteListFragment;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(View view, InviteMsg inviteMsg) {
            invoke(view, inviteMsg);
            return Unit.INSTANCE;
        }

        public final void invoke(View view, InviteMsg inviteMsg) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(inviteMsg, "inviteMsg");
            SharedAlbumInviteListFragment sharedAlbumInviteListFragment = this.this$0;
            int i = SharedAlbumInviteListFragment.W;
            sharedAlbumInviteListFragment.getClass();
            COUIToolTips cOUIToolTips = new COUIToolTips(sharedAlbumInviteListFragment.requireContext(), 1);
            String string = sharedAlbumInviteListFragment.getString(R$string.shared_album_reset_invite);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = sharedAlbumInviteListFragment.getString(R$string.shared_album_invite_compatible) + string;
            int length = str.length() - string.length();
            int length2 = str.length();
            cOUIToolTips.setContent(str);
            cOUIToolTips.setDismissOnTouchOutside(true);
            cOUIToolTips.show(view);
            TextView textView = (TextView) cOUIToolTips.getContentView().findViewById(R$id.contentTv);
            if (textView != null) {
                int i2 = R$color.base_span_text_color;
                if (length < 0 || length2 < 0 || length > length2) {
                    kg8.e("TextView", cfi.a("setNoLineClickableSpan: start:", length, ",end:", length2), null);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new edk(textView.getContext().getColorStateList(i2), sharedAlbumInviteListFragment, cOUIToolTips), length, length2, 17);
                textView.setText(spannableStringBuilder);
                textView.setMovementMethod(new yjd());
                textView.setHighlightColor(0);
            }
        }
    }

    /* compiled from: SharedAlbumInviteListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<com.oplus.gallery.sharedalbumpage.view.a> {
        final /* synthetic */ SharedAlbumInviteListFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumInviteListFragment sharedAlbumInviteListFragment) {
            super(0);
            this.this$0 = sharedAlbumInviteListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final com.oplus.gallery.sharedalbumpage.view.a invoke() {
            SharedAlbumInviteListFragment sharedAlbumInviteListFragment = this.this$0;
            SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel = (SharedAlbumInviteMsgViewModel) sharedAlbumInviteListFragment.Q;
            return new com.oplus.gallery.sharedalbumpage.view.a(sharedAlbumInviteListFragment, sharedAlbumInviteMsgViewModel != null ? sharedAlbumInviteMsgViewModel.i : null, true, "reinvite");
        }
    }

    /* compiled from: SharedAlbumInviteListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<SharedAlbumMemberViewModel> {
        final /* synthetic */ SharedAlbumInviteListFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(SharedAlbumInviteListFragment sharedAlbumInviteListFragment) {
            super(0);
            this.this$0 = sharedAlbumInviteListFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedAlbumMemberViewModel invoke() {
            Fragment requireParentFragment = this.this$0.requireParentFragment();
            Intrinsics.checkNotNullExpressionValue(requireParentFragment, "requireParentFragment(...)");
            return (SharedAlbumMemberViewModel) new ViewModelProvider(requireParentFragment).get(SharedAlbumMemberViewModel.class);
        }
    }

    /* compiled from: SharedAlbumInviteListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class d implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15424a;

        public d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f15424a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15424a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15424a;
        }

        public final int hashCode() {
            return this.f15424a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15424a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final List<dbb<rv1<InviteMsg>>> J2() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(rv1.class, new kdk(context, this, new a(this))));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final jlb O2() {
        return new jlb();
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final void P2(COUIEmptyStateView cOUIEmptyStateView) {
        Intrinsics.checkNotNullParameter(cOUIEmptyStateView, "emptyView");
        cOUIEmptyStateView.setAnimRes(R$raw.base_empty_view_no_member);
        String string = getString(R$string.shared_album_no_invite);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cOUIEmptyStateView.setTitleText(string);
    }

    /* Return type fixed from 'com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel' to match base method */
    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final SharedAlbumInviteMsgViewModel Q2() {
        Fragment requireParentFragment = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(requireParentFragment, "requireParentFragment(...)");
        return (SharedAlbumInviteMsgViewModel) new ViewModelProvider(requireParentFragment).get(SharedAlbumInviteMsgViewModel.class);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        InviteMsg inviteMsg;
        String str;
        rv1 rv1 = (rv1) uln;
        if (rv1 != null) {
            inviteMsg = (InviteMsg) rv1.f9641a;
        } else {
            inviteMsg = null;
        }
        if (inviteMsg != null) {
            InviteMsg inviteMsg2 = (InviteMsg) rv1.f9641a;
            if (getContext() == null || inviteMsg2.getInvitee() == null) {
                kg8.o("SharedAlbumInviteListFragment", "showDeleteDialog fail:context == null || invitee == null", null);
                return;
            }
            kg8.e("SharedAlbumInviteListFragment", "showDeleteDialog: " + inviteMsg2, null);
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            int status = inviteMsg2.getStatus();
            bdk bdk = new bdk(this, inviteMsg2);
            cdk cdk = new cdk(this, inviteMsg2);
            ddk ddk = ddk.INSTANCE;
            Intrinsics.checkNotNullParameter(requireContext, "context");
            Intrinsics.checkNotNullParameter(bdk, "removeCallback");
            Intrinsics.checkNotNullParameter(cdk, "againCallback");
            Intrinsics.checkNotNullParameter(ddk, "cancelCallback");
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(requireContext, R$style.COUIAlertDialog_Bottom);
            if (status == 1 || status == 3 || status == 5) {
                cOUIAlertDialogBuilder.setItems((CharSequence[]) new String[]{requireContext.getString(R$string.shared_album_invite_again)}, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(cdk) { // from class: com.oplus.aiunit.vision.aek

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function2 f1900a;

                    {
                        this.f1900a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        Function2 function2 = this.f1900a;
                        Intrinsics.checkNotNullParameter(function2, "$againCallback");
                        Intrinsics.checkNotNullParameter("invite_unexpire", "$panel");
                        Intrinsics.checkNotNull(dialogInterface);
                        function2.invoke(dialogInterface, "invite_unexpire");
                    }
                }).setPositiveButton(R$string.shared_album_revoke_invitation, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(bdk) { // from class: com.oplus.aiunit.vision.bek

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function2 f2333a;

                    {
                        this.f2333a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        Function2 function2 = this.f2333a;
                        Intrinsics.checkNotNullParameter(function2, "$removeCallback");
                        Intrinsics.checkNotNullParameter("invite_unexpire", "$panel");
                        Intrinsics.checkNotNull(dialogInterface);
                        function2.invoke(dialogInterface, "invite_unexpire");
                    }
                });
                str = "invite_unexpire";
            } else if (status != 10) {
                cOUIAlertDialogBuilder.setNeutralButton(R$string.shared_album_delete, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(bdk) { // from class: com.oplus.aiunit.vision.eek

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function2 f3651a;

                    {
                        this.f3651a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        Function2 function2 = this.f3651a;
                        Intrinsics.checkNotNullParameter(function2, "$removeCallback");
                        Intrinsics.checkNotNullParameter("invite_invalid", "$panel");
                        Intrinsics.checkNotNull(dialogInterface);
                        function2.invoke(dialogInterface, "invite_invalid");
                    }
                });
                str = "invite_invalid";
            } else {
                cOUIAlertDialogBuilder.setItems((CharSequence[]) new String[]{requireContext.getString(R$string.shared_album_invite_again)}, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(cdk) { // from class: com.oplus.aiunit.vision.cek

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function2 f2763a;

                    {
                        this.f2763a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        Function2 function2 = this.f2763a;
                        Intrinsics.checkNotNullParameter(function2, "$againCallback");
                        Intrinsics.checkNotNullParameter("invite_expired", "$panel");
                        Intrinsics.checkNotNull(dialogInterface);
                        function2.invoke(dialogInterface, "invite_expired");
                    }
                }).setNeutralButton(R$string.shared_album_delete, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(bdk) { // from class: com.oplus.aiunit.vision.dek

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function2 f3231a;

                    {
                        this.f3231a = r1;
                    }

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i3) {
                        Function2 function2 = this.f3231a;
                        Intrinsics.checkNotNullParameter(function2, "$removeCallback");
                        Intrinsics.checkNotNullParameter("invite_expired", "$panel");
                        Intrinsics.checkNotNull(dialogInterface);
                        function2.invoke(dialogInterface, "invite_expired");
                    }
                });
                str = "invite_expired";
            }
            cOUIAlertDialogBuilder.setNegativeButton(com.oplus.gallery.basebiz.R$string.base_all_file_permission_refuse, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(str, ddk) { // from class: com.oplus.aiunit.vision.fek

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Function1 f4100a;
                public final /* synthetic */ String b;

                {
                    this.f4100a = r2;
                    this.b = r1;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    Function1 function1 = this.f4100a;
                    Intrinsics.checkNotNullParameter(function1, "$cancelCallback");
                    String str2 = this.b;
                    Intrinsics.checkNotNullParameter(str2, "$panel");
                    function1.invoke(str2);
                    dialogInterface.dismiss();
                }
            }).create().show();
        }
    }
}
