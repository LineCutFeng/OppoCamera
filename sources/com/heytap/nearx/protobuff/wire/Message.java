package com.heytap.nearx.protobuff.wire;

import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.Message.a;
import com.oplus.aiunit.vision.q7i;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;

/* loaded from: classes6.dex */
public abstract class Message<M extends Message<M, B>, B extends a<M, B>> implements Serializable {
    private static final long serialVersionUID = 0;
    private final transient ProtoAdapter<M> adapter;
    transient int cachedSerializedSize = 0;
    protected transient int hashCode = 0;
    private final transient ByteString unknownFields;

    /* loaded from: classes6.dex */
    public static abstract class a<T extends Message<T, B>, B extends a<T, B>> {

        /* renamed from: a  reason: collision with root package name */
        public q7i f1549a;

        public final void a(int i, FieldEncoding fieldEncoding, Object obj) {
            if (this.f1549a == null) {
                this.f1549a = new q7i(new Buffer());
            }
            try {
                fieldEncoding.rawProtoAdapter().encodeWithTag(this.f1549a, i, obj);
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }

        public abstract T b();
    }

    public Message(ProtoAdapter<M> protoAdapter, ByteString byteString) {
        if (protoAdapter == null) {
            throw new NullPointerException("adapter == null");
        } else if (byteString != null) {
            this.adapter = protoAdapter;
            this.unknownFields = byteString;
        } else {
            throw new NullPointerException("unknownFields == null");
        }
    }

    public final ProtoAdapter<M> adapter() {
        return this.adapter;
    }

    public final void encode(OutputStream outputStream) {
        this.adapter.encode(outputStream, (OutputStream) this);
    }

    public abstract a<M, B> newBuilder();

    @Override // java.lang.Object
    public String toString() {
        return this.adapter.toString(this);
    }

    public final ByteString unknownFields() {
        ByteString byteString = this.unknownFields;
        if (byteString != null) {
            return byteString;
        }
        return ByteString.EMPTY;
    }

    public final M withoutUnknownFields() {
        a<M, B> newBuilder = newBuilder();
        newBuilder.f1549a = null;
        return newBuilder.b();
    }

    public final Object writeReplace() {
        return new b(encode(), getClass());
    }

    public final void encode(BufferedSink bufferedSink) {
        this.adapter.encode(bufferedSink, (BufferedSink) this);
    }

    public final byte[] encode() {
        return this.adapter.encode(this);
    }
}
