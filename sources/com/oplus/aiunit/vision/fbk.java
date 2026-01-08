package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.kpj;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.sharepage.view.ShareViewBinding;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
/* loaded from: classes10.dex */
public final class fbk implements kpj.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f4070a;
    public final /* synthetic */ BaseActivity b;

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onComplete detached";
        }
    }

    public fbk(ShareViewBinding shareViewBinding, BaseActivity baseActivity) {
        this.f4070a = shareViewBinding;
        this.b = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.kpj.a
    public final void a(boolean z, boolean z2, boolean z3, boolean z4) {
        rpj rpj;
        ShareViewBinding shareViewBinding = this.f4070a;
        if (shareViewBinding.d(this.b)) {
            kg8.c("ShareViewBinding", 3, a.INSTANCE);
            return;
        }
        ShareInnerViewModel shareInnerViewModel = shareViewBinding.T;
        if (shareInnerViewModel != null && (rpj = shareInnerViewModel.S) != null) {
            rpj.c().b = z;
            rpj.d().b = z2;
            rpj.b().b = z3;
            rpj.e().b = z4;
            rpj.i.postValue(Boolean.valueOf(rpj.f()));
            rpj.g("SecurityShareDialogSettingCallback");
            rpj.i("SecurityShareDialogSettingCallback");
        }
    }

    @Override // com.oplus.aiunit.vision.kpj.a
    public final void onCancel() {
    }
}
