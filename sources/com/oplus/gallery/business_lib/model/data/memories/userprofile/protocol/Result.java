package com.oplus.gallery.business_lib.model.data.memories.userprofile.protocol;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes8.dex */
public final class Result extends Message<Result, a> {
    public static final ProtoAdapter<Result> ADAPTER = new b();
    public static final Integer DEFAULT_CODE = 0;
    public static final String DEFAULT_MESSAGE = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer code;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String message;

    /* loaded from: classes8.dex */
    public static final class a extends Message.Builder<Result, a> {

        /* renamed from: a  reason: collision with root package name */
        public Integer f13591a;
        public String b;

        /* renamed from: a */
        public final Result build() {
            return new Result(this.f13591a, this.b, super.buildUnknownFields());
        }
    }

    /* loaded from: classes8.dex */
    public static final class b extends ProtoAdapter<Result> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, Result.class);
        }

        public static Result a(ProtoReader protoReader) {
            a aVar = new a();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag == -1) {
                    protoReader.endMessageAndGetUnknownFields(beginMessage);
                    return aVar.build();
                } else if (nextTag == 1) {
                    aVar.f13591a = ProtoAdapter.INT32.decode(protoReader);
                } else if (nextTag != 2) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    aVar.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    aVar.b = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.squareup.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ Result decode(ProtoReader protoReader) {
            return a(protoReader);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.squareup.wire.ProtoWriter, java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final void encode(ProtoWriter protoWriter, Result result) {
            Result result2 = result;
            Integer num = result2.code;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, num);
            }
            String str = result2.message;
            if (str != null) {
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, str);
            }
            protoWriter.writeBytes(result2.unknownFields());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final int encodedSize(Result result) {
            int i;
            Result result2 = result;
            Integer num = result2.code;
            int i2 = 0;
            if (num != null) {
                i = ProtoAdapter.INT32.encodedSizeWithTag(1, num);
            } else {
                i = 0;
            }
            String str = result2.message;
            if (str != null) {
                i2 = ProtoAdapter.STRING.encodedSizeWithTag(2, str);
            }
            return result2.unknownFields().size() + i + i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final Result redact(Result result) {
            a newBuilder = result.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public Result(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Result)) {
            return false;
        }
        Result result = (Result) obj;
        if (!unknownFields().equals(result.unknownFields()) || !Internal.equals(this.code, result.code) || !Internal.equals(this.message, result.message)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = unknownFields().hashCode() * 37;
        Integer num = this.code;
        int i3 = 0;
        if (num != null) {
            i = num.hashCode();
        } else {
            i = 0;
        }
        int i4 = (hashCode + i) * 37;
        String str = this.message;
        if (str != null) {
            i3 = str.hashCode();
        }
        int i5 = i4 + i3;
        this.hashCode = i5;
        return i5;
    }

    @Override // com.squareup.wire.Message, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.code != null) {
            sb.append(", code=");
            sb.append(this.code);
        }
        if (this.message != null) {
            sb.append(", message=");
            sb.append(this.message);
        }
        StringBuilder replace = sb.replace(0, 2, "Result{");
        replace.append('}');
        return replace.toString();
    }

    public Result(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = num;
        this.message = str;
    }

    @Override // com.squareup.wire.Message
    public a newBuilder() {
        a aVar = new a();
        aVar.f13591a = this.code;
        aVar.b = this.message;
        aVar.addUnknownFields(unknownFields());
        return aVar;
    }
}
