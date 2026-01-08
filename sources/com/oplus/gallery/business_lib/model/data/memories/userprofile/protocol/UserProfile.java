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
public final class UserProfile extends Message<UserProfile, a> {
    public static final String DEFAULT_CITY = "";
    public static final Double DEFAULT_COMPANYLATITUDE;
    public static final Double DEFAULT_COMPANYLONGITUDE;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_DUID = "";
    public static final Double DEFAULT_HOMELATITUDE;
    public static final Double DEFAULT_HOMELONGITUDE;
    public static final String DEFAULT_IMEI = "";
    public static final String DEFAULT_PRIORITY = "";
    public static final String DEFAULT_PROVINCE = "";
    public static final Double DEFAULT_USERLOCALLATITUDE;
    public static final Double DEFAULT_USERLOCALLONGITUDE;
    private static final long serialVersionUID = 0;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String city;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 8)
    public final Double companyLatitude;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 7)
    public final Double companyLongitude;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String country;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 18)
    public final String duid;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 6)
    public final Double homeLatitude;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 5)
    public final Double homeLongitude;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String imei;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer offWorkHour;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer offWorkMinute;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer onWorkHour;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer onWorkMinute;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String priority;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String province;
    @WireField(adapter = "com.oplus.gallery3d.memories.protocol.Transportation#ADAPTER", tag = 13)
    public final Transportation transport;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 17)
    public final Double userLocalLatitude;
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 16)
    public final Double userLocalLongitude;
    public static final ProtoAdapter<UserProfile> ADAPTER = new b();
    public static final Integer DEFAULT_ONWORKHOUR = 0;
    public static final Integer DEFAULT_ONWORKMINUTE = 0;
    public static final Integer DEFAULT_OFFWORKHOUR = 0;
    public static final Integer DEFAULT_OFFWORKMINUTE = 0;
    public static final Transportation DEFAULT_TRANSPORT = Transportation.DRIVE;

    /* loaded from: classes8.dex */
    public static final class a extends Message.Builder<UserProfile, a> {

        /* renamed from: a  reason: collision with root package name */
        public String f13592a;
        public String b;
        public String c;
        public String d;
        public String e;
        public Double f;
        public Double g;
        public Double h;
        public Double i;
        public Integer j;
        public Integer k;
        public Integer l;
        public Integer m;
        public Transportation n;
        public String o;
        public Double p;
        public Double q;

        /* renamed from: a */
        public final UserProfile build() {
            String str = this.f13592a;
            if (str != null && this.b != null) {
                return new UserProfile(this.f13592a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, super.buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "imei", this.b, "duid");
        }
    }

    /* loaded from: classes8.dex */
    public static final class b extends ProtoAdapter<UserProfile> {
        public b() {
            super(FieldEncoding.LENGTH_DELIMITED, UserProfile.class);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.squareup.wire.ProtoAdapter
        public final UserProfile decode(ProtoReader protoReader) {
            a aVar = new a();
            long beginMessage = protoReader.beginMessage();
            while (true) {
                int nextTag = protoReader.nextTag();
                if (nextTag != -1) {
                    switch (nextTag) {
                        case 1:
                            aVar.f13592a = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 2:
                            aVar.c = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 3:
                            aVar.d = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 4:
                            aVar.e = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 5:
                            aVar.f = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 6:
                            aVar.g = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 7:
                            aVar.h = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 8:
                            aVar.i = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 9:
                            aVar.j = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 10:
                            aVar.k = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 11:
                            aVar.l = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 12:
                            aVar.m = ProtoAdapter.INT32.decode(protoReader);
                            break;
                        case 13:
                            try {
                                aVar.n = Transportation.ADAPTER.decode(protoReader);
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                aVar.addUnknownField(nextTag, FieldEncoding.VARINT, Long.valueOf((long) e.value));
                                break;
                            }
                        case 14:
                            aVar.o = ProtoAdapter.STRING.decode(protoReader);
                            break;
                        case 15:
                        default:
                            FieldEncoding peekFieldEncoding = protoReader.peekFieldEncoding();
                            aVar.addUnknownField(nextTag, peekFieldEncoding, peekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 16:
                            aVar.p = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 17:
                            aVar.q = ProtoAdapter.DOUBLE.decode(protoReader);
                            break;
                        case 18:
                            aVar.b = ProtoAdapter.STRING.decode(protoReader);
                            break;
                    }
                } else {
                    protoReader.endMessageAndGetUnknownFields(beginMessage);
                    if (aVar.b == null) {
                        aVar.b = "000000000000000";
                    }
                    return aVar.build();
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.squareup.wire.ProtoWriter, java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final void encode(ProtoWriter protoWriter, UserProfile userProfile) {
            UserProfile userProfile2 = userProfile;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, userProfile2.imei);
            protoAdapter.encodeWithTag(protoWriter, 18, userProfile2.duid);
            String str = userProfile2.country;
            if (str != null) {
                protoAdapter.encodeWithTag(protoWriter, 2, str);
            }
            String str2 = userProfile2.province;
            if (str2 != null) {
                protoAdapter.encodeWithTag(protoWriter, 3, str2);
            }
            String str3 = userProfile2.city;
            if (str3 != null) {
                protoAdapter.encodeWithTag(protoWriter, 4, str3);
            }
            Double d = userProfile2.homeLongitude;
            if (d != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 5, d);
            }
            Double d2 = userProfile2.homeLatitude;
            if (d2 != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 6, d2);
            }
            Double d3 = userProfile2.companyLongitude;
            if (d3 != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 7, d3);
            }
            Double d4 = userProfile2.companyLatitude;
            if (d4 != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 8, d4);
            }
            Integer num = userProfile2.onWorkHour;
            if (num != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, num);
            }
            Integer num2 = userProfile2.onWorkMinute;
            if (num2 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 10, num2);
            }
            Integer num3 = userProfile2.offWorkHour;
            if (num3 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 11, num3);
            }
            Integer num4 = userProfile2.offWorkMinute;
            if (num4 != null) {
                ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, num4);
            }
            Transportation transportation = userProfile2.transport;
            if (transportation != null) {
                Transportation.ADAPTER.encodeWithTag(protoWriter, 13, transportation);
            }
            String str4 = userProfile2.priority;
            if (str4 != null) {
                protoAdapter.encodeWithTag(protoWriter, 14, str4);
            }
            Double d5 = userProfile2.userLocalLongitude;
            if (d5 != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 16, d5);
            }
            Double d6 = userProfile2.userLocalLatitude;
            if (d6 != null) {
                ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 17, d6);
            }
            protoWriter.writeBytes(userProfile2.unknownFields());
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final int encodedSize(UserProfile userProfile) {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            UserProfile userProfile2 = userProfile;
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int encodedSizeWithTag = protoAdapter.encodedSizeWithTag(18, userProfile2.duid) + protoAdapter.encodedSizeWithTag(1, userProfile2.imei);
            String str = userProfile2.country;
            int i15 = 0;
            if (str != null) {
                i = protoAdapter.encodedSizeWithTag(2, str);
            } else {
                i = 0;
            }
            int i16 = encodedSizeWithTag + i;
            String str2 = userProfile2.province;
            if (str2 != null) {
                i2 = protoAdapter.encodedSizeWithTag(3, str2);
            } else {
                i2 = 0;
            }
            int i17 = i16 + i2;
            String str3 = userProfile2.city;
            if (str3 != null) {
                i3 = protoAdapter.encodedSizeWithTag(4, str3);
            } else {
                i3 = 0;
            }
            int i18 = i17 + i3;
            Double d = userProfile2.homeLongitude;
            if (d != null) {
                i4 = ProtoAdapter.DOUBLE.encodedSizeWithTag(5, d);
            } else {
                i4 = 0;
            }
            int i19 = i18 + i4;
            Double d2 = userProfile2.homeLatitude;
            if (d2 != null) {
                i5 = ProtoAdapter.DOUBLE.encodedSizeWithTag(6, d2);
            } else {
                i5 = 0;
            }
            int i20 = i19 + i5;
            Double d3 = userProfile2.companyLongitude;
            if (d3 != null) {
                i6 = ProtoAdapter.DOUBLE.encodedSizeWithTag(7, d3);
            } else {
                i6 = 0;
            }
            int i21 = i20 + i6;
            Double d4 = userProfile2.companyLatitude;
            if (d4 != null) {
                i7 = ProtoAdapter.DOUBLE.encodedSizeWithTag(8, d4);
            } else {
                i7 = 0;
            }
            int i22 = i21 + i7;
            Integer num = userProfile2.onWorkHour;
            if (num != null) {
                i8 = ProtoAdapter.INT32.encodedSizeWithTag(9, num);
            } else {
                i8 = 0;
            }
            int i23 = i22 + i8;
            Integer num2 = userProfile2.onWorkMinute;
            if (num2 != null) {
                i9 = ProtoAdapter.INT32.encodedSizeWithTag(10, num2);
            } else {
                i9 = 0;
            }
            int i24 = i23 + i9;
            Integer num3 = userProfile2.offWorkHour;
            if (num3 != null) {
                i10 = ProtoAdapter.INT32.encodedSizeWithTag(11, num3);
            } else {
                i10 = 0;
            }
            int i25 = i24 + i10;
            Integer num4 = userProfile2.offWorkMinute;
            if (num4 != null) {
                i11 = ProtoAdapter.INT32.encodedSizeWithTag(12, num4);
            } else {
                i11 = 0;
            }
            int i26 = i25 + i11;
            Transportation transportation = userProfile2.transport;
            if (transportation != null) {
                i12 = Transportation.ADAPTER.encodedSizeWithTag(13, transportation);
            } else {
                i12 = 0;
            }
            int i27 = i26 + i12;
            String str4 = userProfile2.priority;
            if (str4 != null) {
                i13 = protoAdapter.encodedSizeWithTag(14, str4);
            } else {
                i13 = 0;
            }
            int i28 = i27 + i13;
            Double d5 = userProfile2.userLocalLongitude;
            if (d5 != null) {
                i14 = ProtoAdapter.DOUBLE.encodedSizeWithTag(16, d5);
            } else {
                i14 = 0;
            }
            int i29 = i28 + i14;
            Double d6 = userProfile2.userLocalLatitude;
            if (d6 != null) {
                i15 = ProtoAdapter.DOUBLE.encodedSizeWithTag(17, d6);
            }
            return userProfile2.unknownFields().size() + i29 + i15;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.squareup.wire.ProtoAdapter
        public final UserProfile redact(UserProfile userProfile) {
            a newBuilder = userProfile.newBuilder();
            newBuilder.clearUnknownFields();
            return newBuilder.build();
        }
    }

    static {
        Double valueOf = Double.valueOf(0.0d);
        DEFAULT_HOMELONGITUDE = valueOf;
        DEFAULT_HOMELATITUDE = valueOf;
        DEFAULT_COMPANYLONGITUDE = valueOf;
        DEFAULT_COMPANYLATITUDE = valueOf;
        DEFAULT_USERLOCALLONGITUDE = valueOf;
        DEFAULT_USERLOCALLATITUDE = valueOf;
    }

    public UserProfile(String str, String str2, String str3, String str4, String str5, Double d, Double d2, Double d3, Double d4, Integer num, Integer num2, Integer num3, Integer num4, Transportation transportation, String str6, Double d5, Double d6) {
        this(str, str2, str3, str4, str5, d, d2, d3, d4, num, num2, num3, num4, transportation, str6, d5, d6, ByteString.EMPTY);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UserProfile)) {
            return false;
        }
        UserProfile userProfile = (UserProfile) obj;
        if (!unknownFields().equals(userProfile.unknownFields()) || !this.imei.equals(userProfile.imei) || !this.duid.equals(userProfile.duid) || !Internal.equals(this.country, userProfile.country) || !Internal.equals(this.province, userProfile.province) || !Internal.equals(this.city, userProfile.city) || !Internal.equals(this.homeLongitude, userProfile.homeLongitude) || !Internal.equals(this.homeLatitude, userProfile.homeLatitude) || !Internal.equals(this.companyLongitude, userProfile.companyLongitude) || !Internal.equals(this.companyLatitude, userProfile.companyLatitude) || !Internal.equals(this.onWorkHour, userProfile.onWorkHour) || !Internal.equals(this.onWorkMinute, userProfile.onWorkMinute) || !Internal.equals(this.offWorkHour, userProfile.offWorkHour) || !Internal.equals(this.offWorkMinute, userProfile.offWorkMinute) || !Internal.equals(this.transport, userProfile.transport) || !Internal.equals(this.priority, userProfile.priority) || !Internal.equals(this.userLocalLongitude, userProfile.userLocalLongitude) || !Internal.equals(this.userLocalLatitude, userProfile.userLocalLatitude)) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = this.hashCode;
        if (i15 != 0) {
            return i15;
        }
        int b2 = nl.b(this.duid, nl.b(this.imei, unknownFields().hashCode() * 37, 37), 37);
        String str = this.country;
        int i16 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i17 = (b2 + i) * 37;
        String str2 = this.province;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i18 = (i17 + i2) * 37;
        String str3 = this.city;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i19 = (i18 + i3) * 37;
        Double d = this.homeLongitude;
        if (d != null) {
            i4 = d.hashCode();
        } else {
            i4 = 0;
        }
        int i20 = (i19 + i4) * 37;
        Double d2 = this.homeLatitude;
        if (d2 != null) {
            i5 = d2.hashCode();
        } else {
            i5 = 0;
        }
        int i21 = (i20 + i5) * 37;
        Double d3 = this.companyLongitude;
        if (d3 != null) {
            i6 = d3.hashCode();
        } else {
            i6 = 0;
        }
        int i22 = (i21 + i6) * 37;
        Double d4 = this.companyLatitude;
        if (d4 != null) {
            i7 = d4.hashCode();
        } else {
            i7 = 0;
        }
        int i23 = (i22 + i7) * 37;
        Integer num = this.onWorkHour;
        if (num != null) {
            i8 = num.hashCode();
        } else {
            i8 = 0;
        }
        int i24 = (i23 + i8) * 37;
        Integer num2 = this.onWorkMinute;
        if (num2 != null) {
            i9 = num2.hashCode();
        } else {
            i9 = 0;
        }
        int i25 = (i24 + i9) * 37;
        Integer num3 = this.offWorkHour;
        if (num3 != null) {
            i10 = num3.hashCode();
        } else {
            i10 = 0;
        }
        int i26 = (i25 + i10) * 37;
        Integer num4 = this.offWorkMinute;
        if (num4 != null) {
            i11 = num4.hashCode();
        } else {
            i11 = 0;
        }
        int i27 = (i26 + i11) * 37;
        Transportation transportation = this.transport;
        if (transportation != null) {
            i12 = transportation.hashCode();
        } else {
            i12 = 0;
        }
        int i28 = (i27 + i12) * 37;
        String str4 = this.priority;
        if (str4 != null) {
            i13 = str4.hashCode();
        } else {
            i13 = 0;
        }
        int i29 = (i28 + i13) * 37;
        Double d5 = this.userLocalLongitude;
        if (d5 != null) {
            i14 = d5.hashCode();
        } else {
            i14 = 0;
        }
        int i30 = (i29 + i14) * 37;
        Double d6 = this.userLocalLatitude;
        if (d6 != null) {
            i16 = d6.hashCode();
        }
        int i31 = i30 + i16;
        this.hashCode = i31;
        return i31;
    }

    @Override // com.squareup.wire.Message, java.lang.Object
    public String toString() {
        StringBuilder a2 = wdo.a(", imei=");
        a2.append(this.imei);
        a2.append(", duid=");
        a2.append(this.duid);
        if (this.country != null) {
            a2.append(", country=");
            a2.append(this.country);
        }
        if (this.province != null) {
            a2.append(", province=");
            a2.append(this.province);
        }
        if (this.city != null) {
            a2.append(", city=");
            a2.append(this.city);
        }
        if (this.homeLongitude != null) {
            a2.append(", homeLongitude=");
            a2.append(this.homeLongitude);
        }
        if (this.homeLatitude != null) {
            a2.append(", homeLatitude=");
            a2.append(this.homeLatitude);
        }
        if (this.companyLongitude != null) {
            a2.append(", companyLongitude=");
            a2.append(this.companyLongitude);
        }
        if (this.companyLatitude != null) {
            a2.append(", companyLatitude=");
            a2.append(this.companyLatitude);
        }
        if (this.onWorkHour != null) {
            a2.append(", onWorkHour=");
            a2.append(this.onWorkHour);
        }
        if (this.onWorkMinute != null) {
            a2.append(", onWorkMinute=");
            a2.append(this.onWorkMinute);
        }
        if (this.offWorkHour != null) {
            a2.append(", offWorkHour=");
            a2.append(this.offWorkHour);
        }
        if (this.offWorkMinute != null) {
            a2.append(", offWorkMinute=");
            a2.append(this.offWorkMinute);
        }
        if (this.transport != null) {
            a2.append(", transport=");
            a2.append(this.transport);
        }
        if (this.priority != null) {
            a2.append(", priority=");
            a2.append(this.priority);
        }
        if (this.userLocalLongitude != null) {
            a2.append(", userLocalLongitude=");
            a2.append(this.userLocalLongitude);
        }
        if (this.userLocalLatitude != null) {
            a2.append(", userLocalLatitude=");
            a2.append(this.userLocalLatitude);
        }
        StringBuilder replace = a2.replace(0, 2, "UserProfile{");
        replace.append('}');
        return replace.toString();
    }

    public UserProfile(String str, String str2, String str3, String str4, String str5, Double d, Double d2, Double d3, Double d4, Integer num, Integer num2, Integer num3, Integer num4, Transportation transportation, String str6, Double d5, Double d6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.imei = str;
        this.duid = str2;
        this.country = str3;
        this.province = str4;
        this.city = str5;
        this.homeLongitude = d;
        this.homeLatitude = d2;
        this.companyLongitude = d3;
        this.companyLatitude = d4;
        this.onWorkHour = num;
        this.onWorkMinute = num2;
        this.offWorkHour = num3;
        this.offWorkMinute = num4;
        this.transport = transportation;
        this.priority = str6;
        this.userLocalLongitude = d5;
        this.userLocalLatitude = d6;
    }

    @Override // com.squareup.wire.Message
    public a newBuilder() {
        a aVar = new a();
        aVar.f13592a = this.imei;
        aVar.b = this.duid;
        aVar.c = this.country;
        aVar.d = this.province;
        aVar.e = this.city;
        aVar.f = this.homeLongitude;
        aVar.g = this.homeLatitude;
        aVar.h = this.companyLongitude;
        aVar.i = this.companyLatitude;
        aVar.j = this.onWorkHour;
        aVar.k = this.onWorkMinute;
        aVar.l = this.offWorkHour;
        aVar.m = this.offWorkMinute;
        aVar.n = this.transport;
        aVar.o = this.priority;
        aVar.p = this.userLocalLongitude;
        aVar.q = this.userLocalLatitude;
        aVar.addUnknownFields(unknownFields());
        return aVar;
    }
}
