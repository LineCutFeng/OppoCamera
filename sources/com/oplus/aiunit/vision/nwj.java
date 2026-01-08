package com.oplus.aiunit.vision;

import android.widget.TextView;
import com.oplus.aiunit.vision.kpj;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.sharepage.SendMediaFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SendMediaFragment.kt */
/* loaded from: classes10.dex */
public final class nwj implements kpj.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SendMediaFragment f7816a;

    public nwj(SendMediaFragment sendMediaFragment) {
        this.f7816a = sendMediaFragment;
    }

    @Override // com.oplus.aiunit.vision.kpj.a
    public final void a(boolean z, boolean z2, boolean z3, boolean z4) {
        SendMediaFragment sendMediaFragment = this.f7816a;
        if (sendMediaFragment.isDetached()) {
            kg8.e("SendMediaFragment", "onComplete detached", null);
            return;
        }
        sendMediaFragment.J2().b = z;
        sendMediaFragment.K2().b = z2;
        sendMediaFragment.I2().b = z3;
        sendMediaFragment.L2().b = z4;
        TextView textView = sendMediaFragment.S;
        if (textView != null) {
            String str = "";
            if (sendMediaFragment.getContext() != null && sendMediaFragment.N2()) {
                str = sendMediaFragment.getString(R$string.base_share_option_title);
                Intrinsics.checkNotNullExpressionValue(str, "getString(...)");
            }
            textView.setText(str);
        }
        sendMediaFragment.P2();
        SendMediaFragment.H2(sendMediaFragment);
        kg8.e("SendMediaFragment", "onComplete locationStatus=" + sendMediaFragment.J2() + ", shotInfoStatus=" + sendMediaFragment.K2(), null);
    }

    @Override // com.oplus.aiunit.vision.kpj.a
    public final void onCancel() {
        SendMediaFragment sendMediaFragment = this.f7816a;
        if (sendMediaFragment.isDetached()) {
            kg8.e("SendMediaFragment", "onCancel detached", null);
            return;
        }
        kg8.e("SendMediaFragment", "onCancel locationStatus=" + sendMediaFragment.J2() + ", shotInfoStatus=" + sendMediaFragment.K2(), null);
    }
}
