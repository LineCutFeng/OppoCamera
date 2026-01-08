package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.mim;
import java.util.Iterator;

/* compiled from: TogetherSpringAnimationSet.kt */
/* loaded from: classes9.dex */
public final class oim implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ mim f8075a;
    public final /* synthetic */ COUISpringAnimation b;

    public oim(mim mim, COUISpringAnimation cOUISpringAnimation) {
        this.f8075a = mim;
        this.b = cOUISpringAnimation;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation<?> cOUIDynamicAnimation, boolean z, float f, float f2) {
        mim mim = this.f8075a;
        if (mim.b.decrementAndGet() == 0) {
            Iterator<mim.a> it = mim.c.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            mim.f7197a.clear();
        }
        this.b.removeEndListener(this);
    }
}
