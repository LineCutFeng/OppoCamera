package com.oplus.tblplayer.wrapper;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes9.dex */
public final class SSLSocketFactoryWrapper extends SSLSocketFactory {
    private final SSLSocketFactory realSslSocketFactory;

    public SSLSocketFactoryWrapper(SSLSocketFactory sSLSocketFactory) {
        this.realSslSocketFactory = sSLSocketFactory;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        Socket createSocket = this.realSslSocketFactory.createSocket();
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.realSslSocketFactory.getDefaultCipherSuites();
    }

    public SSLSocketFactory getRealSslSocketFactory() {
        return this.realSslSocketFactory;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.realSslSocketFactory.getSupportedCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) {
        Socket createSocket = this.realSslSocketFactory.createSocket(socket, str, i, z);
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) {
        Socket createSocket = this.realSslSocketFactory.createSocket(str, i);
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        Socket createSocket = this.realSslSocketFactory.createSocket(str, i, inetAddress, i2);
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) {
        Socket createSocket = this.realSslSocketFactory.createSocket(inetAddress, i);
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        Socket createSocket = this.realSslSocketFactory.createSocket(inetAddress, i, inetAddress2, i2);
        if (createSocket != null) {
            return new SSLSocketWrapper(createSocket);
        }
        return null;
    }
}
