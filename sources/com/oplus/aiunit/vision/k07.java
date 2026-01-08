package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.CropEffect;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EffectFactory.kt */
@UnstableApi
@SourceDebugExtension({"SMAP\nEffectFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectFactory.kt\ncom/oplus/gallery/business/contentloading/loader/effect/EisCropEffectFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
/* loaded from: classes8.dex */
public final class k07 implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Float f6107a;
    public final List<Integer> b;
    public final List<Integer> c;
    public final int d;

    public k07(l07 l07, Float f) {
        List<Integer> list;
        int i;
        Integer e;
        this.f6107a = f;
        List<Integer> list2 = null;
        if (l07 != null) {
            list = l07.f();
        } else {
            list = null;
        }
        this.b = list;
        this.c = l07 != null ? l07.a() : list2;
        if (l07 == null || (e = l07.e()) == null) {
            i = 0;
        } else {
            i = e.intValue();
        }
        this.d = i;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Size size;
        Rect rect;
        Float f;
        Float f2 = null;
        List<Integer> list = this.b;
        if (list == null) {
            size = null;
        } else if (list.size() != 2) {
            kg8.s("EisCropEffectFactory", 3, null, new j07(list), 4);
            return null;
        } else {
            size = new Size(list.get(0).intValue(), list.get(1).intValue());
        }
        List<Integer> list2 = this.c;
        if (list2 == null) {
            rect = null;
        } else if (list2.size() != 4) {
            kg8.s("EisCropEffectFactory", 3, null, new i07(list2), 4);
            return null;
        } else {
            rect = new Rect();
            rect.left = list2.get(0).intValue();
            rect.top = list2.get(1).intValue();
            rect.right = list2.get(2).intValue();
            rect.bottom = list2.get(3).intValue();
        }
        if (size == null) {
            kg8.s("EisCropEffectFactory", 3, null, f07.INSTANCE, 4);
            return null;
        } else if (rect == null) {
            kg8.s("EisCropEffectFactory", 3, null, g07.INSTANCE, 4);
            return null;
        } else {
            Float f3 = this.f6107a;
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
            CropEffect createCropEffectFromRect = CropEffect.createCropEffectFromRect(size, this.d, rect);
            kg8.c("EisCropEffectFactory", 3, new h07(createCropEffectFromRect, size, this, rect));
            return createCropEffectFromRect;
        }
    }
}
