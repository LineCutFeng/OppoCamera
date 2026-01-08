package com.oplus.aiunit.vision;

import com.heytap.epona.Request;
import com.heytap.epona.Response;
import com.oplus.aiunit.auth.AuthCallback;
import com.oplus.aiunit.auth.AuthClient;
import java.util.function.Function;
import org.apache.commons.io.function.IOFunction;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class kw2 implements wv2, m9e, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f6491a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kw2(Object obj, Object obj2) {
        this.f6491a = obj;
        this.b = obj2;
    }

    @Override // com.oplus.aiunit.vision.m9e
    public final void a(jr4 jr4) {
        AuthClient.b((AuthCallback) this.f6491a, (AuthClient) this.b, jr4);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((IOFunction) this.f6491a).lambda$andThen$1((Function) this.b, obj);
    }

    @Override // com.oplus.aiunit.vision.wv2
    public final void onReceive(Response response) {
        Request request = (Request) this.f6491a;
        k0c.b("CallComponentInterceptor", "Component(%s).Action(%s) response : %s", request.getComponentName(), request.getActionName(), response);
        ((wv2) this.b).onReceive(response);
    }
}
