package com.heytap.common.bean;

import androidx.webkit.ProxyConfig;
import kotlin.Metadata;

/* compiled from: DnsType.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/common/bean/DnsType;", "", "", "text", "", "value", "Ljava/lang/String;", "I", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "TYPE_LOCAL", "TYPE_HTTP", "TYPE_HTTP_ALLNET", "TYPE_DIRECT_IP", "com.heytap.nearx.common"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public enum DnsType {
    TYPE_LOCAL("local", 0),
    TYPE_HTTP(ProxyConfig.MATCH_HTTP, 1),
    TYPE_HTTP_ALLNET("http_allnet", 2),
    TYPE_DIRECT_IP("direct_ip", 3);
    
    public static final a Companion = new a();
    private final String text;
    private final int value;

    /* compiled from: DnsType.kt */
    /* loaded from: classes6.dex */
    public static final class a {
    }

    DnsType(String str, int i) {
        this.text = str;
        this.value = i;
    }

    public final String text() {
        return this.text;
    }

    public final int value() {
        return this.value;
    }
}
