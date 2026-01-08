package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.CropEffect;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectFactory.kt */
@UnstableApi
@SourceDebugExtension({"SMAP\nEffectFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectFactory.kt\ncom/oplus/gallery/business/contentloading/loader/effect/CropEffectFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
/* loaded from: classes8.dex */
public final class ky4 implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Size f6531a;
    public final Rect b;
    public final Float c;

    public ky4(Size size, Rect rect, Float f) {
        this.f6531a = size;
        this.b = rect;
        this.c = f;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Float f;
        Float f2 = null;
        Size size = this.f6531a;
        if (size == null) {
            kg8.s("CropEffectFactory", 3, null, hy4.INSTANCE, 4);
            return null;
        }
        Rect rect = this.b;
        if (rect == null) {
            kg8.s("CropEffectFactory", 3, null, iy4.INSTANCE, 4);
            return null;
        }
        Float f3 = this.c;
        if (f3 != null) {
            f3.floatValue();
            if (tgc.p(f3.floatValue())) {
                f = f3;
            } else {
                f = null;
            }
            if (f != null) {
                size = xsk.e(f.floatValue(), size);
            }
        }
        if (f3 != null) {
            f3.floatValue();
            if (tgc.p(f3.floatValue())) {
                f2 = f3;
            }
            if (f2 != null) {
                rect = xzb.h(rect, f2.floatValue());
            }
        }
        CropEffect createCropEffectFromRect = CropEffect.createCropEffectFromRect(size, 0, rect);
        kg8.c("CropEffectFactory", 3, new jy4(createCropEffectFromRect, size, rect));
        return createCropEffectFromRect;
    }
}
