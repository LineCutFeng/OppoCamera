package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TogetherSpringAnimationSet.kt */
/* loaded from: classes9.dex */
public final class mim {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap<String, COUISpringAnimation> f7197a = new ConcurrentHashMap<>();
    public final AtomicInteger b = new AtomicInteger(0);
    public final ArrayList<a> c = new ArrayList<>();

    /* compiled from: TogetherSpringAnimationSet.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a();

        void b();
    }

    public final void a(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        ArrayList<a> arrayList = this.c;
        if (!arrayList.contains(aVar)) {
            arrayList.add(aVar);
        }
    }

    public final void b(String str, COUISpringAnimation cOUISpringAnimation) {
        Intrinsics.checkNotNullParameter(cOUISpringAnimation, "animation");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f7197a.put(str, cOUISpringAnimation);
        cOUISpringAnimation.addEndListener(new oim(this, cOUISpringAnimation));
    }

    public final void c() {
        AtomicInteger atomicInteger = this.b;
        atomicInteger.set(0);
        Iterator<a> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        for (COUISpringAnimation cOUISpringAnimation : this.f7197a.values()) {
            cOUISpringAnimation.start();
            atomicInteger.incrementAndGet();
        }
    }
}
