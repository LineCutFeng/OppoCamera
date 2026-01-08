package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.util.UploadListener;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.hs6;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.y18;
import com.oplus.gallery.settingpage.SettingsActivity;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class dt7 implements UploadListener, haa, by2, n2l.a, hs6.b, SettingsActivity.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3406a;

    public /* synthetic */ dt7(Object obj) {
        this.f3406a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        qke qke = (qke) this.f3406a;
        Intrinsics.checkNotNullParameter(qke, "$downloadFinishListener");
        y18.a.a(qke, false, 0, 6);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        hu4 hu4 = (hu4) this.f3406a;
        Intrinsics.checkNotNullParameter(hu4, "this$0");
        new a7l.a((Object) hu4.e, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.hs6.b
    public final void c() {
        hs6.b bVar = ((hs6) this.f3406a).n;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.s1.invoke$lambda$0((jle) this.f3406a);
    }

    @Override // com.oplus.gallery.settingpage.SettingsActivity.b
    public final void d(FragmentActivity fragmentActivity) {
        int i = SettingsActivity.SettingFragment.R;
        ((SettingsActivity.SettingFragment) this.f3406a).W1(fragmentActivity);
    }

    @Override // com.customer.feedback.sdk.util.UploadListener
    public final void onUploaded(boolean z) {
        FeedbackHelper.openFeedBackUpLog$lambda$5$lambda$4((FeedbackHelper.UploadListener) this.f3406a, z);
    }
}
