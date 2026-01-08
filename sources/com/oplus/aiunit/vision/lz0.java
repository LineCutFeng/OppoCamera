package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.view.View;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimatorUtils.kt */
/* loaded from: classes8.dex */
public final class lz0 {

    /* renamed from: a  reason: collision with root package name */
    public static final LinkedHashMap f6976a = new LinkedHashMap();

    public static final void a(int i, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() != i) {
            LinkedHashMap linkedHashMap = f6976a;
            if (linkedHashMap.containsKey(view)) {
                Animator animator = (Animator) linkedHashMap.get(view);
                if (animator == null || !animator.isRunning()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    Animator animator2 = (Animator) linkedHashMap.get(view);
                    if (animator2 != null) {
                        animator2.cancel();
                    }
                    linkedHashMap.remove(view);
                }
            }
            if (i == 0) {
                view.setVisibility(0);
                view.setAlpha(0.0f);
                linkedHashMap.put(view, fz0.c(new Animator[]{fz0.a(view, "alpha", 0.0f, 1.0f, 0, 400, new COUIMoveEaseInterpolator())}, new hz0(view), new iz0(view)));
            } else if (8 == i) {
                linkedHashMap.put(view, fz0.c(new Animator[]{fz0.a(view, "alpha", 1.0f, 0.0f, 0, 400, new COUIMoveEaseInterpolator())}, new jz0(view), new kz0(view)));
            } else {
                view.setVisibility(i);
            }
        }
    }
}
