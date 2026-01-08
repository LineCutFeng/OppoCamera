package com.oplus.gallery.basebiz.uikit.activity;

import androidx.activity.OnBackPressedCallback;
import kotlin.Metadata;

/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/basebiz/uikit/activity/BaseActivity$onCreate$2", "Landroidx/activity/OnBackPressedCallback;", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BaseActivity$onCreate$2 extends OnBackPressedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseActivity f13485a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseActivity$onCreate$2(BaseActivity baseActivity) {
        super(true);
        this.f13485a = baseActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public final void handleOnBackPressed() {
        this.f13485a.onBackPressed();
    }
}
