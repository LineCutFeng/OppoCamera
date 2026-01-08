package com.oplus.gallery.business_lib.model.data.memories.userprofile.protocol;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.wdo;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes8.dex */
public final class UserProfileRequest extends Message<UserProfileRequest, a> {
    public static final ProtoAdapter<UserProfileRequest> ADAPTER = new b();
    public static final Integer DEFAULT_BIZTYPE = 0;
    public static final String DEFAULT_DUID = "";
    public static final String DEFAULT_IMEI = "";
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer bizType;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String duid;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String imei;

    /* loaded from: classes8.dex */
    public static final class a extends Message.Builder<UserProfileRequest, a> {

        /* renamed from: a  reason: collision with root package name */
        public String f13593a;
        public String b;
        public Integer c;

        /* renamed from: a */
        public final UserProfileRequest build() {
            String str = this.f13593a;
            if (str != null) {
                return new UserProfileRequest(this.f13593a, this.b, this.c, super.buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "imei");
        }
    }

    /* loaded from: classes8.dex */
    public static final class b extends ProtoAdapter<UserProfileRequest> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, UserProfileRequest.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.squareup.wire.ProtoAdapter
        public final UserProfileRequest decode(ProtoReader protoReader) {
            a aVar = new a();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag == -1) {
                    protoReader.endMessageAndGetUnknownFields(beginMessage);
                    return aVar.build();
                } else if (nextTag == 1) {
                    aVar.f13593a = ProtoAdapter.STRING.decode(protoReader);
                } else if (nextTag == 2) {
                    aVar.c = ProtoAdapter.INT32.decode(protoReader);
                } else if (nextTag != 3) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    aVar.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    aVar.b = ProtoAdapter.STRING.decode(protoReader);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.squareup.wire.ProtoWriter, java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final void encode(ProtoWriter protoWriter, UserProfileRequest userProfileRequest) {
            UserProfileRequest userProfileRequest2 = userProfileRequest;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, userProfileRequest2.imei);
            String str = userProfileRequest2.duid;
            if (str != null) {
                protoAdapter.encodeWithTag(protoWriter, 3, str);
            }
            Integer num = userProfileRequest2.bizType;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, num);
            }
            protoWriter.writeBytes(userProfileRequest2.unknownFields());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final int encodedSize(UserProfileRequest userProfileRequest) {
            int i;
            UserProfileRequest userProfileRequest2 = userProfileRequest;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, userProfileRequest2.imei);
            String str = userProfileRequest2.duid;
            int i2 = 0;
            if (str != null) {
                i = protoAdapter.encodedSizeWithTag(3, str);
            } else {
                i = 0;
            }
            int i3 = encodedSizeWithTag + i;
            Integer num = userProfileRequest2.bizType;
            if (num != null) {
                i2 = ProtoAdapter.INT32.encodedSizeWithTag(2, num);
            }
            return userProfileRequest2.unknownFields().size() + i3 + i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final UserProfileRequest redact(UserProfileRequest userProfileRequest) {
            a newBuilder = userProfileRequest.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    public UserProfileRequest(String str, String str2, Integer num) {
        this(str, str2, num, ByteString.EMPTY);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserProfileRequest)) {
            return false;
        }
        UserProfileRequest userProfileRequest = (UserProfileRequest) obj;
        if (!unknownFields().equals(userProfileRequest.unknownFields()) || !this.imei.equals(userProfileRequest.imei) || !Internal.equals(this.duid, userProfileRequest.duid) || !Internal.equals(this.bizType, userProfileRequest.bizType)) {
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
        int b2 = nl.b(this.imei, unknownFields().hashCode() * 37, 37);
        String str = this.duid;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (b2 + i) * 37;
        Integer num = this.bizType;
        if (num != null) {
            i3 = num.hashCode();
        }
        int i5 = i4 + i3;
        this.hashCode = i5;
        return i5;
    }

    @Override // com.squareup.wire.Message, java.lang.Object
    public String toString() {
        StringBuilder a2 = wdo.a(", imei=");
        a2.append(this.imei);
        if (this.duid != null) {
            a2.append(", duid=");
            a2.append(this.duid);
        }
        if (this.bizType != null) {
            a2.append(", bizType=");
            a2.append(this.bizType);
        }
        StringBuilder replace = a2.replace(0, 2, "UserProfileRequest{");
        replace.append('}');
        return replace.toString();
    }

    public UserProfileRequest(String str, String str2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imei = str;
        this.duid = str2;
        this.bizType = num;
    }

    @Override // com.squareup.wire.Message
    public a newBuilder() {
        a aVar = new a();
        aVar.f13593a = this.imei;
        aVar.b = this.duid;
        aVar.c = this.bizType;
        aVar.addUnknownFields(unknownFields());
        return aVar;
    }
}
