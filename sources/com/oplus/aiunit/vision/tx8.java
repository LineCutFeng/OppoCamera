package com.oplus.aiunit.vision;

import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class tx8 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10565a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tx8(Object obj, int i) {
        this.f10565a = i;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f10565a;
        Object obj = this.b;
        switch (i) {
            case 0:
                float[] fArr = (float[]) obj;
                return String.format("[scrollImageBack] spring back to [%f, %f]", Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
            case 1:
                return GalleryOpenProvider.Y((Integer) obj);
            case 2:
                zg6 zg6 = (zg6) obj;
                if (zg6.U != EliminateType.PASSERBY) {
                    zg6.R.d();
                }
                return null;
            default:
                avh avh = (avh) obj;
                mh.a(avh.b.v0());
                mh.d(avh.b.v0());
                mh.b(avh.b.v0());
                return null;
        }
    }
}
