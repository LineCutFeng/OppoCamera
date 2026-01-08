package com.oplus.aiunit.vision;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPagePreTransitionController.kt */
/* loaded from: classes8.dex */
public final class tlh {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f10406a;
    public final Bundle b;
    public final qlc c;
    public final Drawable d;

    public tlh(Intent intent, Bundle bundle, qlc qlc, f5m f5m) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(f5m, "thumbnail");
        this.f10406a = intent;
        this.b = bundle;
        this.c = qlc;
        this.d = f5m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tlh)) {
            return false;
        }
        tlh tlh = (tlh) obj;
        if (Intrinsics.areEqual(this.f10406a, tlh.f10406a) && Intrinsics.areEqual(this.b, tlh.b) && Intrinsics.areEqual(this.c, tlh.c) && Intrinsics.areEqual(this.d, tlh.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = (this.b.hashCode() + (this.f10406a.hashCode() * 31)) * 31;
        qlc qlc = this.c;
        if (qlc == null) {
            i = 0;
        } else {
            i = qlc.hashCode();
        }
        return this.d.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        return "PreTransitionStartInfo(intent=" + this.f10406a + ", bundle=" + this.b + ", mediaItem=" + this.c + ", thumbnail=" + this.d + ')';
    }
}
