package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.watermark.data.Const;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingRecord.kt */
/* loaded from: classes10.dex */
public final class bee {
    public static final int a(yde yde, boolean z) {
        Intrinsics.checkNotNullParameter(yde, "<this>");
        String e = yde.e();
        AvEffect.k0.f14113a.getClass();
        if (!Intrinsics.areEqual(e, AvEffect.k0.b)) {
            AvEffect.c0.f14097a.getClass();
            if (Intrinsics.areEqual(e, AvEffect.c0.b)) {
                return 4;
            }
            AvEffect.j0.f14111a.getClass();
            if (!Intrinsics.areEqual(e, AvEffect.j0.b)) {
                AvEffect.c.f14096a.getClass();
                if (!Intrinsics.areEqual(e, AvEffect.c.b)) {
                    AvEffect.t.f14121a.getClass();
                    if (!Intrinsics.areEqual(e, AvEffect.t.b)) {
                        AvEffect.z.f14127a.getClass();
                        if (Intrinsics.areEqual(e, AvEffect.z.b)) {
                            return 6;
                        }
                        AvEffect.a0.f14093a.getClass();
                        if (Intrinsics.areEqual(e, AvEffect.a0.b)) {
                            return 7;
                        }
                        AvEffect.v.f14123a.getClass();
                        if (Intrinsics.areEqual(e, AvEffect.v.b)) {
                            return 8;
                        }
                        return 0;
                    } else if (z) {
                        return 3;
                    } else {
                        return 0;
                    }
                } else if (z) {
                    return 2;
                } else {
                    return 0;
                }
            } else if (z) {
                return 1;
            } else {
                return 0;
            }
        } else if (Intrinsics.areEqual(yde.d().get(Constants.GLOBAL_KEY_EXECUTE_COMMAND), Const.CMD_WATERMARK_REMOVE)) {
            return 5;
        } else {
            return 0;
        }
    }
}
