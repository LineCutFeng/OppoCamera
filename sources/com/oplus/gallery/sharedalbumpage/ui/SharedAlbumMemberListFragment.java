package com.oplus.gallery.sharedalbumpage.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.dbb;
import com.oplus.aiunit.vision.hek;
import com.oplus.aiunit.vision.iek;
import com.oplus.aiunit.vision.jlb;
import com.oplus.aiunit.vision.mek;
import com.oplus.aiunit.vision.rv1;
import com.oplus.aiunit.vision.uln;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.xj8;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.sharealbum.bean.Member;
import com.oplus.sharealbum.bean.User;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumMemberListFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/SharedAlbumMemberListFragment;", "Lcom/oplus/gallery/sharedalbumpage/ui/BaseSharedAlbumTabListFragment;", "Lcom/oplus/sharealbum/bean/Member;", "Lcom/oplus/aiunit/vision/rv1;", "Lcom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumMemberViewModel;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumMemberListFragment extends BaseSharedAlbumTabListFragment<Member, rv1<Member>, SharedAlbumMemberViewModel> {
    public static final /* synthetic */ int U = 0;

    /* compiled from: SharedAlbumMemberListFragment.kt */
    /* loaded from: classes10.dex */
    public static final class a implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15429a;

        public a(iek iek) {
            Intrinsics.checkNotNullParameter(iek, "function");
            this.f15429a = iek;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15429a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15429a;
        }

        public final int hashCode() {
            return this.f15429a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15429a.invoke(obj);
        }
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final List<dbb<rv1<Member>>> J2() {
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null) {
            Intrinsics.checkNotNull(context);
            arrayList.add(new dbb(rv1.class, new mek(context, this)));
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final jlb O2() {
        return new jlb();
    }

    /* Return type fixed from 'com.oplus.gallery.sharedalbumpage.viewmodel.BaseSharedAlbumListViewModel' to match base method */
    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment
    public final SharedAlbumMemberViewModel Q2() {
        Fragment requireParentFragment = requireParentFragment();
        Intrinsics.checkNotNullExpressionValue(requireParentFragment, "requireParentFragment(...)");
        return (SharedAlbumMemberViewModel) new ViewModelProvider(requireParentFragment).get(SharedAlbumMemberViewModel.class);
    }

    @Override // com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment, com.oplus.aiunit.vision.cbb
    public final void o(int i, int i2, View view, uln uln) {
        Member member;
        boolean z;
        String str;
        SharedAlbumResponse sharedAlbumResponse;
        String albumName;
        SharedAlbumResponse sharedAlbumResponse2;
        rv1 rv1 = (rv1) uln;
        if (rv1 != null) {
            member = (Member) rv1.f9641a;
        } else {
            member = null;
        }
        if (member != null) {
            SharedAlbumMemberViewModel sharedAlbumMemberViewModel = (SharedAlbumMemberViewModel) this.Q;
            if (sharedAlbumMemberViewModel == null || (sharedAlbumResponse2 = sharedAlbumMemberViewModel.i) == null || !sharedAlbumResponse2.getMaster()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Member member2 = (Member) rv1.f9641a;
                if (member2.getRole() != 1 && getContext() != null && member2.getUser() != null) {
                    User user = member2.getUser();
                    String str2 = "";
                    if (user == null || (str = user.getUserName()) == null) {
                        str = str2;
                    }
                    SharedAlbumMemberViewModel sharedAlbumMemberViewModel2 = (SharedAlbumMemberViewModel) this.Q;
                    if (!(sharedAlbumMemberViewModel2 == null || (sharedAlbumResponse = sharedAlbumMemberViewModel2.i) == null || (albumName = sharedAlbumResponse.getAlbumName()) == null)) {
                        str2 = albumName;
                    }
                    Context requireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    xj8 xj8 = new xj8(1, this, member2);
                    hek hek = new hek();
                    Intrinsics.checkNotNullParameter(requireContext, "context");
                    Intrinsics.checkNotNullParameter(str, "name");
                    Intrinsics.checkNotNullParameter(str2, "groupName");
                    Intrinsics.checkNotNullParameter(xj8, "removeListener");
                    Intrinsics.checkNotNullParameter(hek, "cancelListener");
                    AlertDialog create = new COUIAlertDialogBuilder(requireContext, R$style.COUIAlertDialog_Bottom).setMessage((CharSequence) requireContext.getString(R$string.shared_album_will_be_removed, str, str2)).setNegativeButton(com.oplus.gallery.basebiz.R$string.base_all_file_permission_refuse, (DialogInterface.OnClickListener) hek).setNeutralButton(R$string.shared_album_removed, (DialogInterface.OnClickListener) xj8).create();
                    Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                    create.show();
                }
            }
        }
    }
}
