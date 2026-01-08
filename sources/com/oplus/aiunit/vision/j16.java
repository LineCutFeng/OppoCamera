package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.StyleRes;
import com.oplus.aiunit.vision.an1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditDialog.kt */
/* loaded from: classes9.dex */
public final class j16 extends an1<j16> {

    /* compiled from: EditDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends an1.a<j16> {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(@StyleRes int i, Context context, @StyleRes Integer num) {
            super(i, context, num);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // com.oplus.aiunit.vision.pn1
        public final tm1 a() {
            this.f8573a.setBlurBackgroundDrawable(false);
            return new j16(this);
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(android.content.Context r3) {
            /*
                r2 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                int r1 = com.oplus.gallery.foundation.ui.R$style.SingleEdit
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                r0 = 0
                r2.<init>(r1, r3, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j16.a.<init>(android.content.Context):void");
        }
    }

    public j16(a aVar) {
        super(aVar);
    }
}
