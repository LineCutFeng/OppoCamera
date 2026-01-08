package com.baidu.mapapi.animation;

import android.view.animation.Interpolator;
import com.baidu.mapsdkplatform.comapi.animation.BDAnimation;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* loaded from: classes.dex */
public abstract class Animation {

    /* renamed from: a  reason: collision with root package name */
    RepeatMode f579a;
    int b;
    public BDAnimation bdAnimation;
    public BmAnimation bmAnimation;
    long c;

    /* loaded from: classes.dex */
    public interface AnimationListener {
        void onAnimationCancel();

        void onAnimationEnd();

        void onAnimationRepeat();

        void onAnimationStart();
    }

    /* loaded from: classes.dex */
    public enum RepeatMode {
        RESTART,
        REVERSE
    }

    public abstract void cancel();

    public long getDuration() {
        return this.c;
    }

    public int getRepeatCount() {
        return this.b;
    }

    public RepeatMode getRepeatMode() {
        return this.f579a;
    }

    public abstract void setAnimationListener(AnimationListener animationListener);

    public abstract void setDuration(long j);

    public abstract void setInterpolator(Interpolator interpolator);
}
