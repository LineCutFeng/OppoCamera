package com.baidu.mapsdkplatform.comapi.map.z;

import com.baidu.platform.comapi.map.InnerOverlay;
import com.baidu.platform.comapi.map.f;
import com.baidu.platform.comapi.util.JsonBuilder;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TraceInnerOverlay.java */
/* loaded from: classes.dex */
public class a extends InnerOverlay {
    private boolean d = false;
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private boolean h = true;
    private boolean i = false;
    private boolean j = false;
    public final List<f> k = new ArrayList();
    private boolean l = true;

    public a() {
        super(36);
    }

    public boolean a(f fVar) {
        synchronized (this.k) {
            if (this.k.contains(fVar)) {
                return false;
            }
            boolean add = this.k.add(fVar);
            this.l = add;
            return add;
        }
    }

    public void b(boolean z) {
        this.h = z;
    }

    public boolean c() {
        return this.j;
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void clear() {
        this.i = false;
        this.j = false;
        synchronized (this.k) {
            this.k.clear();
        }
        super.clear();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public String getData() {
        if (this.l) {
            synchronized (this.k) {
                if (this.k.size() == 0) {
                    return "";
                }
                JsonBuilder jsonBuilder = new JsonBuilder();
                jsonBuilder.object();
                if (this.j) {
                    jsonBuilder.key("statuschange").value(1);
                    jsonBuilder.key("onpause").value(this.i ? 1 : 0);
                    jsonBuilder.endObject();
                    setData(jsonBuilder.getJson());
                    this.l = false;
                    return super.getData();
                }
                jsonBuilder.key("dataset").arrayValue();
                for (f fVar : this.k) {
                    jsonBuilder.objectValue(fVar.a());
                }
                jsonBuilder.endArrayValue();
                jsonBuilder.key("startValue").value(0);
                jsonBuilder.key("endValue").value(1);
                if (this.d) {
                    jsonBuilder.key("isNeedRouteAnimate").value(1);
                    jsonBuilder.key(AIAskManager.TRACE_EVENT_KEY_DURATION_TIME).value(this.e);
                    jsonBuilder.key("delayTime").value(this.f);
                    jsonBuilder.key("easingCurve").value(this.g);
                    this.d = false;
                } else {
                    jsonBuilder.key("isNeedRouteAnimate").value(0);
                    jsonBuilder.key(AIAskManager.TRACE_EVENT_KEY_DURATION_TIME).value(0);
                    jsonBuilder.key("delayTime").value(0);
                    jsonBuilder.key("easingCurve").value(0);
                }
                if (this.h) {
                    jsonBuilder.key("isRotateWhenTrack").value(1);
                } else {
                    jsonBuilder.key("isRotateWhenTrack").value(0);
                }
                jsonBuilder.endObject();
                setData(jsonBuilder.getJson());
                this.l = false;
            }
        }
        return super.getData();
    }

    @Override // com.baidu.platform.comapi.map.InnerOverlay
    public void setData(String str) {
        super.setData(str);
        this.l = true;
    }

    public boolean b() {
        return this.i;
    }

    public void c(boolean z) {
        this.j = z;
    }

    public void a() {
        this.l = true;
        UpdateOverlay();
    }

    public void a(boolean z, int i, int i2, int i3) {
        this.d = z;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    public void a(boolean z) {
        this.i = z;
    }
}
