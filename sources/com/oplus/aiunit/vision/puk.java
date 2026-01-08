package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.slidingshow_page.ui.SlidingShowFragment;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlidingShowSection.kt */
@VisibleForTesting
@ExperimentalUnsignedTypes
/* loaded from: classes10.dex */
public abstract class puk {

    /* renamed from: a  reason: collision with root package name */
    public final String f8695a = "SlidingShowSection";
    public SlidingShowFragment b;

    public final SlidingShowFragment a() {
        SlidingShowFragment slidingShowFragment = this.b;
        if (slidingShowFragment != null) {
            return slidingShowFragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public String b() {
        return this.f8695a;
    }

    public abstract void c(View view);
}
