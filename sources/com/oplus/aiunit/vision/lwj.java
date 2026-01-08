package com.oplus.aiunit.vision;

import android.content.Context;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.sharepage.SendMediaFragment;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SendMediaFragment.kt */
@SourceDebugExtension({"SMAP\nSendMediaFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment$setupJankMonitor$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1154:1\n1#2:1155\n*E\n"})
/* loaded from: classes10.dex */
public final class lwj implements COUIBottomSheetDialog.OnAnimationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SendMediaFragment f6951a;

    public lwj(SendMediaFragment sendMediaFragment) {
        this.f6951a = sendMediaFragment;
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog.OnAnimationListener
    public final void onShowAnimationEnd() {
        Context context = this.f6951a.getContext();
        if (context != null) {
            OplusJankWrapper.b(15, context);
        }
    }
}
