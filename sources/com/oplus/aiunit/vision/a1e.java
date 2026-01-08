package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OlivePhotoStack.kt */
/* loaded from: classes10.dex */
public final class a1e extends xl7<god, ypd> {
    public final String d = "OlivePhotoStack";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a1e(Context context) {
        super(context, "livephoto_");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.op
    public final String h() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.op
    public final Object i(Object obj, Object obj2) {
        god god = (god) obj;
        ypd ypd = (ypd) obj2;
        Intrinsics.checkNotNullParameter(ypd, "saveEntry");
        if (god != null) {
            return god;
        }
        god god2 = new god();
        god2.f4680a = ypd.f12659a;
        god2.c = ypd.b;
        return god2;
    }

    @Override // com.oplus.aiunit.vision.op
    public final Object j(Object obj, Object obj2) {
        god god = (god) obj;
        ypd ypd = (ypd) obj2;
        if (god != null) {
            return new ypd(god.f4680a, god.c);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.xl7
    public final boolean k() {
        god god = (god) c(this.c - 1);
        if (god == null) {
            kg8.e("OlivePhotoStack", "last is null, current is Initialized cache", null);
            return true;
        }
        god god2 = (god) peek();
        if (god2 == null || god2.c == god.c) {
            kg8.e("OlivePhotoStack", "olive no change occurred", null);
            return false;
        }
        kg8.e("OlivePhotoStack", "currentEntry CoverTimeMs:%" + god2.c + " different from lastEntry CoverTimeMs:" + god.c + '!', null);
        return true;
    }
}
