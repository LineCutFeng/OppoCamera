package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.TypeEvaluator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: InterruptibleAnimator.kt */
/* loaded from: classes9.dex */
public interface p8b<T> {

    /* compiled from: InterruptibleAnimator.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.p8b */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(p8b p8b, xx0 xx0, TypeEvaluator typeEvaluator, Function1 function1, Function1 function12, l lVar, int i) {
            t8b t8b;
            if ((i & 4) != 0) {
                function1 = q8b.INSTANCE;
            }
            if ((i & 8) != 0) {
                function12 = r8b.INSTANCE;
            }
            Function1 function13 = lVar;
            if ((i & 16) != 0) {
                function13 = s8b.INSTANCE;
            }
            if ((i & 32) != 0) {
                t8b = t8b.INSTANCE;
            } else {
                t8b = null;
            }
            p8b.b(xx0, typeEvaluator, function1, function12, function13, t8b);
        }
    }

    T a();

    void b(xx0<T> xx0, TypeEvaluator<T> typeEvaluator, Function1<? super Animator, Unit> function1, Function1<? super Animator, Unit> function12, Function1<? super Animator, Unit> function13, Function1<? super Animator, Unit> function14);

    void c();

    void d();

    long e();

    void f();

    float g();
}
