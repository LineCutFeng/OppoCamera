package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MaskKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class nac {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7511a;
    public final ArrayList b;
    public final List<Mask> c;

    public nac(List<Mask> list) {
        this.c = list;
        this.f7511a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f7511a.add(list.get(i).b.a());
            this.b.add(list.get(i).c.a());
        }
    }
}
