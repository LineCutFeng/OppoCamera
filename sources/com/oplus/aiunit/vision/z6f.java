package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBottomMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class z6f extends Lambda implements Function0<Drawable> {
    final /* synthetic */ int $iconRes;
    final /* synthetic */ y6f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z6f(y6f y6f, int i) {
        super(0);
        this.this$0 = y6f;
        this.$iconRes = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Drawable invoke() {
        Drawable drawable = (Drawable) this.this$0.k.get(Integer.valueOf(this.$iconRes));
        if (drawable != null) {
            return drawable;
        }
        Context P = this.this$0.f12427a.P();
        if (P != null) {
            int i = this.$iconRes;
            y6f y6f = this.this$0;
            Drawable drawable2 = AppCompatResources.getDrawable(P, i);
            if (drawable2 != null) {
                Integer valueOf = Integer.valueOf(i);
                ConcurrentHashMap concurrentHashMap = y6f.k;
                Intrinsics.checkNotNull(drawable2);
                concurrentHashMap.put(valueOf, drawable2);
                return drawable2;
            }
        }
        return null;
    }
}
