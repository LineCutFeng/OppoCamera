package com.oplus.aiunit.vision;

import android.graphics.drawable.AnimationDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.br7;
import com.oplus.aiunit.vision.ld6;
import com.oplus.aiunit.vision.lld;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView;
import com.oppo.gallery3d.bitmap.ICameraTransBitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ar7 implements br7.a, lld.a, ld6.b, bkl {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2042a;

    public /* synthetic */ ar7(Object obj) {
        this.f2042a = obj;
    }

    public final void a(RangeBarView.SelectAreaEvent selectAreaEvent, boolean z, float f, float f2) {
        RangeBarView rangeBarView = (RangeBarView) this.f2042a;
        int i = RangeBarView.z;
        Intrinsics.checkNotNullParameter(rangeBarView, "this$0");
        Intrinsics.checkNotNullParameter(selectAreaEvent, NotificationCompat.CATEGORY_EVENT);
        RangeBarView.a aVar = rangeBarView.v;
        if (aVar != null) {
            k2e k2e = (k2e) aVar;
            OliveSection.f0.invoke$lambda$1$lambda$0(k2e.f6134a, k2e.b, selectAreaEvent, z, f, f2);
        }
    }

    @Override // com.oplus.aiunit.vision.br7.a
    public final Map b() {
        return ((ICameraTransBitmap) this.f2042a).getCameraBitmap();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return lda.b("cpc close: ", (String) this.f2042a);
    }

    @Override // com.oplus.aiunit.vision.ld6.b
    public final void onAnimationEnd() {
        uc6 uc6 = (uc6) this.f2042a;
        Intrinsics.checkNotNullParameter(uc6, "this$0");
        View view = uc6.O;
        if (view != null) {
            view.setVisibility(4);
        }
        ViewGroup viewGroup = uc6.H;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        AnimationDrawable animationDrawable = uc6.P;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
    }
}
