package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class lq7 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Bitmap $this_apply;
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lq7(zp7 zp7, Bitmap bitmap) {
        super(0);
        this.this$0 = zp7;
        this.$this_apply = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Unit unit;
        Object obj;
        bv2 bv2;
        zp7 zp7 = this.this$0;
        Bitmap bitmap = this.$this_apply;
        g5a g5a = zp7.e;
        if (g5a != null) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                Result.Companion companion = Result.Companion;
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                c7a c7a = zp7.f;
                if (c7a != null && Intrinsics.areEqual(c7a.n5(), Boolean.FALSE)) {
                    c7a.e0(ColorSpace.get(ColorSpace.Named.SRGB), bitmap);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("FastCaptureBitmapRequester", 3, null, new sq7(r0), 4);
            }
            lu2 lu2 = (lu2) zp7.k.getValue();
            if (lu2 == null) {
                kg8.H("FastCaptureBitmapRequester", 3, new uq7(zp7));
                return;
            }
            rxi rxi = zp7.c;
            StorageQuality storageQuality = rxi.e;
            int i = rxi.f9686a;
            StorageType storageType = StorageType.DISK_ONLY;
            float f = rxi.d;
            boolean z = true;
            zu2 zu2 = new zu2(i, storageType, storageQuality, 0, !((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) == 0) ? f : 0.0f, 8);
            int i2 = rxi.f9686a;
            if (m6m.j(i2) || m6m.l(i2) || m6m.h(i2)) {
                z = false;
            }
            if (z) {
                g5a.b F3 = g5a.F3();
                if (F3 != null) {
                    bv2 = F3.b(lu2, bitmap, zu2);
                    kg8.x("FastCaptureBitmapRequester", 0, new tq7(bv2, currentTimeMillis));
                    unit = Unit.INSTANCE;
                }
                bv2 = null;
                kg8.x("FastCaptureBitmapRequester", 0, new tq7(bv2, currentTimeMillis));
                unit = Unit.INSTANCE;
            } else {
                g5a.e n8 = g5a.n8();
                if (n8 != null) {
                    bv2 = n8.b(lu2, bitmap, zu2);
                    kg8.x("FastCaptureBitmapRequester", 0, new tq7(bv2, currentTimeMillis));
                    unit = Unit.INSTANCE;
                }
                bv2 = null;
                kg8.x("FastCaptureBitmapRequester", 0, new tq7(bv2, currentTimeMillis));
                unit = Unit.INSTANCE;
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.l("FastCaptureBitmapRequester", 3, "Cache ability is null when save cache.", null);
        }
    }
}
