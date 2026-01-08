package com.baidu.mapsdkplatform.comapi.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.annotation.TargetApi;
import android.graphics.Point;
import android.view.animation.Interpolator;
import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.Marker;
import com.baidu.mapapi.model.LatLng;
import com.oplus.aiunit.vision.z51;

/* compiled from: BDTransformation.java */
/* loaded from: classes.dex */
public class f extends BDAnimation {

    /* renamed from: a  reason: collision with root package name */
    private Animator f891a = null;
    private long b = 0;
    private Interpolator c = null;
    private TypeEvaluator d = null;
    private Animation.AnimationListener e = null;
    private int f = 1;
    private int g = 0;
    private Object[] h;

    /* compiled from: BDTransformation.java */
    /* loaded from: classes.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (f.this.e != null) {
                f.this.e.onAnimationCancel();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (f.this.e != null) {
                f.this.e.onAnimationEnd();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            if (f.this.e != null) {
                f.this.e.onAnimationRepeat();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (f.this.e != null) {
                f.this.e.onAnimationStart();
            }
        }
    }

    /* compiled from: BDTransformation.java */
    @TargetApi(11)
    /* loaded from: classes.dex */
    public class b implements TypeEvaluator {
        public b() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f, Object obj, Object obj2) {
            LatLng latLng = (LatLng) obj;
            LatLng latLng2 = (LatLng) obj2;
            double d = latLng.longitude;
            double d2 = (double) f;
            double a2 = z51.a(latLng2.longitude, d, d2, d);
            double d3 = latLng.latitude;
            return new LatLng(z51.a(latLng2.latitude, d3, d2, d3), a2);
        }
    }

    /* compiled from: BDTransformation.java */
    @TargetApi(11)
    /* loaded from: classes.dex */
    public class c implements TypeEvaluator {
        public c() {
        }

        @Override // android.animation.TypeEvaluator
        public Object evaluate(float f, Object obj, Object obj2) {
            Point point = (Point) obj;
            Point point2 = (Point) obj2;
            int i = point.x;
            float f2 = (((float) (point2.x - i)) * f) + ((float) i);
            int i2 = point.y;
            return new Point((int) f2, (int) ((f * ((float) (point2.y - i2))) + ((float) i2)));
        }
    }

    public f(LatLng... latLngArr) {
        this.h = latLngArr;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void addAnimationListener(Animator animator) {
        if (animator != null) {
            animator.addListener(new a());
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void cancelAnimation() {
        Animator animator = this.f891a;
        if (animator != null) {
            animator.cancel();
            this.f891a = null;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void setAnimation(Marker marker, Animation animation) {
        ObjectAnimator a2 = a(marker);
        this.f891a = a2;
        addAnimationListener(a2);
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimationListener(Animation.AnimationListener animationListener) {
        this.e = animationListener;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setDuration(long j) {
        if (j < 0) {
            j = 0;
        }
        this.b = j;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setInterpolator(Interpolator interpolator) {
        this.c = interpolator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatCount(int i) {
        if (i > 0 || i == -1) {
            this.g = i;
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setRepeatMode(int i) {
        this.f = i;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setTypeEvaluator(TypeEvaluator typeEvaluator) {
        this.d = typeEvaluator;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    @TargetApi(11)
    public void startAnimation() {
        Animator animator = this.f891a;
        if (animator != null) {
            animator.start();
        }
    }

    public int a() {
        return this.f;
    }

    @TargetApi(11)
    public ObjectAnimator a(Marker marker) {
        ObjectAnimator objectAnimator;
        if (!marker.isFixed()) {
            Object[] objArr = this.h;
            if (objArr[0] instanceof LatLng) {
                TypeEvaluator typeEvaluator = this.d;
                if (typeEvaluator != null) {
                    objectAnimator = ObjectAnimator.ofObject(marker, "position", typeEvaluator, objArr);
                } else {
                    objectAnimator = ObjectAnimator.ofObject(marker, "position", new b(), this.h);
                }
            } else {
                throw new ClassCastException("BDMapSDKException: if the marker isn't fixed on screen, the parameters of Transformation must be Latlng");
            }
        } else if (this.h[0] instanceof Point) {
            objectAnimator = ObjectAnimator.ofObject(marker, "fixedScreenPosition", new c(), this.h);
        } else {
            throw new ClassCastException("BDMapSDKException: if the marker is fixed on screen, the parameters of Transformation must be android.graphics.Point");
        }
        if (objectAnimator != null) {
            objectAnimator.setRepeatCount(this.g);
            objectAnimator.setRepeatMode(a());
            objectAnimator.setDuration(this.b);
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                objectAnimator.setInterpolator(interpolator);
            }
        }
        return objectAnimator;
    }

    public f(Point... pointArr) {
        this.h = pointArr;
    }

    @Override // com.baidu.mapsdkplatform.comapi.animation.BDAnimation
    public void setAnimatorSetMode(int i) {
    }
}
