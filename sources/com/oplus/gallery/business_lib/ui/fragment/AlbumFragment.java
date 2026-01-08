package com.oplus.gallery.business_lib.ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/AlbumFragment;", "Lcom/oplus/gallery/business_lib/ui/fragment/BaseAlbumFragment;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAlbumFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumFragment.kt\ncom/oplus/gallery/business_lib/ui/fragment/AlbumFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
/* loaded from: classes8.dex */
public final class AlbumFragment extends BaseAlbumFragment {
    public final boolean S1 = true;
    public final Lazy T1 = LazyKt.lazy(new b(this));
    public final Lazy U1 = LazyKt.lazy(new a(this));

    /* compiled from: AlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ AlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumFragment albumFragment) {
            super(0);
            this.this$0 = albumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.this$0.getArguments();
            boolean z = false;
            if (arguments != null && arguments.getInt("from_page", -1) == 3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: AlbumFragment.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ AlbumFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(AlbumFragment albumFragment) {
            super(0);
            this.this$0 = albumFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle arguments = this.this$0.getArguments();
            boolean z = true;
            if (arguments != null) {
                z = arguments.getBoolean("album_support_personal_filter", true);
            }
            return Boolean.valueOf(z);
        }
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean J4() {
        return this.S1;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment
    public final boolean U4() {
        return ((Boolean) this.T1.getValue()).booleanValue();
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        if (((Boolean) this.U1.getValue()).booleanValue()) {
            String string = getString(R$string.main_location);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            kg8.b("AlbumFragment", 3, "updateTitle title:" + string);
            if (string != null) {
                if (string.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                Unit unit = null;
                if (!z) {
                    string = null;
                }
                if (string != null) {
                    AlbumViewData albumViewData = this.I0;
                    if (albumViewData != null) {
                        albumViewData.setTitle(string);
                        r4();
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        kg8.b("AlbumFragment", 3, "albumViewData is null, cannot set title: ".concat(string));
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean o2() {
        List<String> list = zu5.f13140a;
        return true;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("need_scroll_to_bottom", f3());
        } else {
            z = f3();
        }
        this.Q0 = z;
    }

    @Override // com.oplus.gallery.business_lib.ui.fragment.BaseAlbumFragment, com.oplus.gallery.business_lib.ui.fragment.BaseListFragment, com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        AlbumViewModel albumViewModel;
        super.onDestroy();
        if (!U4() || !S4()) {
            AndroidViewModel androidViewModel = this.k0;
            if (androidViewModel instanceof AlbumViewModel) {
                albumViewModel = (AlbumViewModel) androidViewModel;
            } else {
                albumViewModel = null;
            }
            if (albumViewModel != null) {
                AlbumViewModel.C(this.I0, this.s1, this.d0);
            }
        }
    }
}
