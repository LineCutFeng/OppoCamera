package com.oplus.tblplayer.wrapper;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.SocketFactory;

/* loaded from: classes9.dex */
public final class SocketFactoryWrapper extends SocketFactory {
    private final SocketFactory realSocketFactory;

    public SocketFactoryWrapper(SocketFactory socketFactory) {
        this.realSocketFactory = socketFactory;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        Socket createSocket = this.realSocketFactory.createSocket();
        if (createSocket != null) {
            return new SocketWrapper(createSocket);
        }
        return null;
    }

    public SocketFactory getRealSocketFactory() {
        return this.realSocketFactory;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        Socket createSocket = this.realSocketFactory.createSocket(str, i);
        if (createSocket != null) {
            return new SocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        Socket createSocket = this.realSocketFactory.createSocket(str, i, inetAddress, i2);
        if (createSocket != null) {
            return new SocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        Socket createSocket = this.realSocketFactory.createSocket(inetAddress, i);
        if (createSocket != null) {
            return new SocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        Socket createSocket = this.realSocketFactory.createSocket(inetAddress, i, inetAddress2, i2);
        if (createSocket != null) {
            return new SocketWrapper(createSocket);
        }
        return null;
    }
}
