package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NormalEliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class sxa extends he1 {
    public final Context e;
    public final Size f;

    /* compiled from: NormalEliminateEntranceHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a implements d3a<fim> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ sxa f10126a;

        public a(sxa sxa) {
            this.f10126a = sxa;
        }

        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            fim fim = (fim) y2a;
            Intrinsics.checkNotNullParameter(fim, "alert");
            z2a z2a = this.f10126a.b;
            if (z2a != null) {
                z2a.a(fim.f4157a);
            }
        }
    }

    public sxa(Context context, Size size) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(size, "size");
        this.e = context;
        this.f = size;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        if (xsk.c(this.f) > 4596) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        Context context = this.e;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new fim(8, context.getResources().getString(R$string.picture3d_editor_text_eliminate_image_universal_is_too_big), new a(this));
    }
}
