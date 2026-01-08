package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseCompletionAbility.kt */
/* loaded from: classes9.dex */
public abstract class eo1 implements f7a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3779a;
    public final mfb b;

    public eo1(Context context, qfb qfb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qfb, "keywordCacheManager");
        this.f3779a = context;
        this.b = qfb.d;
    }

    @Override // com.oplus.aiunit.vision.f7a
    public List a(Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        return c(str);
    }

    public final wij d(String str) {
        int i;
        Intrinsics.checkNotNullParameter(str, AIAskManager.KEY_QUERY);
        wij wij = new wij(this.f3779a);
        switch (b()) {
            case 1:
            case 2:
                i = 16;
                break;
            case 3:
                i = 32;
                break;
            case 4:
                i = 8;
                break;
            case 5:
                i = 2;
                break;
            case 6:
                i = 4;
                break;
            case 7:
                i = 1024;
                break;
            default:
                i = -1;
                break;
        }
        wij.a(i, str);
        r65 r65 = wij.d;
        v48 v48 = r65.e;
        mfb mfb = this.b;
        v48.f11098a = mfb;
        r65.f.b = mfb;
        return wij;
    }

    public final boolean equals(Object obj) {
        eo1 eo1;
        boolean z = obj instanceof eo1;
        if (!z) {
            return false;
        }
        if (z) {
            eo1 = (eo1) obj;
        } else {
            eo1 = null;
        }
        if (eo1 == null || b() != eo1.b()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3779a.hashCode() * 31);
    }
}
