package com.oplus.aiunit.vision;

import com.oplus.anim.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MaskKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class mac {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7096a;
    public final ArrayList b;
    public final List<Mask> c;

    public mac(List<Mask> list) {
        this.c = list;
        this.f7096a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f7096a.add(new o5k((List) list.get(i).b.b));
            this.b.add(list.get(i).c.a());
        }
    }
}
