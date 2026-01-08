package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.aiunit.vision.q91;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentFactory.kt */
/* loaded from: classes8.dex */
public final class v91 extends Lambda implements Function0<String> {
    final /* synthetic */ q91.e $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v91(q91.e eVar) {
        super(0);
        this.$it = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        q91.e eVar = this.$it;
        String str = eVar.d.c;
        String valueOf = String.valueOf(eVar.c);
        Drawable drawable = this.$it.h;
        Boolean bool = null;
        String valueOf2 = String.valueOf(drawable != null ? Integer.valueOf(drawable.hashCode()) : null);
        Drawable drawable2 = this.$it.h;
        if (drawable2 != null) {
            bool = Boolean.valueOf(xv5.c(drawable2));
        }
        String valueOf3 = String.valueOf(bool);
        StringBuilder a2 = yxh.a("[notifyDrawable] notify to drawable=", valueOf2, ", drawable=");
        a2.append(this.$it.h);
        a2.append(", dataId=");
        a2.append(str);
        a2.append(", sizeType=");
        y8b.a(a2, this.$it.b, ", dataVersion=", valueOf, ", isReleased=");
        a2.append(valueOf3);
        return a2.toString();
    }
}
