package com.oplus.channel.client;

import com.oplus.channel.client.utils.LogUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes7.dex */
public final class ClientChannel$batchClientProxy$2 extends Lambda implements Function0<AnonymousClass1> {

    /* renamed from: a  reason: collision with root package name */
    public static final ClientChannel$batchClientProxy$2 f13263a = new ClientChannel$batchClientProxy$2();

    public ClientChannel$batchClientProxy$2() {
        super(0);
    }

    /* renamed from: a */
    public final AnonymousClass1 invoke() {
        return new IBatchClientProxy() { // from class: com.oplus.channel.client.ClientChannel$batchClientProxy$2.1
            @Override // com.oplus.channel.client.IBatchClientProxy
            public boolean batchCallback(String str, List<String> list, byte[] bArr) {
                Boolean bool;
                Object obj;
                Intrinsics.checkNotNullParameter(str, "clientName");
                Intrinsics.checkNotNullParameter(list, "callbackIds");
                Intrinsics.checkNotNullParameter(bArr, "data");
                LogUtil.d("ClientChannel", Intrinsics.stringPlus("batchCallback clientName:", str));
                Iterator<T> it = ClientChannel.INSTANCE.getClientList().iterator();
                while (true) {
                    bool = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((ClientProxy) obj).getClientName(), str)) {
                        break;
                    }
                }
                ClientProxy clientProxy = (ClientProxy) obj;
                if (clientProxy != null) {
                    bool = Boolean.valueOf(clientProxy.batchCallback(str, list, bArr));
                }
                if (bool != null) {
                    return bool.booleanValue();
                }
                LogUtil.w("ClientChannel", "batchCallback clientName:" + str + " clientProxy not found");
                return false;
            }
        };
    }
}
