package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class n1h extends Lambda implements Function0<Drawable> {
    final /* synthetic */ int $iconRes;
    final /* synthetic */ m1h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1h(m1h m1h, int i) {
        super(0);
        this.this$0 = m1h;
        this.$iconRes = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Drawable invoke() {
        Drawable drawable = (Drawable) this.this$0.p.get(Integer.valueOf(this.$iconRes));
        if (drawable != null) {
            return drawable;
        }
        Context P = this.this$0.f7006a.P();
        if (P != null) {
            int i = this.$iconRes;
            m1h m1h = this.this$0;
            Drawable drawable2 = AppCompatResources.getDrawable(P, i);
            if (drawable2 != null) {
                Integer valueOf = Integer.valueOf(i);
                ConcurrentHashMap concurrentHashMap = m1h.p;
                Intrinsics.checkNotNull(drawable2);
                concurrentHashMap.put(valueOf, drawable2);
                return drawable2;
            }
        }
        return null;
    }
}
