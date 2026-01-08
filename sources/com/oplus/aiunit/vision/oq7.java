package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.g5a;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.abilities.caching.StorageType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FastCaptureBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class oq7 extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ zp7 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oq7(zp7 zp7) {
        super(0);
        this.this$0 = zp7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        Bitmap a2;
        zp7 zp7 = this.this$0;
        lu2 lu2 = (lu2) zp7.k.getValue();
        if (lu2 == null) {
            kg8.H("FastCaptureBitmapRequester", 3, new bq7(zp7));
        } else {
            rxi rxi = zp7.c;
            int i = rxi.f9686a;
            StorageType storageType = StorageType.MEMORY_AND_DISK;
            float f = rxi.d;
            float f2 = 0.0f;
            boolean z = true;
            if (!(f == 0.0f)) {
                f2 = f;
            }
            zu2 zu2 = new zu2(i, storageType, null, 0, f2, 12);
            g5a g5a = zp7.e;
            if (g5a != null) {
                int i2 = rxi.f9686a;
                if (m6m.j(i2) || m6m.l(i2) || m6m.h(i2)) {
                    z = false;
                }
                if (z) {
                    g5a.b F3 = g5a.F3();
                    if (F3 != null) {
                        return F3.a(lu2, zu2);
                    }
                } else {
                    g5a.e n8 = g5a.n8();
                    if (n8 != null && (a2 = n8.a(lu2, zu2)) != null) {
                        return a2;
                    }
                    g5a.b F32 = g5a.F3();
                    if (F32 != null) {
                        int i3 = m6m.h;
                        StorageType storageType2 = StorageType.MEMORY_ONLY;
                        StorageQuality storageQuality = zu2.c;
                        long j = zu2.d;
                        float f3 = zu2.e;
                        Intrinsics.checkNotNullParameter(storageType2, "inStorageType");
                        Intrinsics.checkNotNullParameter(storageQuality, "inStorageQuality");
                        Bitmap a3 = F32.a(lu2, new zu2(i3, storageType2, storageQuality, j, f3));
                        if (a3 != null) {
                            kg8.c("FastCaptureBitmapRequester", 3, new aq7(a3));
                            int i4 = zp7.i;
                            return w52.D(i4, i4, a3);
                        }
                    }
                }
            }
        }
        return null;
    }
}
