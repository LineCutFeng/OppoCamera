package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: LoadFaceStateJob.java */
/* loaded from: classes10.dex */
public final class rsb implements na1.b<wf1> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f9600a;
    public final vn6 b;

    public rsb(Context context, vn6 vn6) {
        this.f9600a = context;
        this.b = vn6;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean a() {
        if (this.f9600a == null || this.b == null) {
            return false;
        }
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.na1.b
    public final wf1 b(na1.d dVar) {
        ArrayList arrayList;
        if (dVar == null || !dVar.isCancelled()) {
            long currentTimeMillis = System.currentTimeMillis();
            Bitmap g = this.b.g();
            if (g != null) {
                g = w52.w(g, 320, false);
            }
            kg8 kg8 = kg8.f6299a;
            String valueOf = String.valueOf(System.currentTimeMillis() - currentTimeMillis);
            if (g == null) {
                return null;
            }
            faa faa = (faa) ((GalleryApplication) this.f9600a.getApplicationContext()).a(faa.class);
            if (faa == null) {
                kg8.G(3, "LoadFaceStateJob", "onRun, Cannot get FaceScanAbility: ");
                return null;
            }
            rn7 D6 = faa.D6();
            HashMap a2 = D6.a(g);
            yfa.b(D6);
            yfa.b(faa);
            ArrayList arrayList2 = new ArrayList();
            for (Rect rect : a2.keySet()) {
                arrayList2.add(new hp7(rect, (List) a2.get(rect)));
            }
            if (!arrayList2.isEmpty()) {
                wf1 wf1 = new wf1();
                wf1.b = arrayList2.size();
                int width = g.getWidth();
                int height = g.getHeight();
                HashMap hashMap = new HashMap();
                if (!arrayList2.isEmpty() && height > 0 && width > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        hp7 hp7 = (hp7) it.next();
                        if (hp7.f5166a.size() == 106) {
                            ArrayList arrayList4 = hp7.f5166a;
                            ip7 ip7 = new ip7();
                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                int i = 0;
                                while (true) {
                                    arrayList = ip7.f5587a;
                                    if (i > 16) {
                                        break;
                                    }
                                    arrayList.add((PointF) arrayList4.get(i * 2));
                                    i++;
                                }
                                for (int i2 = 33; i2 <= 63; i2++) {
                                    arrayList.add((PointF) arrayList4.get(i2 * 1));
                                }
                                for (int i3 = 84; i3 <= 103; i3++) {
                                    arrayList.add((PointF) arrayList4.get(i3 * 1));
                                }
                            }
                            arrayList3.add(ip7);
                        }
                    }
                    hashMap = null;
                }
                if (!hashMap.isEmpty()) {
                    HashMap hashMap2 = wf1.f11671a;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return wf1;
                }
            }
            kg8.e("LoadFaceStateJob", "onRun, time: " + (System.currentTimeMillis() - currentTimeMillis) + ", loadTime: " + valueOf, null);
            return null;
        }
        kg8.e("LoadFaceStateJob", "onRun, cancelled!", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.na1.b
    public final boolean onRelease() {
        return false;
    }
}
