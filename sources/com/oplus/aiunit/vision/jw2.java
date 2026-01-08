package com.oplus.aiunit.vision;

import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jw2 implements Call$Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f6069a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Call$Callback d;

    public /* synthetic */ jw2(String str, String str2, String str3, Call$Callback call$Callback) {
        this.f6069a = str;
        this.b = str2;
        this.c = str3;
        this.d = call$Callback;
    }

    @Override // com.oplus.epona.Call$Callback
    public final void onReceive(Response response) {
        o0c.a("Epona->CallComponentInterceptor", "Caller(%s) call component(%s) action(%s) response:(%s)", this.f6069a, this.b, this.c, response);
        this.d.onReceive(response);
    }
}
