package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class n9o extends Lambda implements Function0<Boolean> {
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n9o(o9o o9o) {
        super(0);
        this.this$0 = o9o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        h7a h7a = (h7a) this.this$0.c.c(h7a.class);
        boolean z = false;
        if (h7a != null) {
            try {
                Boolean l6 = h7a.l6("feature_is_support_ultra_hdr", false);
                if (l6 != null) {
                    z = l6.booleanValue();
                }
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
