package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.usercenter.accountsdk.AccountAgentWrapper;
import com.oplus.channel.client.ClientProxy;
import com.oplus.pay.opensdk.chain.a;
import okhttp3.Call;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class ls implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6892a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ls(int i, Object obj, Object obj2, Object obj3) {
        this.f6892a = i;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6892a;
        Object obj = this.b;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                ((AccountAgentWrapper) obj3).lambda$reqReSignin$0((Context) obj2, (String) obj);
                return;
            case 1:
                ClientProxy.m74processReplaceObserve$lambda24((ClientProxy) obj3, (String) obj, (byte[]) obj2);
                return;
            default:
                ms.a(obj);
                a.b((a) obj3, (Call) obj2);
                throw null;
        }
    }

    public /* synthetic */ ls(ClientProxy clientProxy, String str, byte[] bArr) {
        this.f6892a = 1;
        this.c = clientProxy;
        this.b = str;
        this.d = bArr;
    }
}
