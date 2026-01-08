package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.os.Message;
import com.oplus.aiunit.vision.izl;
import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class g88 extends Lambda implements Function1<Message, Unit> {
    final /* synthetic */ i88 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g88(i88 i88) {
        super(1);
        this.this$0 = i88;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Message message) {
        invoke(message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: finally extract failed */
    public final void invoke(Message message) {
        Intrinsics.checkNotNullParameter(message, "it");
        i88 i88 = this.this$0;
        Collection<d> values = ((ConcurrentHashMap) i88.j.getValue()).values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        for (d dVar : values) {
            dVar.l();
        }
        ((ConcurrentHashMap) i88.j.getValue()).clear();
        Collection<d> values2 = i88.h().values();
        Intrinsics.checkNotNullExpressionValue(values2, "<get-values>(...)");
        for (d dVar2 : values2) {
            dVar2.l();
        }
        i88.h().clear();
        Map<String, io0> map = i88.d.f5970a;
        for (Map.Entry<String, io0> entry : map.entrySet()) {
            io0 value = entry.getValue();
            IPluginFuncDelegate iPluginFuncDelegate = value.b;
            yn0 yn0 = value.d;
            iPluginFuncDelegate.onUnbindGL(yn0);
            iPluginFuncDelegate.release();
            yn0.w();
        }
        map.clear();
        se8 se8 = i88.e;
        se8.getClass();
        kg8.c("Editor#GLEngine", 3, ze8.INSTANCE);
        se8.l = false;
        int i = se8.g;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        se8.g = -1;
        k89 k89 = se8.f9870a;
        izl izl = k89.f6216a;
        ReentrantLock reentrantLock = izl.b;
        reentrantLock.lock();
        LinkedHashMap linkedHashMap = izl.e;
        try {
            for (izl.l lVar : CollectionsKt.flatten(linkedHashMap.values())) {
                Intrinsics.checkNotNull(lVar);
                izl.d(lVar);
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = izl.f;
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                izl.l lVar2 = (izl.l) it.next();
                Intrinsics.checkNotNull(lVar2);
                izl.d(lVar2);
            }
            izl.c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                ((Queue) entry2.getValue()).clear();
            }
            linkedHashMap.clear();
            concurrentLinkedQueue.clear();
            izl.g("[cleanup]");
            izl.e();
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            k89.b.clear();
            je8 je8 = se8.c;
            if (je8.e) {
                cf8 cf8 = se8.b;
                if (cf8 != null) {
                    cf8.c();
                }
                je8.a();
                xh2 xh2 = se8.d;
                ReentrantLock reentrantLock2 = xh2.c;
                reentrantLock2.lock();
                try {
                    xh2.f12118a.unregisterComponentCallbacks(xh2.d);
                    xh2.a();
                    reentrantLock2.unlock();
                    x4k x4k = se8.e;
                    t3n t3n = x4k.b;
                    if (t3n != null) {
                        t3n.d = true;
                        t3n.b.a();
                        t3n.c.c();
                        GLES20.glDeleteProgram(t3n.a().f11555a);
                    }
                    iv4 iv4 = x4k.c;
                    if (iv4 != null) {
                        iv4.d = true;
                        iv4.b.a();
                        GLES20.glDeleteProgram(((w4k) iv4.f5644a.getValue()).f11555a);
                        iv4.c.c();
                    }
                    ru8 ru8 = x4k.d;
                    if (ru8 != null) {
                        ru8.d = true;
                        ru8.b.a();
                        GLES20.glDeleteProgram(ru8.a().f11555a);
                        ru8.c.c();
                    }
                    ask ask = x4k.e;
                    if (ask != null) {
                        ask.d = true;
                        ask.b.a();
                        GLES20.glDeleteProgram(((w4k) ask.f2063a.getValue()).f11555a);
                        ask.c.c();
                    }
                    se8.f.destroy();
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            }
            uh1 uh1 = (uh1) this.this$0.f5386a;
            uh1.getClass();
            kg8.b("Editor#AvPipelineScheduler", 3, "[onFrameRenderReleased]");
            uh1.f();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
