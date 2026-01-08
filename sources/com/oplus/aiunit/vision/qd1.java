package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.oplus.aiunit.auth.AuthCallback;
import com.oplus.aiunit.auth.AuthClient;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.t40;
import java.net.URL;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class qd1 implements n9e, z9e, fel.a, IOSupplier, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8928a;

    public /* synthetic */ qd1(Object obj) {
        this.f8928a = obj;
    }

    @Override // com.oplus.aiunit.vision.n9e
    public final void a() {
        AuthClient.a((AuthCallback) this.f8928a);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((Appendable) this.f8928a).append(((Character) obj).charValue());
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Activity activity = (Activity) this.f8928a;
        Intrinsics.checkNotNullParameter(activity, "$activity");
        new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((URL) this.f8928a).openStream();
    }

    @Override // com.oplus.aiunit.vision.z9e
    public final void i(boolean z) {
        Unit unit;
        Bitmap bitmap;
        t40 t40 = (t40) this.f8928a;
        Intrinsics.checkNotNullParameter(t40, "this$0");
        if (t40.o) {
            t40.e.E(z);
            y40 c0 = t40.c0();
            if (c0 == null || (bitmap = c0.f10082a) == null) {
                unit = null;
            } else {
                hp.f0(t40, bitmap);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.H("AiIDPhotoBeautySheet", 3, new t40.e(t40));
            }
        }
    }
}
