package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateUpdateDialogInterceptor.kt */
/* loaded from: classes10.dex */
public final class d47 extends he1 {
    public final Context e;
    public final o9a f;
    public final Lazy g = LazyKt.lazy(new c(this));
    public final Lazy h = LazyKt.lazy(new a(this));
    public final Lazy i = LazyKt.lazy(new b(this));

    /* compiled from: EliminateUpdateDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ d47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(d47 d47) {
            super(0);
            this.this$0 = d47;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e.getResources().getString(R$string.picture3d_ai_filter_update_dialog_negative);
        }
    }

    /* compiled from: EliminateUpdateDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ d47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(d47 d47) {
            super(0);
            this.this$0 = d47;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e.getResources().getString(R$string.picture3d_ai_filter_update_dialog_positive);
        }
    }

    /* compiled from: EliminateUpdateDialogInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ d47 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(d47 d47) {
            super(0);
            this.this$0 = d47;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return this.this$0.e.getResources().getString(R$string.picture3d_ai_filter_update_dialog_title);
        }
    }

    public d47(Context context, o9a o9a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(o9a, "sourceDownloader");
        this.e = context;
        this.f = o9a;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        o9a o9a = this.f;
        if (o9a.h() >= 3 || !o9a.b() || !o9a.c()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        b47 b47 = new b47(this);
        c47 c47 = new c47(this);
        ai5 ai5 = new ai5(context, (String) this.g.getValue(), null, 5, (String) this.h.getValue(), (String) this.i.getValue(), null, 0);
        ai5.i = b47;
        ai5.j = c47;
        ai5.k = null;
        ai5.l = null;
        return ai5;
    }
}
