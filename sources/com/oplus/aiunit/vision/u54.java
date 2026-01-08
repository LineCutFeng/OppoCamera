package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.function.IOPredicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class u54 implements yda, IOPredicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10648a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u54(Object obj, Object obj2) {
        this.f10648a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.yda
    public final void i() {
        kg8.H("CodecHelper", 3, new Function0((String) this.f10648a, (BitmapFactory.Options) this.b) { // from class: com.oplus.aiunit.vision.e64

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f3558a;
            public final /* synthetic */ BitmapFactory.Options b;

            {
                this.f3558a = r1;
                this.b = r2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return "getDecodeResult:err:" + que.b.a(this.f3558a) + "," + g42.a(this.b);
            }
        });
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        return ((IOPredicate) this.f10648a).lambda$or$4((IOPredicate) this.b, obj);
    }
}
