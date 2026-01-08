package com.oplus.gallery.sharepage.sendbyapp;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.aiunit.vision.kg8;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.gallery.sharepage.R$id;
import com.oplus.gallery.sharepage.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListSendByAppsFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/sharepage/sendbyapp/ListSendByAppsFragment;", "Lcom/oplus/gallery/sharepage/sendbyapp/SendByAppsFragment;", "<init>", "()V", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ListSendByAppsFragment extends SendByAppsFragment {
    public COUIRecyclerView S;
    public ResolverRecyclerAdapter T;

    @Override // com.oplus.aiunit.vision.rs
    @SuppressLint({"NotifyDataSetChanged"})
    public final void H1() {
        SendByAppsFragment.N2(this);
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final ResolveInfo H2(int i) {
        ResolverRecyclerAdapter resolverRecyclerAdapter = this.T;
        if (resolverRecyclerAdapter != null) {
            return resolverRecyclerAdapter.z(i);
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00bb  */
    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J2() {
        /*
        // Method dump skipped, instructions count: 330
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.sendbyapp.ListSendByAppsFragment.J2():void");
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    @SuppressLint({"NotifyDataSetChanged"})
    public final void K2(Intent intent, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        ResolverRecyclerAdapter resolverRecyclerAdapter = this.T;
        if (resolverRecyclerAdapter != null) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            resolverRecyclerAdapter.f15475a = intent;
        }
        if (z || z2) {
            SendByAppsFragment.N2(this);
        }
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final void L2(List<? extends ResolveInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ResolverRecyclerAdapter resolverRecyclerAdapter = this.T;
        if (resolverRecyclerAdapter != null) {
            Intrinsics.checkNotNullParameter(list, "list");
            ArrayList<ResolveInfo> arrayList = resolverRecyclerAdapter.g;
            arrayList.clear();
            arrayList.addAll(list);
            resolverRecyclerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment
    public final void M2(boolean z) {
        float f;
        View view = getView();
        if (view != null) {
            kg8.e("ListSendByAppsFragment", "setTouchable. old=" + view.isEnabled() + ", new=" + z, null);
            if (view.isEnabled() != z) {
                view.setEnabled(z);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.3f;
                }
                view.setAlpha(f);
            }
        }
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final void W1(View view, Bundle bundle) {
        Dialog dialog;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.W1(view, bundle);
        this.S = (COUIRecyclerView) view.findViewById(R$id.resolver_recycler_view);
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNull(requireActivity, "null cannot be cast to non-null type com.oplus.gallery.basebiz.uikit.activity.BaseActivity");
        BaseActivity baseActivity = (BaseActivity) requireActivity;
        GalleryShareDialog galleryShareDialog = this.E;
        TrackCallerEntry trackCallerEntry = null;
        if (galleryShareDialog != null) {
            dialog = galleryShareDialog.getDialog();
        } else {
            dialog = null;
        }
        GalleryShareDialog galleryShareDialog2 = this.E;
        if (galleryShareDialog2 == null || !galleryShareDialog2.v) {
            z = false;
        } else {
            z = true;
        }
        ResolverRecyclerAdapter resolverRecyclerAdapter = new ResolverRecyclerAdapter(baseActivity, dialog, z, this.F, this.G);
        GalleryShareDialog galleryShareDialog3 = this.E;
        if (galleryShareDialog3 != null) {
            trackCallerEntry = galleryShareDialog3.y;
        }
        resolverRecyclerAdapter.k = trackCallerEntry;
        this.T = resolverRecyclerAdapter;
        COUIRecyclerView cOUIRecyclerView = this.S;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        COUIRecyclerView cOUIRecyclerView2 = this.S;
        if (cOUIRecyclerView2 != null) {
            cOUIRecyclerView2.setAdapter(this.T);
        }
        COUIRecyclerView cOUIRecyclerView3 = this.S;
        if (cOUIRecyclerView3 != null) {
            cOUIRecyclerView3.hasFixedSize();
        }
        ResolverRecyclerAdapter resolverRecyclerAdapter2 = this.T;
        if (resolverRecyclerAdapter2 != null) {
            Intrinsics.checkNotNullParameter(this, "actionListener");
            Intrinsics.checkNotNullParameter(resolverRecyclerAdapter2, "listener");
            resolverRecyclerAdapter2.c = resolverRecyclerAdapter2;
            resolverRecyclerAdapter2.l = this;
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.fragment.BaseFragment
    public final int Z1() {
        return R$layout.sharepage_list_send_apps_fragment;
    }

    @Override // com.oplus.gallery.sharepage.sendbyapp.SendByAppsFragment, com.oplus.gallery.basebiz.uikit.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        kg8.e("ListSendByAppsFragment", "onDestroy.", null);
        this.T = null;
    }

    @Override // com.oplus.aiunit.vision.rs
    public final void C(int i) {
    }
}
