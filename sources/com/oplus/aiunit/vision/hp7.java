package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FaceUtil.java */
/* loaded from: classes10.dex */
public final class hp7 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f5166a;

    public hp7(Rect rect, List<PointF> list) {
        ArrayList arrayList = new ArrayList();
        this.f5166a = arrayList;
        new RectF().set(rect);
        arrayList.addAll(list);
    }
}
