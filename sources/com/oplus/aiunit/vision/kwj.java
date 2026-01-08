package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.addon.app.OplusJankWrapper;
import com.oplus.gallery.sharepage.SendMediaFragment;
import com.oplus.gallery.sharepage.widget.ShareScrollView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: View.kt */
@SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 SendMediaFragment.kt\ncom/oplus/gallery/sharepage/SendMediaFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,432:1\n1128#2:433\n1129#2:435\n1#3:434\n*E\n"})
/* loaded from: classes10.dex */
public final class kwj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6501a;
    public final /* synthetic */ SendMediaFragment b;

    public kwj(SendMediaFragment sendMediaFragment, ShareScrollView shareScrollView) {
        this.f6501a = shareScrollView;
        this.b = sendMediaFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.b.getContext();
        if (context != null) {
            boolean z = OplusJankWrapper.f13292a;
            Intrinsics.checkNotNull(context);
            OplusJankWrapper.a(context, "ENTER_SHARE_ANIMATION", true, 15);
        }
    }
}
