package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.vision.qpb;
import java.io.File;
import java.time.Instant;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class rw2 implements wv2, qpb.a, IOSupplier, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f9665a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rw2(Object obj, Object obj2) {
        this.f9665a = obj;
        this.b = obj2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((IOFunction) this.f9665a).lambda$andThen$3((IOFunction) this.b, obj);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return FileUtils.lambda$isFileNewer$2((File) this.f9665a, (Instant) this.b);
    }

    @Override // com.oplus.aiunit.vision.wv2
    public final void onReceive(Response response) {
        Request request = (Request) this.f9665a;
        k0c.b("CallProviderInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
        ((wv2) this.b).onReceive(response);
    }
}
