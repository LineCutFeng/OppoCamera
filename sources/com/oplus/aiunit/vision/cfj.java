package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.naive.coe.engine.NativeObject;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: Scene.java */
/* loaded from: classes4.dex */
public final class cfj {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<NativeObject> f2775a = new ArrayList<>();
    public final Object b = new Object();
    public final ThreadLocal<String> c = new ThreadLocal<>();

    public final void a() {
        synchronized (this.b) {
            Iterator<NativeObject> it = this.f2775a.iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            this.f2775a.clear();
        }
    }
}
