package com.oplus.gallery.sharedalbumpage.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.gek;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kom;
import com.oplus.aiunit.vision.nhk;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.sdk;
import com.oplus.aiunit.vision.vhk;
import com.oplus.aiunit.vision.voe;
import com.oplus.aiunit.vision.ynm;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.view.SharedAlbumStatementBuilder;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.support.dialog.R$style;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMemberInviteDialogHelper.kt */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final BaseFragment f15448a;
    public final SharedAlbumResponse b;
    public final boolean c;
    public final String d;
    public final Lazy e = LazyKt.lazy(new C0998a(this));

    /* compiled from: SharedAlbumMemberInviteDialogHelper.kt */
    /* renamed from: com.oplus.gallery.sharedalbumpage.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0998a extends Lambda implements Function0<SharedAlbumMainViewModel> {
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0998a(a aVar) {
            super(0);
            this.this$0 = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final SharedAlbumMainViewModel invoke() {
            FragmentActivity requireActivity = this.this$0.f15448a.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            return (SharedAlbumMainViewModel) new ViewModelProvider(requireActivity).get(SharedAlbumMainViewModel.class);
        }
    }

    /* compiled from: SharedAlbumMemberInviteDialogHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15449a;

        public b(gek gek) {
            Intrinsics.checkNotNullParameter(gek, "function");
            this.f15449a = gek;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15449a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15449a;
        }

        public final int hashCode() {
            return this.f15449a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15449a.invoke(obj);
        }
    }

    /* compiled from: SharedAlbumMemberInviteDialogHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c implements SharedAlbumStatementBuilder.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a f15450a;

        public c(a aVar) {
            this.f15450a = aVar;
        }

        @Override // com.oplus.gallery.sharedalbumpage.view.SharedAlbumStatementBuilder.a
        public final void a() {
            boolean z;
            String str;
            a aVar = this.f15450a;
            aVar.getClass();
            boolean z2 = false;
            if (!NetworkMonitor.d) {
                kim.g(R$string.shared_album_no_network_connection_no_invitation);
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String str2 = aVar.d;
                Intrinsics.checkNotNullParameter(str2, "pageId");
                Intrinsics.checkNotNullParameter("WeChat", "invitationChannel");
                nhk nhk = new nhk(str2, "WeChat");
                ynm ynm = kom.b;
                ynm.c(ynm, "2006021005", "2006021", null, false, nhk, 12);
                SharedAlbumResponse sharedAlbumResponse = aVar.b;
                if (sharedAlbumResponse != null) {
                    str = sharedAlbumResponse.getAlbumId();
                } else {
                    str = null;
                }
                if (str == null || str.length() == 0) {
                    z2 = true;
                }
                if (z2) {
                    kg8.o("SharedAlbumMemberInviteDialogHelper", "startWechatInvite fail: albumId is empty", null);
                    return;
                }
                BaseFragment baseFragment = aVar.f15448a;
                Context requireContext = baseFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                Intrinsics.checkNotNullParameter(requireContext, "context");
                if (!voe.h(requireContext, "com.tencent.mm")) {
                    Intrinsics.checkNotNullParameter("fail_02", "operResult");
                    ynm.c(ynm, "2006021006", "2006021", null, false, new vhk("fail_02"), 12);
                    kim.g(R$string.shared_album_not_installed_wechat);
                    kg8.K("SharedAlbumMemberInviteDialogHelper", "startWechatInvite fail: not installed wechat", null);
                    return;
                }
                SharedAlbumMainViewModel sharedAlbumMainViewModel = (SharedAlbumMainViewModel) aVar.e.getValue();
                sharedAlbumMainViewModel.getClass();
                Intrinsics.checkNotNullParameter(str, "albumId");
                MutableLiveData mutableLiveData = new MutableLiveData();
                Job unused = BuildersKt__Builders_commonKt.launch$default(sharedAlbumMainViewModel, Dispatchers.getIO(), null, new sdk(str, mutableLiveData, null), 2, null);
                mutableLiveData.observe(baseFragment, new b(new gek(aVar)));
                return;
            }
            Intrinsics.checkNotNullParameter("fail_01", "operResult");
            ynm.c(kom.b, "2006021006", "2006021", null, false, new vhk("fail_01"), 12);
        }

        @Override // com.oplus.gallery.sharedalbumpage.view.SharedAlbumStatementBuilder.a
        public final void b() {
            boolean z;
            int i;
            a aVar = this.f15450a;
            aVar.getClass();
            if (!NetworkMonitor.d) {
                kim.g(R$string.shared_album_no_network_connection_no_invitation);
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String str = aVar.d;
                Intrinsics.checkNotNullParameter(str, "pageId");
                Intrinsics.checkNotNullParameter("account", "invitationChannel");
                ynm.c(kom.b, "2006021005", "2006021", null, false, new nhk(str, "account"), 12);
                SharedAlbumResponse sharedAlbumResponse = aVar.b;
                if (sharedAlbumResponse != null) {
                    BaseFragment baseFragment = aVar.f15448a;
                    Intrinsics.checkNotNullParameter(baseFragment, "<this>");
                    Intrinsics.checkNotNullParameter(sharedAlbumResponse, "data");
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("bundle_current_album", sharedAlbumResponse);
                    pkh pkh = new pkh("router://shared_album/account_invite_fragment");
                    int[] iArr = BaseFragment.B;
                    if (aVar.c) {
                        i = 1001;
                    } else {
                        i = null;
                    }
                    BaseFragment.D2(baseFragment, 1, 0, pkh, null, i, bundle, iArr, 10);
                }
            }
        }
    }

    public a(BaseFragment baseFragment, SharedAlbumResponse sharedAlbumResponse, boolean z, String str) {
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(str, "pageId");
        this.f15448a = baseFragment;
        this.b = sharedAlbumResponse;
        this.c = z;
        this.d = str;
    }

    public final void a() {
        Context requireContext = this.f15448a.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        SharedAlbumStatementBuilder sharedAlbumStatementBuilder = new SharedAlbumStatementBuilder(requireContext, R$style.COUIAlertDialog_BottomWarning);
        c cVar = new c(this);
        Intrinsics.checkNotNullParameter(cVar, "listener");
        sharedAlbumStatementBuilder.d = cVar;
        sharedAlbumStatementBuilder.mo84setTitle(R$string.shared_album_invite_mode_dialog_title).setPositiveButton(com.oplus.gallery.basebiz.R$string.common_cancel, (DialogInterface.OnClickListener) null).show();
    }
}
