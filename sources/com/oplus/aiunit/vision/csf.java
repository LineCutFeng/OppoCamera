package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoFragment.kt */
/* loaded from: classes9.dex */
public final class csf implements oxc {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoFragment f2972a;

    public csf(PhotoFragment photoFragment) {
        this.f2972a = photoFragment;
    }

    @Override // com.oplus.aiunit.vision.oxc
    public final View a() {
        return this.f2972a.getView();
    }

    @Override // com.oplus.aiunit.vision.oxc
    public final void b(int i, Bundle bundle) {
        BaseActivity baseActivity;
        Intrinsics.checkNotNullParameter("router://picture3d/picture_fragment", "routerName");
        FragmentActivity activity = this.f2972a.getActivity();
        if (activity instanceof BaseActivity) {
            baseActivity = (BaseActivity) activity;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null) {
            FragmentManager supportFragmentManager = baseActivity.getSupportFragmentManager();
            Intrinsics.checkNotNull(supportFragmentManager);
            i58.e(supportFragmentManager, null, i, new pkh("router://picture3d/picture_fragment"), PhotoFragment.class.toString() + System.currentTimeMillis(), null, bundle, baseActivity, true, null, 0, 785);
        }
    }
}
