package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.TextView;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AlertDialog;
import com.oplus.anim.EffectiveAnimationView;
import com.support.dialog.R$id;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LoadingDialog.kt */
@SourceDebugExtension({"SMAP\nLoadingDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/LoadingDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
/* loaded from: classes9.dex */
public final class mtb extends tm1<mtb> {
    public CharSequence e;
    public EffectiveAnimationView f;
    public TextView g;

    public mtb(a aVar, CharSequence charSequence) {
        super(aVar);
        this.e = charSequence;
    }

    @Override // com.oplus.aiunit.vision.tm1
    public final void h(DialogInterface dialogInterface) {
        boolean z;
        EffectiveAnimationView effectiveAnimationView;
        super.h(dialogInterface);
        if (this.f == null) {
            AlertDialog alertDialog = this.b;
            if (alertDialog != null) {
                effectiveAnimationView = (EffectiveAnimationView) alertDialog.findViewById(R$id.progress);
            } else {
                effectiveAnimationView = null;
            }
            this.f = effectiveAnimationView;
        }
        EffectiveAnimationView effectiveAnimationView2 = this.f;
        if (effectiveAnimationView2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e("LoadingDialog", "setMaxProgress: progressBar uninit", null);
        } else if (effectiveAnimationView2 != null) {
            effectiveAnimationView2.pauseAnimation();
        }
    }

    /* renamed from: l */
    public final void k() {
        boolean z;
        TextView textView;
        EffectiveAnimationView effectiveAnimationView;
        super.k();
        if (this.f == null) {
            AlertDialog alertDialog = this.b;
            if (alertDialog != null) {
                effectiveAnimationView = (EffectiveAnimationView) alertDialog.findViewById(R$id.progress);
            } else {
                effectiveAnimationView = null;
            }
            this.f = effectiveAnimationView;
        }
        EffectiveAnimationView effectiveAnimationView2 = this.f;
        boolean z2 = true;
        if (effectiveAnimationView2 != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e("LoadingDialog", "setProgress: progressBar uninit", null);
        } else if (effectiveAnimationView2 != null) {
            if (!(!effectiveAnimationView2.isAnimating())) {
                effectiveAnimationView2 = null;
            }
            if (effectiveAnimationView2 != null) {
                effectiveAnimationView2.playAnimation();
            }
        }
        CharSequence charSequence = this.e;
        this.e = charSequence;
        if (this.g == null) {
            AlertDialog alertDialog2 = this.b;
            if (alertDialog2 != null) {
                textView = (TextView) alertDialog2.findViewById(R$id.progress_tips);
            } else {
                textView = null;
            }
            this.g = textView;
        }
        TextView textView2 = this.g;
        if (textView2 == null) {
            z2 = false;
        }
        if (!z2) {
            kg8.e("LoadingDialog", "setProcessTips: progressTips uninit", null);
        } else if (textView2 != null) {
            textView2.setText(charSequence);
        }
    }

    /* compiled from: LoadingDialog.kt */
    /* loaded from: classes9.dex */
    public static final class a extends pn1<mtb> {
        public CharSequence e;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(android.content.Context r2, boolean r3) {
            /*
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                if (r3 == 0) goto L_0x000a
                int r3 = com.support.dialog.R$style.COUIAlertDialog_Rotating_Cancelable
                goto L_0x000c
            L_0x000a:
                int r3 = com.support.dialog.R$style.COUIAlertDialog_Rotating
            L_0x000c:
                r1.<init>(r2, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mtb.a.<init>(android.content.Context, boolean):void");
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.tm1' to match base method */
        @Override // com.oplus.aiunit.vision.pn1
        public final mtb a() {
            return new mtb(this, this.e);
        }

        public final void k(int i) {
            this.e = c().getText(i);
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, @StyleRes int i) {
            super(i, context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }
}
