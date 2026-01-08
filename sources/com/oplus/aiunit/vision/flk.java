package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.aiunit.vision.m54;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.cobox.systemdependencies.config.s1;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import com.oplus.gallery.cobox.systems.shutdown.ShutdownSystem$onUpdateEntities$lambda$0$$inlined$obtain$libcobox_release$1;
import com.oplus.gallery.cobox.systems.shutdown.ShutdownSystem$onUpdateEntities$lambda$0$$inlined$obtain$libcobox_release$2;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShutdownSystem.kt */
@SourceDebugExtension({"SMAP\nShutdownSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem\n+ 2 ATrace.kt\ncom/oplus/gallery/cobox/utils/ATraceKt\n+ 3 CoboxSystemLifeEvent.kt\ncom/oplus/gallery/cobox/systemdependencies/config/CoboxSystemLifeEvent$Companion\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n41#2,3:100\n45#2:126\n191#3,2:103\n193#3,2:108\n195#3,2:114\n243#3,8:116\n198#3:125\n372#4,3:105\n375#4,4:110\n1#5:124\n*S KotlinDebug\n*F\n+ 1 ShutdownSystem.kt\ncom/oplus/gallery/cobox/systems/shutdown/ShutdownSystem\n*L\n48#1:100,3\n48#1:126\n52#1:103,2\n52#1:108,2\n52#1:114,2\n52#1:116,8\n52#1:125\n52#1:105,3\n52#1:110,4\n52#1:124\n*E\n"})
/* loaded from: classes8.dex */
public final class flk extends e6l {
    public final Lazy g = LazyKt.lazy(new elk(this));
    public final Lazy h = LazyKt.lazy(new wkk(this));
    public final Lazy i = LazyKt.lazy(new dlk(this));
    public final Lazy j = LazyKt.lazy(new xkk(this));

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public flk() {
        super("shutdown", vkk.INSTANCE);
        Intrinsics.checkNotNullParameter("shutdown", "name");
    }

    @Override // com.oplus.aiunit.vision.e6l
    public final void h(e54 e54, long j) {
        s1 E0;
        m54 m54;
        Intrinsics.checkNotNullParameter(e54, AIAskManager.KEY_QUERY);
        gj.a("Shutdown.shutdown");
        try {
            cj.e("Shutdown", new clk(j));
            i(d());
            y06 d = d();
            Intrinsics.checkNotNullParameter(d, "<this>");
            d.a().b();
            t1 t1Var = (t1) this.j.getValue();
            if (!(t1Var == null || (E0 = t1Var.E0()) == null)) {
                ReentrantLock reentrantLock = m54.e;
                reentrantLock.lock();
                LinkedHashMap linkedHashMap = m54.c;
                Object obj = linkedHashMap.get(m54.j.class);
                if (obj == null) {
                    cj.a("CoboxSystemLifeEvent", ShutdownSystem$onUpdateEntities$lambda$0$$inlined$obtain$libcobox_release$1.INSTANCE);
                    obj = new Pools.SimplePool(32);
                    linkedHashMap.put(m54.j.class, obj);
                }
                m54 m542 = (m54) ((Pools.SimplePool) obj).acquire();
                if (m542 == null) {
                    Function0 function0 = (Function0) m54.d.get(m54.j.class);
                    if (function0 != null) {
                        m54 = (m54) function0.invoke();
                    } else {
                        m54 = null;
                    }
                    if (!(m54 instanceof m54.j)) {
                        m54 = null;
                    }
                    m542 = (m54.j) m54;
                    if (m542 == null) {
                        cj.g("CoboxSystemLifeEvent", null, ShutdownSystem$onUpdateEntities$lambda$0$$inlined$obtain$libcobox_release$2.INSTANCE);
                        m542 = (m54) m54.j.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                }
                Intrinsics.checkNotNull(m542);
                m542.b.a(j);
                m54.j jVar = (m54.j) m542;
                reentrantLock.unlock();
                E0.d(jVar);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            gj.c();
        }
    }

    public final void i(y06 y06) {
        msi msi = (msi) this.i.getValue();
        if (msi == null) {
            cj.d("Shutdown", null, alk.INSTANCE, 2);
        } else {
            TaskManager taskManager = (TaskManager) this.g.getValue();
            if (taskManager == null) {
                cj.d("Shutdown", null, blk.INSTANCE, 2);
            } else {
                Set a2 = y06.b().a(zri.w);
                if (!a2.isEmpty()) {
                    taskManager.G0(TaskManager.Pipe.Rendering, false, new zkk(CollectionsKt.toList(a2), msi));
                }
            }
        }
        m71 m71 = (m71) this.h.getValue();
        if (m71 == null) {
            cj.d("Shutdown", null, ykk.INSTANCE, 2);
        } else {
            m71.W().f();
        }
    }
}
