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
public final class UserProfileResponse extends Message<UserProfileResponse, a> {
    public static final ProtoAdapter<UserProfileResponse> ADAPTER = new b();
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.oplus.gallery3d.memories.protocol.Result#ADAPTER", tag = 1)
    public final Result result;
    @WireField(adapter = "com.oplus.gallery3d.memories.protocol.UserProfile#ADAPTER", tag = 2)
    public final UserProfile userProfile;

    /* loaded from: classes8.dex */
    public static final class a extends Message.Builder<UserProfileResponse, a> {

        /* renamed from: a  reason: collision with root package name */
        public Result f13594a;
        public UserProfile b;

        /* renamed from: a */
        public final UserProfileResponse build() {
            return new UserProfileResponse(this.f13594a, this.b, super.buildUnknownFields());
        }
    }

    /* loaded from: classes8.dex */
    public static final class b extends ProtoAdapter<UserProfileResponse> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, UserProfileResponse.class);
        }

        public static UserProfileResponse a(UserProfileResponse userProfileResponse) {
            a newBuilder = userProfileResponse.newBuilder();
            Result result = newBuilder.f13594a;
            if (result != null) {
                newBuilder.f13594a = Result.ADAPTER.redact(result);
            }
            UserProfile userProfile = newBuilder.b;
            if (userProfile != null) {
                newBuilder.b = UserProfile.ADAPTER.redact(userProfile);
            }
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.squareup.wire.ProtoAdapter
        public final UserProfileResponse decode(ProtoReader protoReader) {
            a aVar = new a();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag == -1) {
                    protoReader.endMessageAndGetUnknownFields(beginMessage);
                    return aVar.build();
                } else if (nextTag == 1) {
                    aVar.f13594a = Result.ADAPTER.decode(protoReader);
                } else if (nextTag != 2) {
                    FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                    aVar.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    aVar.b = UserProfile.ADAPTER.decode(protoReader);
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.squareup.wire.ProtoWriter, java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final void encode(ProtoWriter protoWriter, UserProfileResponse userProfileResponse) {
            UserProfileResponse userProfileResponse2 = userProfileResponse;
            Result result = userProfileResponse2.result;
            if (result != null) {
                Result.ADAPTER.encodeWithTag(protoWriter, 1, result);
            }
            UserProfile userProfile = userProfileResponse2.userProfile;
            if (userProfile != null) {
                UserProfile.ADAPTER.encodeWithTag(protoWriter, 2, userProfile);
            }
            protoWriter.writeBytes(userProfileResponse2.unknownFields());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final int encodedSize(UserProfileResponse userProfileResponse) {
            int i;
            UserProfileResponse userProfileResponse2 = userProfileResponse;
            Result result = userProfileResponse2.result;
            int i2 = 0;
            if (result != null) {
                i = Result.ADAPTER.encodedSizeWithTag(1, result);
            } else {
                i = 0;
            }
            UserProfile userProfile = userProfileResponse2.userProfile;
            if (userProfile != null) {
                i2 = UserProfile.ADAPTER.encodedSizeWithTag(2, userProfile);
            }
            return userProfileResponse2.unknownFields().size() + i + i2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final /* bridge */ /* synthetic */ UserProfileResponse redact(UserProfileResponse userProfileResponse) {
            return a(userProfileResponse);
        }
    }

    public UserProfileResponse(Result result, UserProfile userProfile) {
        this(result, userProfile, ByteString.EMPTY);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserProfileResponse)) {
            return false;
        }
        UserProfileResponse userProfileResponse = (UserProfileResponse) obj;
        if (!unknownFields().equals(userProfileResponse.unknownFields()) || !Internal.equals(this.result, userProfileResponse.result) || !Internal.equals(this.userProfile, userProfileResponse.userProfile)) {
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
        Result result = this.result;
        int i3 = 0;
        if (result != null) {
            i = result.hashCode();
        } else {
            i = 0;
        }
        int i4 = (hashCode + i) * 37;
        UserProfile userProfile = this.userProfile;
        if (userProfile != null) {
            i3 = userProfile.hashCode();
        }
        int i5 = i4 + i3;
        this.hashCode = i5;
        return i5;
    }

    @Override // com.squareup.wire.Message, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.result != null) {
            sb.append(", result=");
            sb.append(this.result);
        }
        if (this.userProfile != null) {
            sb.append(", userProfile=");
            sb.append(this.userProfile);
        }
        StringBuilder replace = sb.replace(0, 2, "UserProfileResponse{");
        replace.append('}');
        return replace.toString();
    }

    public UserProfileResponse(Result result, UserProfile userProfile, ByteString byteString) {
        super(ADAPTER, byteString);
        this.result = result;
        this.userProfile = userProfile;
    }

    @Override // com.squareup.wire.Message
    public a newBuilder() {
        a aVar = new a();
        aVar.f13594a = this.result;
        aVar.b = this.userProfile;
        aVar.addUnknownFields(unknownFields());
        return aVar;
    }
}
