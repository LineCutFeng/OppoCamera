package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.q6d;
import com.oplus.aiunit.vision.tnb;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.b;
import com.oplus.gallery.pictureeditorpage.app.mosaic.processor.c;
import com.oplus.stdmpp.pixelatesdk.SensitiveRegion;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class fg1 implements na1.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f4117a;

    public /* synthetic */ fg1(b bVar) {
        this.f4117a = bVar;
    }

    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(Object obj) {
        Set<SensitiveRegion> set;
        b bVar = this.f4117a;
        c cVar = (c) obj;
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        qok qok = bVar.b;
        Intrinsics.checkNotNull(cVar);
        q6d q6d = (q6d) qok.b;
        q6d.getClass();
        Bitmap bitmap = cVar.f15306a;
        q6d.l0 = bitmap;
        if (!cVar.e) {
            q6d.v.post(new p6d());
        } else {
            if (q6d.m0(bitmap)) {
                q6d.d.a0(new wed(q6d.l0));
            } else {
                q6d.d.a0(null);
            }
            if (cVar.b) {
                int intValue = ((Integer) q6d.t.get(cVar.c)).intValue();
                int i = q6d.U;
                int i2 = q6d.V;
                pzl pzl = q6d.F;
                if (pzl != null) {
                    boolean isEmpty = pzl.f8759a.isEmpty();
                    ArrayList arrayList = q6d.x;
                    tnb<Integer> tnb = q6d.y;
                    if (isEmpty) {
                        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                        createBitmap.eraseColor(0);
                        q6d.e eVar = new q6d.e();
                        eVar.b = intValue;
                        arrayList.add(eVar);
                        int size = arrayList.size() - 1;
                        Integer valueOf = Integer.valueOf(size);
                        synchronized (tnb) {
                            tnb.f10430a = new tnb.a<>(valueOf, tnb.f10430a);
                        }
                        q6d.F.k(size, createBitmap);
                    }
                    q6d.e eVar2 = new q6d.e();
                    eVar2.b = intValue;
                    if (!(intValue == -1 || (set = cVar.d) == null)) {
                        eVar2.f8828a = new HashSet(set);
                    }
                    g4j j = q6d.F.peek();
                    arrayList.add(eVar2);
                    if (!(j == null || j.c == null)) {
                        int size2 = arrayList.size() - 1;
                        q6d.F.k(size2, j.c);
                        Integer valueOf2 = Integer.valueOf(size2);
                        synchronized (tnb) {
                            tnb.f10430a = new tnb.a<>(valueOf2, tnb.f10430a);
                        }
                    }
                }
            }
            q6d.X();
        }
        bVar.f = false;
        synchronized (bVar) {
            ag1 ag1 = bVar.d;
            if (ag1 != null) {
                synchronized (bVar) {
                    if (bVar.f) {
                        bVar.d = ag1;
                    } else {
                        bVar.f = true;
                        bVar.e = bVar.f15305a.d(ag1, bVar.g);
                    }
                }
            }
            bVar.d = null;
            Unit unit = Unit.INSTANCE;
        }
    }
}
