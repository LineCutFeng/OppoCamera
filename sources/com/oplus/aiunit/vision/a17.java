package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateImageSizeInterceptor.kt */
/* loaded from: classes10.dex */
public final class a17 extends um1<Bundle> {
    public final Context e;
    public final Size f;

    /* compiled from: EliminateImageSizeInterceptor.kt */
    /* loaded from: classes10.dex */
    public static final class a implements d3a<fim> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ a17 f1747a;

        public a(a17 a17) {
            this.f1747a = a17;
        }

        @Override // com.oplus.aiunit.vision.d3a
        public final void a(y2a y2a) {
            fim fim = (fim) y2a;
            Intrinsics.checkNotNullParameter(fim, "alert");
            z2a z2a = this.f1747a.b;
            if (z2a != null) {
                z2a.a(fim.f4157a);
            }
        }
    }

    public a17(Context context, Size size) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(size, "size");
        this.e = context;
        this.f = size;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final boolean b(vn0<Bundle> vn0) {
        Size size = this.f;
        if (xsk.d(size) < 256 || xsk.c(size) > 10800) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a3a
    public final y2a c() {
        String str;
        int c = xsk.c(this.f);
        Context context = this.e;
        if (c > 10800) {
            str = context.getString(R$string.picture3d_editor_text_eliminate_image_is_too_big);
        } else {
            str = context.getString(R$string.picture3d_editor_text_eliminate_image_is_too_small);
        }
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return new fim(2, str, new a(this));
    }
}
