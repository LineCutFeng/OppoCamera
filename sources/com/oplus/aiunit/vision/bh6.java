package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.Unit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorEliminateUIController.java */
/* loaded from: classes10.dex */
public final class bh6 implements r07 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ zg6 f2366a;

    public bh6(zg6 zg6) {
        this.f2366a = zg6;
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void a() {
        kg8.e("EditorEliminateUIController", "onCompleteAnimationEnd", null);
        y27 V = ((ug6) this.f2366a.p).V();
        if (V != null) {
            Bitmap bitmap = V.x.c;
            if (bitmap == null) {
                kg8.o("EliminateSheet", "[onCompleteAnimationEnd] result is null", null);
            } else {
                Job unused = BuildersKt__Builders_commonKt.launch$default(V.e0(), u1a.b(Dispatchers.INSTANCE), null, new k37(V, bitmap, null), 2, null);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void b(int i) {
        kg8.n("EditorEliminateUIController", "onBitmapInfoError, error code:" + i);
    }

    @Override // com.oplus.aiunit.vision.r07
    public final void c() {
        Unit unit;
        kg8.e("EditorEliminateUIController", "onPreCompleteLayerShow", null);
        y27 V = ((ug6) this.f2366a.p).V();
        if (V != null) {
            kg8.e("EliminateSheet", "[updatePreCompleteImage] currentStatus:" + V.x, null);
            v37 v37 = V.x;
            if (v37.f) {
                Bitmap bitmap = v37.c;
                if (bitmap != null) {
                    V.l0(bitmap);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.o("EliminateSheet", "[updatePreCompleteImage] result is null", null);
                }
            }
        }
    }
}
