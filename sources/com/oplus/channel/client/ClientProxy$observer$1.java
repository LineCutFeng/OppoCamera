package com.oplus.channel.client;

import android.database.ContentObserver;
import android.os.Handler;
import com.oplus.channel.client.utils.LogUtil;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/oplus/channel/client/ClientProxy$observer$1", "Landroid/database/ContentObserver;", "onChange", "", "selfChange", "", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class ClientProxy$observer$1 extends ContentObserver {
    final /* synthetic */ ClientProxy this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ClientProxy$observer$1(ClientProxy clientProxy, Handler handler) {
        super(handler);
        this.this$0 = clientProxy;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        String str = this.this$0.logTag;
        LogUtil.d(str, "onChange selfChange = [" + z + ']');
        this.this$0.pullAndRunCommand();
    }
}
