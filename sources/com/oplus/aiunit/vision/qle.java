package com.oplus.aiunit.vision;

import android.util.Pair;
import com.oplus.aiunit.vision.jle;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qle implements haa {
    public final Pair a(String str) {
        String[] split = str.split(EventType.EventAssociationExtra.JOINT, 2);
        if (split.length < 2) {
            return null;
        }
        return new Pair(split[0].trim(), split[1].trim());
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.u.invoke$lambda$0();
    }
}
