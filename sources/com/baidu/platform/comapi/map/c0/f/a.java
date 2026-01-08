package com.baidu.platform.comapi.map.c0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.c0.a;
import com.baidu.platform.comapi.map.c0.e.b;

/* compiled from: Opt.java */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected MapController f1130a;

    public a(MapController mapController) {
        this.f1130a = mapController;
    }

    public void a(b bVar) {
    }

    public abstract void a(b bVar, Pair<a.d, a.d> pair);

    public abstract void a(b bVar, MotionEvent motionEvent);
}
