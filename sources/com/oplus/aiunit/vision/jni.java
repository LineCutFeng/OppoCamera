package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.tdj;
import java.util.function.Supplier;

/* compiled from: RegionDecisionConverter.java */
/* loaded from: classes11.dex */
public final class jni implements tdj.a<ix2, String> {

    /* renamed from: a  reason: collision with root package name */
    public final gho f5967a;
    public final Context b;

    public jni(Context context, gho gho) {
        this.f5967a = gho;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.tdj.a
    public final String a(ix2 ix2) {
        boolean z;
        tdj.a aVar;
        gho gho = this.f5967a;
        if (gho == null || !gho.f4592a) {
            z = false;
        } else {
            z = true;
        }
        m0c.f("RegionDecisionConverter", new Supplier(z) { // from class: com.oplus.aiunit.vision.ini

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f5565a;

            {
                this.f5565a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return "convert, isNewBehavior: " + this.f5565a;
            }
        });
        Context context = this.b;
        if (z) {
            aVar = new hni(context, gho);
        } else {
            aVar = new wvd(context, gho);
        }
        return aVar.a(ix2);
    }
}
