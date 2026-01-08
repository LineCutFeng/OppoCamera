package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimatorProcessor.kt */
@SourceDebugExtension({"SMAP\nAnimatorProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatorProcessor.kt\ncom/oplus/gallery/videoeditorpage/video/business/animator/AnimatorProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,567:1\n215#2,2:568\n215#2,2:572\n1855#3,2:570\n1855#3,2:574\n1855#3,2:576\n1855#3,2:578\n*S KotlinDebug\n*F\n+ 1 AnimatorProcessor.kt\ncom/oplus/gallery/videoeditorpage/video/business/animator/AnimatorProcessor\n*L\n208#1:568,2\n250#1:572,2\n227#1:570,2\n281#1:574,2\n215#1:576,2\n258#1:578,2\n*E\n"})
/* loaded from: classes11.dex */
public final class cz0 {
    public static boolean f;
    public static boolean g;
    public static boolean k;
    public static boolean l;

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> f3051a = new HashMap<>();
    public static final HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationUpdateListener> b = new HashMap<>();
    public static final ConcurrentHashMap<Integer, COUISpringAnimation> c = new ConcurrentHashMap<>();
    public static int d = -1;
    public static int e = -1;
    public static final ConcurrentHashMap<Integer, COUISpringAnimation> h = new ConcurrentHashMap<>();
    public static final ArrayList<Function0<Unit>> i = new ArrayList<>();
    public static final ArrayList<Function0<Unit>> j = new ArrayList<>();
    public static final a m = new a();
    public static final ConcurrentHashMap<Integer, List<jy0>> n = new ConcurrentHashMap<>();
    public static final Handler o = new Handler(Looper.getMainLooper());

    /* compiled from: AnimatorProcessor.kt */
    /* loaded from: classes11.dex */
    public static final class a implements qbe {

        /* compiled from: AnimatorProcessor.kt */
        /* renamed from: com.oplus.aiunit.vision.cz0$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0142a extends Lambda implements Function0<String> {
            public static final C0142a INSTANCE = new C0142a();

            public C0142a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("isAnimRunning: ");
                sb.append(cz0.k || cz0.l);
                sb.append(", flagExit:");
                sb.append(cz0.k);
                sb.append(", flagEnter:");
                sb.append(cz0.l);
                return sb.toString();
            }
        }

        @Override // com.oplus.aiunit.vision.qbe
        public final boolean a(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "ev");
            kg8.c("AnimatorProcessor", 3, C0142a.INSTANCE);
            if (cz0.k || cz0.l) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: AnimatorProcessor.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startEnterAnim]: size: " + cz0.h.size();
        }
    }

    /* compiled from: AnimatorProcessor.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(0);
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startExitAnim]: size: " + this.$size;
        }
    }

    public static void a(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "func");
        i.add(function0);
    }

    public static COUISpringAnimation b(View view, boolean z) {
        float f2;
        float f3;
        if (z) {
            f2 = 0.25f;
        } else {
            f2 = 0.3f;
        }
        float f4 = 1.0f;
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = 1.0f;
        }
        if (!z) {
            f4 = 0.0f;
        }
        COUISpringAnimation startValue = new COUISpringAnimation(view, COUIDynamicAnimation.ALPHA, f3).setStartVelocity(0.0f).setSpring(new COUISpringForce().setBounce(0.0f).setResponse(f2).setFinalPosition(f3)).setStartValue(f4);
        Intrinsics.checkNotNull(startValue);
        return startValue;
    }

    public static void c(View view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConcurrentHashMap<Integer, COUISpringAnimation> concurrentHashMap = h;
        if (!concurrentHashMap.containsKey(Integer.valueOf(view.getId()))) {
            concurrentHashMap.put(Integer.valueOf(view.getId()), b(view, z));
        } else if (z2) {
            concurrentHashMap.remove(Integer.valueOf(view.getId()));
            concurrentHashMap.put(Integer.valueOf(view.getId()), b(view, z));
        }
    }

    public static void d(View view, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConcurrentHashMap<Integer, COUISpringAnimation> concurrentHashMap = c;
        if (!concurrentHashMap.containsKey(Integer.valueOf(view.getId()))) {
            concurrentHashMap.put(Integer.valueOf(view.getId()), b(view, z));
        } else if (z2) {
            concurrentHashMap.remove(Integer.valueOf(view.getId()));
            concurrentHashMap.put(Integer.valueOf(view.getId()), b(view, z));
        }
    }

    public static void e() {
        kg8.c("AnimatorProcessor", 3, b.INSTANCE);
        boolean z = f;
        ConcurrentHashMap<Integer, COUISpringAnimation> concurrentHashMap = h;
        if (z) {
            f = false;
            concurrentHashMap.remove(Integer.valueOf(d));
        }
        if (g) {
            g = false;
            concurrentHashMap.remove(Integer.valueOf(e));
        }
        int size = concurrentHashMap.size();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        l = true;
        if (size != 0) {
            for (Map.Entry<Integer, COUISpringAnimation> entry : concurrentHashMap.entrySet()) {
                COUISpringAnimation value = entry.getValue();
                value.cancel();
                bz0 bz0 = new COUIDynamicAnimation.OnAnimationEndListener(size, intRef) { // from class: com.oplus.aiunit.vision.bz0
                    public final /* synthetic */ int b;
                    public final /* synthetic */ Ref.IntRef c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f2, float f3) {
                        COUISpringAnimation cOUISpringAnimation = COUISpringAnimation.this;
                        Intrinsics.checkNotNullParameter(cOUISpringAnimation, "$animation");
                        Ref.IntRef intRef2 = this.c;
                        Intrinsics.checkNotNullParameter(intRef2, "$index");
                        HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
                        cOUISpringAnimation.removeEndListener(hashMap.get(cOUISpringAnimation));
                        hashMap.remove(cOUISpringAnimation);
                        if (this.b == intRef2.element) {
                            cz0.l = false;
                            ArrayList<Function0<Unit>> arrayList = cz0.j;
                            Iterator<Function0<Unit>> it = arrayList.iterator();
                            while (it.hasNext()) {
                                it.next().invoke();
                            }
                            arrayList.clear();
                            cz0.h.clear();
                        }
                        intRef2.element++;
                    }
                };
                f3051a.put(value, bz0);
                value.addEndListener(bz0);
                value.start();
            }
            return;
        }
        l = false;
        ArrayList<Function0<Unit>> arrayList = j;
        Iterator<Function0<Unit>> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        arrayList.clear();
    }

    public static void f(Pair pair, Pair pair2, boolean z) {
        Intrinsics.checkNotNullParameter(pair, "showTrack");
        Intrinsics.checkNotNullParameter(pair2, "showSubMenu");
        boolean z2 = !z;
        ConcurrentHashMap<Integer, COUISpringAnimation> concurrentHashMap = c;
        if (concurrentHashMap.get(Integer.valueOf(d)) != null && !z2 && ((Boolean) pair.getFirst()).booleanValue() && ((Boolean) pair.getSecond()).booleanValue()) {
            concurrentHashMap.remove(Integer.valueOf(d));
            f = true;
        }
        if (concurrentHashMap.get(Integer.valueOf(e)) != null && !z2 && ((Boolean) pair2.getFirst()).booleanValue() && ((Boolean) pair2.getSecond()).booleanValue()) {
            concurrentHashMap.remove(Integer.valueOf(e));
            g = true;
        }
        int size = concurrentHashMap.size();
        kg8.c("AnimatorProcessor", 3, new c(size));
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 1;
        k = true;
        l = z;
        if (size != 0) {
            for (Map.Entry<Integer, COUISpringAnimation> entry : concurrentHashMap.entrySet()) {
                COUISpringAnimation value = entry.getValue();
                value.cancel();
                zy0 zy0 = new COUIDynamicAnimation.OnAnimationEndListener(size, intRef) { // from class: com.oplus.aiunit.vision.zy0
                    public final /* synthetic */ int b;
                    public final /* synthetic */ Ref.IntRef c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z3, float f2, float f3) {
                        COUISpringAnimation cOUISpringAnimation = COUISpringAnimation.this;
                        Intrinsics.checkNotNullParameter(cOUISpringAnimation, "$animation");
                        Ref.IntRef intRef2 = this.c;
                        Intrinsics.checkNotNullParameter(intRef2, "$index");
                        HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationEndListener> hashMap = cz0.f3051a;
                        cOUISpringAnimation.removeEndListener(hashMap.get(cOUISpringAnimation));
                        hashMap.remove(cOUISpringAnimation);
                        if (this.b == intRef2.element) {
                            cz0.k = false;
                            ArrayList<Function0<Unit>> arrayList = cz0.i;
                            Iterator<Function0<Unit>> it = arrayList.iterator();
                            while (it.hasNext()) {
                                it.next().invoke();
                            }
                            arrayList.clear();
                            cz0.c.clear();
                        }
                        intRef2.element++;
                    }
                };
                f3051a.put(value, zy0);
                value.addEndListener(zy0);
                az0 az0 = new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.az0
                    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                        COUISpringAnimation cOUISpringAnimation = COUISpringAnimation.this;
                        Intrinsics.checkNotNullParameter(cOUISpringAnimation, "$animation");
                        if (f2 <= 0.3f) {
                            cOUISpringAnimation.skipToEnd();
                            HashMap<COUISpringAnimation, COUIDynamicAnimation.OnAnimationUpdateListener> hashMap = cz0.b;
                            cOUISpringAnimation.removeUpdateListener(hashMap.get(cOUISpringAnimation));
                            hashMap.remove(cOUISpringAnimation);
                        }
                    }
                };
                b.put(value, az0);
                value.addUpdateListener(az0);
                value.start();
            }
            return;
        }
        k = false;
        ArrayList<Function0<Unit>> arrayList = i;
        Iterator<Function0<Unit>> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        arrayList.clear();
    }
}
