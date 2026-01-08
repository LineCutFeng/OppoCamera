package com.oplus.sharealbum.net;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;

/* compiled from: ConnectServerException.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\rB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\bB\u0013\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XD¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/oplus/sharealbum/net/ConnectServerException;", "Ljava/lang/Exception;", "", "toString", "", "type", "I", "<init>", "()V", "", "throwable", "(Ljava/lang/Throwable;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ConnectServerException extends Exception {
    public static final a Companion = new a();
    public static final String ERROR_MESSAGE = "Cannot access the network without checking License";
    public static final String ERROR_NETWORK_MESSAGE = "Cannot access the network with network switch close";
    public static final int NETWORK_SWITCH_CLOSE = 498;
    public static final int NOT_FOUND = 404;
    public static final int NO_CHECK_LICENSE = 499;
    public static final int PUBLIC_KEY_ERROR = 222;
    public static final int REQUEST_DNS_FROM_SERVER_FAIL = 899;
    public static final int UNDEFINED = 0;
    private final int type;

    /* compiled from: ConnectServerException.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    public ConnectServerException() {
    }

    @Override // java.lang.Throwable, java.lang.Object
    public String toString() {
        return kj1.a(new StringBuilder("ConnectServerException(type="), this.type, ')');
    }

    public ConnectServerException(Throwable th) {
        super(th);
    }
}
