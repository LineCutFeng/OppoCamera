package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.StyleRes;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityDialog.kt */
/* loaded from: classes9.dex */
public final class joj extends tm1<joj> {

    /* compiled from: SecurityDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pn1<joj> {
        public final COUISecurityAlertDialogBuilder e;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, @StyleRes int i) {
            super(i, context, null);
            Intrinsics.checkNotNullParameter(context, "context");
            this.e = new COUISecurityAlertDialogBuilder(context, i);
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.tm1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final joj a() {
            this.e.setBlurBackgroundDrawable(false);
            return new joj(this);
        }

        @Override // com.oplus.aiunit.vision.pn1
        public final COUIAlertDialogBuilder d() {
            return this.e;
        }
    }

    public joj(a aVar) {
        super(aVar);
    }
}
