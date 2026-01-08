package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.vyl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxTextureWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class ok9 extends Lambda implements Function0<String> {
    final /* synthetic */ Bitmap $source;
    final /* synthetic */ nk9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ok9(Bitmap bitmap, nk9 nk9) {
        super(0);
        this.$source = bitmap;
        this.this$0 = nk9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Bitmap bitmap = this.$source;
        a aVar = new Function5<Integer, Integer, vyl.b, vyl.e, Boolean, vyl>(this.this$0) { // from class: com.oplus.aiunit.vision.ok9.a
            public final vyl invoke(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z) {
                Intrinsics.checkNotNullParameter(bVar, "p2");
                Intrinsics.checkNotNullParameter(eVar, "p3");
                return ((nk9) this.receiver).g(i, i2, bVar, eVar, z);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ vyl invoke(Integer num, Integer num2, vyl.b bVar, vyl.e eVar, Boolean bool) {
                return invoke(num.intValue(), num2.intValue(), bVar, eVar, bool.booleanValue());
            }
        };
        return "[createGainmap] failed to create texture for " + bitmap + ", check error in " + aVar;
    }
}
