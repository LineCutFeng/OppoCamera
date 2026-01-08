package com.oplus.gallery.searchpage.animate;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.oplus.gallery.foundation.ui.animation.BaseItemAnimator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchRecommendItemAnimator.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/searchpage/animate/SearchRecommendItemAnimator;", "Lcom/oplus/gallery/foundation/ui/animation/BaseItemAnimator;", "<init>", "()V", "searchpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SearchRecommendItemAnimator extends BaseItemAnimator {
    public static final COUIMoveEaseInterpolator s = new COUIMoveEaseInterpolator();
    public static final COUIEaseInterpolator t = new COUIEaseInterpolator();
    public static final COUIMoveEaseInterpolator u = new COUIMoveEaseInterpolator();

    public SearchRecommendItemAnimator() {
        COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = s;
        Intrinsics.checkNotNullParameter(cOUIMoveEaseInterpolator, "interpolator");
        this.h = cOUIMoveEaseInterpolator;
        c(t, 2);
        c(u, 3);
        setRemoveDuration(250);
        setMoveDuration(350);
    }
}
