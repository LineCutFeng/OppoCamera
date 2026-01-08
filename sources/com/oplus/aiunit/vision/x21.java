package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import com.oplus.gallery.router_lib.center.BaseAppInit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AppInitCenter.kt */
@SourceDebugExtension({"SMAP\nAppInitCenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppInitCenter.kt\ncom/oplus/gallery/router_lib/center/AppInitCenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1045#2:77\n1603#2,9:78\n1855#2:87\n1856#2:89\n1612#2:90\n800#2,11:91\n1#3:88\n*S KotlinDebug\n*F\n+ 1 AppInitCenter.kt\ncom/oplus/gallery/router_lib/center/AppInitCenter\n*L\n43#1:77\n45#1:78,9\n45#1:87\n45#1:89\n45#1:90\n51#1:91,11\n45#1:88\n*E\n"})
/* loaded from: classes10.dex */
public final class x21 {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArraySet<k1b> f11940a = new CopyOnWriteArraySet<>();
    public LinkedList<BaseAppInit> b = new LinkedList<>();
    public final AtomicBoolean c = new AtomicBoolean(true);

    @MainThread
    public final void a(k1b k1b) {
        boolean z;
        Intrinsics.checkNotNullParameter(k1b, "initMeta");
        String[] strArr = k1b.c;
        boolean z2 = false;
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || ArraysKt.contains(strArr, Application.getProcessName())) {
            z2 = true;
        }
        if (z2) {
            this.f11940a.add(k1b);
            this.c.set(true);
        }
    }

    @MainThread
    @VisibleForTesting(otherwise = 3)
    public final LinkedList b(Application application) {
        boolean z;
        boolean z2;
        Object obj;
        Class<?> cls;
        Intrinsics.checkNotNullParameter(application, "app");
        if (this.c.compareAndSet(true, false)) {
            q51 q51 = new q51(application);
            ArrayList arrayList = new ArrayList();
            for (k1b k1b : CollectionsKt.sortedWith(this.f11940a, new w21())) {
                Intrinsics.checkNotNull(k1b);
                String[] strArr = k1b.c;
                if (strArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || ArraysKt.contains(strArr, Application.getProcessName())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Object obj2 = null;
                if (z2) {
                    try {
                        Result.Companion companion = Result.Companion;
                        String str = k1b.f6123a;
                        if (str != null) {
                            cls = Class.forName(str);
                        } else {
                            cls = null;
                        }
                        obj = Result.m99constructorimpl(cls);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                    if (r5 != null) {
                        kg8.l("InitMeta", 3, "getClass: ", r5);
                    }
                    if (Result.m105isFailureimpl(obj)) {
                        obj = null;
                    }
                    Class cls2 = (Class) obj;
                    if (cls2 != null) {
                        obj2 = v7i.a(cls2, q51);
                    }
                }
                if (obj2 != null) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof BaseAppInit) {
                    arrayList2.add(next);
                }
            }
            this.b = new LinkedList<>(arrayList2);
        }
        return this.b;
    }
}
