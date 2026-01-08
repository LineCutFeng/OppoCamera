package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateModelInstallDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class s17 extends he1 {
    public final Context e;
    public final o9a f;
    public final lt5 g;
    public final Lazy h = LazyKt.lazy(new a(this));
    public boolean i;

    /* compiled from: EliminateModelInstallDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ s17 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s17 s17) {
            super(0);
            this.this$0 = s17;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e.getResources().getString(R$string.picture3d_ai_filter_dialog_install_title);
        }
    }

    public s17(Context context, o9a o9a, lt5 lt5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(o9a, "sourceDownloader");
        Intrinsics.checkNotNullParameter(lt5, "downloadObserver");
        this.e = context;
        this.f = o9a;
        this.g = lt5;
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void a(ofi ofi, y2a y2a, z2a z2a, vn0 vn0) {
        Intrinsics.checkNotNullParameter(ofi, "next");
        Intrinsics.checkNotNullParameter(y2a, "alert");
        super.a(ofi, y2a, z2a, vn0);
        this.g.b = new r17(y2a, this);
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (vn0 == null || vn0.b != 6) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        q8j q8j = new q8j();
        w5j w5j = new w5j(context, (String) this.h.getValue(), 7, false);
        w5j.f = null;
        w5j.g = null;
        w5j.h = q8j;
        return w5j;
    }

    @Override // com.oplus.aiunit.vision.um1, com.oplus.aiunit.vision.a3a
    public final void destroy() {
        this.g.f6910a = null;
        this.i = true;
    }
}
