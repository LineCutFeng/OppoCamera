package com.oplus.aiunit.vision;

import java.net.DatagramSocket;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DatagramSocketClient.kt */
/* loaded from: classes11.dex */
public abstract class n65 {

    /* renamed from: a  reason: collision with root package name */
    public int f7451a;
    @JvmField
    public DatagramSocket b;
    public boolean c;

    static {
        new w0m();
    }

    public final void a() {
        DatagramSocket datagramSocket = this.b;
        if (datagramSocket != null) {
            if (datagramSocket == null) {
                Intrinsics.throwNpe();
            }
            datagramSocket.close();
        }
        this.b = null;
        this.c = false;
    }
}
