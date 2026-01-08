package com.coloros.gallery3d.app.sidepane.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.coloros.gallery3d.C1086R$layout;
import com.oplus.aiunit.vision.fma;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rla;
import com.oplus.aiunit.vision.w6j;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneAlbumContainerFragment.kt */
@w6j
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/coloros/gallery3d/app/sidepane/ui/SidePaneAlbumContainerFragment;", "Lcom/oplus/gallery/basebiz/uikit/fragment/TemplateFragment;", "Lcom/oplus/aiunit/vision/rla;", "<init>", "()V", "OppoGallery2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSidePaneAlbumContainerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneAlbumContainerFragment.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneAlbumContainerFragment\n+ 2 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,191:1\n51#2,8:192\n*S KotlinDebug\n*F\n+ 1 SidePaneAlbumContainerFragment.kt\ncom/coloros/gallery3d/app/sidepane/ui/SidePaneAlbumContainerFragment\n*L\n116#1:192,8\n*E\n"})
/* loaded from: classes5.dex */
public final class SidePaneAlbumContainerFragment extends TemplateFragment implements rla {
    public static final /* synthetic */ int f0 = 0;
    public Function0<Boolean> d0 = new b(this);
    public Fragment e0;

    /* compiled from: SidePaneAlbumContainerFragment.kt */
    /* loaded from: classes5.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ SidePaneAlbumContainerFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SidePaneAlbumContainerFragment sidePaneAlbumContainerFragment) {
            super(0);
            this.this$0 = sidePaneAlbumContainerFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "startAlbumFragment: fail detached=" + this.this$0.isDetached() + ",saved=" + this.this$0.isStateSaved() + " removed=" + this.this$0.isRemoving() + " add=" + this.this$0.isAdded();
        }
    }

    /* compiled from: SidePaneAlbumContainerFragment.kt */
    /* loaded from: classes5.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ SidePaneAlbumContainerFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SidePaneAlbumContainerFragment sidePaneAlbumContainerFragment) {
            super(0);
            this.this$0 = sidePaneAlbumContainerFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            SidePaneAlbumContainerFragment sidePaneAlbumContainerFragment = this.this$0;
            int i = SidePaneAlbumContainerFragment.f0;
            fma Z2 = sidePaneAlbumContainerFragment.Z2();
            boolean z = true;
            if (Z2 != null) {
                z = true ^ hma.k(Z2);
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B3(com.oplus.gallery.basebiz.uikit.AlbumViewData r15) {
        /*
        // Method dump skipped, instructions count: 275
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.gallery3d.app.sidepane.ui.SidePaneAlbumContainerFragment.B3(com.oplus.gallery.basebiz.uikit.AlbumViewData):void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return C1086R$layout.app_side_pane_album_container_fragment;
    }

    @Override // com.oplus.aiunit.vision.rla
    public final void exitSelectionMode() {
        rla rla;
        Fragment fragment = this.e0;
        if (fragment instanceof rla) {
            rla = (rla) fragment;
        } else {
            rla = null;
        }
        if (rla != null) {
            rla.exitSelectionMode();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final Function0<Boolean> f2() {
        return this.d0;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.TemplateFragment, com.oplus.aiunit.vision.c6a
    public final void m0() {
        TemplateFragment templateFragment;
        Fragment fragment = this.e0;
        if (fragment instanceof TemplateFragment) {
            templateFragment = (TemplateFragment) fragment;
        } else {
            templateFragment = null;
        }
        if (templateFragment != null) {
            templateFragment.m0();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        AlbumViewData albumViewData;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (albumViewData = (AlbumViewData) arguments.getParcelable("viewData")) == null) {
            kg8.e("SidePaneAlbumContainerFragment", "init: skip start Album:", null);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.onBackPressed();
                return;
            }
            return;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.getInt("from_page", -1);
        }
        B3(albumViewData);
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final boolean q2() {
        BaseFragment baseFragment;
        Fragment fragment = this.e0;
        if (fragment instanceof BaseFragment) {
            baseFragment = (BaseFragment) fragment;
        } else {
            baseFragment = null;
        }
        if (baseFragment != null) {
            return baseFragment.q2();
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.rla
    public final boolean s() {
        rla rla;
        Fragment fragment = this.e0;
        if (fragment instanceof rla) {
            rla = (rla) fragment;
        } else {
            rla = null;
        }
        if (rla != null) {
            return rla.s();
        }
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void y2(Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.d0 = function0;
    }
}
