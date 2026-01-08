package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.ValueAnimator;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: MoveAnimator.kt */
@SourceDebugExtension({"SMAP\nMoveAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/MoveAnimator\n+ 2 Animator.kt\nandroidx/core/animation/AnimatorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,153:1\n95#2,14:154\n1#3:168\n1855#4,2:169\n1855#4,2:171\n*S KotlinDebug\n*F\n+ 1 MoveAnimator.kt\ncom/oplus/gallery/business_lib/timeline/diff/MoveAnimator\n*L\n63#1:154,14\n104#1:169,2\n107#1:171,2\n*E\n"})
/* loaded from: classes8.dex */
public final class q8d extends ValueAnimator {

    /* renamed from: a  reason: collision with root package name */
    public float f8863a;
    public float c;
    public float b = 1.0f;
    public final ArrayList<ValueAnimator.AnimatorUpdateListener> d = new ArrayList<>();

    public q8d() {
        addListener(new p8d(this));
        addUpdateListener(new o8d(this, 0));
    }

    @Override // android.animation.ValueAnimator
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        super.addUpdateListener(animatorUpdateListener);
        if (animatorUpdateListener != null) {
            ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList = this.d;
            if (!(!arrayList.contains(animatorUpdateListener))) {
                animatorUpdateListener = null;
            }
            if (animatorUpdateListener != null) {
                arrayList.add(animatorUpdateListener);
            }
        }
    }

    @Override // android.animation.ValueAnimator
    public final void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        super.removeUpdateListener(animatorUpdateListener);
        TypeIntrinsics.asMutableCollection(this.d).remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator
    public final void reverse() {
        Object obj;
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList;
        ArrayList<Animator.AnimatorListener> listeners = getListeners();
        ArrayList<Animator.AnimatorListener> arrayList2 = null;
        if (listeners != null) {
            obj = listeners.clone();
        } else {
            obj = null;
        }
        ArrayList<ValueAnimator.AnimatorUpdateListener> arrayList3 = this.d;
        Object clone = arrayList3.clone();
        Intrinsics.checkNotNullExpressionValue(clone, "clone(...)");
        arrayList3.clear();
        removeAllUpdateListeners();
        removeAllListeners();
        cancel();
        float f = this.b;
        float f2 = this.f8863a;
        this.b = f2;
        this.f8863a = f;
        setFloatValues(f, f2);
        float f3 = this.c;
        float f4 = 0.0f;
        if (f3 > 0.0f) {
            f4 = Math.abs(f3 - this.f8863a) / Math.abs(this.b - this.f8863a);
        }
        setCurrentFraction(f4);
        start();
        kg8.e("MoveAnimator", "reverse.currentF=" + f4 + " currentV=" + this.c + ' ' + this.f8863a + "->" + this.b + ' ', null);
        if (clone instanceof ArrayList) {
            arrayList = (ArrayList) clone;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            for (ValueAnimator.AnimatorUpdateListener animatorUpdateListener : arrayList) {
                addUpdateListener(animatorUpdateListener);
            }
        }
        if (obj instanceof ArrayList) {
            arrayList2 = (ArrayList) obj;
        }
        if (arrayList2 != null) {
            for (Animator.AnimatorListener animatorListener : arrayList2) {
                addListener(animatorListener);
            }
        }
    }
}
