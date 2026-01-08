package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.ju4;
import com.oplus.tbl.exoplayer2.effect.GlEffect;
import com.oplus.tbl.exoplayer2.util.UnstableApi;
import com.oplus.tblplayer.processor.EdgeEffect;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EffectFactory.kt */
@UnstableApi
@SourceDebugExtension({"SMAP\nEffectFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EffectFactory.kt\ncom/oplus/gallery/business/contentloading/loader/effect/EdgeEffectFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
/* loaded from: classes8.dex */
public final class f16 implements ju4.a {

    /* renamed from: a  reason: collision with root package name */
    public final Size f3922a;
    public final Rect b;
    public final Float c;

    public f16(Size size, Rect rect, Float f) {
        this.f3922a = size;
        this.b = rect;
        this.c = f;
    }

    @Override // com.oplus.aiunit.vision.ju4.a
    public final Object a() {
        Float f;
        Float f2;
        Float f3 = null;
        Size size = this.f3922a;
        if (size == null) {
            kg8.s("EdgeEffectFactory", 3, null, c16.INSTANCE, 4);
            return null;
        }
        Rect rect = this.b;
        if (rect == null) {
            kg8.s("EdgeEffectFactory", 3, null, d16.INSTANCE, 4);
            return null;
        }
        Float f4 = this.c;
        if (f4 != null) {
            f4.floatValue();
            if (tgc.p(f4.floatValue())) {
                f2 = f4;
            } else {
                f2 = null;
            }
            if (f2 != null) {
                size = xsk.e(f2.floatValue(), size);
            }
        }
        if (f4 != null) {
            f4.floatValue();
            if (tgc.p(f4.floatValue())) {
                f = f4;
            } else {
                f = null;
            }
            if (f != null) {
                rect = xzb.h(rect, f.floatValue());
            }
        }
        int i = 16;
        if (f4 != null) {
            f4.floatValue();
            if (tgc.p(f4.floatValue())) {
                f3 = f4;
            }
            if (f3 != null) {
                i = tgc.x(((float) 16) * f3.floatValue());
            }
        }
        Rect rect2 = new Rect();
        rect2.left = RangesKt.coerceAtLeast(rect.left - i, 0);
        rect2.top = RangesKt.coerceAtLeast(rect.top - i, 0);
        rect2.right = RangesKt.coerceAtMost(rect.right + i, size.getWidth());
        rect2.bottom = RangesKt.coerceAtMost(rect.bottom + i, size.getHeight());
        GlEffect createForPresentationRect = EdgeEffect.createForPresentationRect(size, 0, rect2);
        kg8.c("EdgeEffectFactory", 3, new e16(createForPresentationRect, size, rect));
        return createForPresentationRect;
    }
}
