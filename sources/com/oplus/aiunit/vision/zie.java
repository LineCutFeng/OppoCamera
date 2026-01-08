package com.oplus.aiunit.vision;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* compiled from: OrderedDataOutputStream.java */
/* loaded from: classes9.dex */
public final class zie extends FilterOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ByteBuffer f13015a = ByteBuffer.allocate(4);

    public zie(OutputStream outputStream) {
        super(outputStream);
    }

    public final void a(int i) {
        ByteBuffer byteBuffer = this.f13015a;
        byteBuffer.rewind();
        byteBuffer.putInt(i);
        ((FilterOutputStream) this).out.write(byteBuffer.array());
    }

    public final void c(short s) {
        ByteBuffer byteBuffer = this.f13015a;
        byteBuffer.rewind();
        byteBuffer.putShort(s);
        ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
    }
}
