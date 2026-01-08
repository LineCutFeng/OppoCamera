package com.heytap.nearx.cloudconfig.bean;

import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoreEntity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\bY\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\b\u0018\u0000 d2\u00020\u0001:\u0001dB×\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005¢\u0006\u0002\u0010\u0019J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\t\u0010Q\u001a\u00020\u0005HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003J\t\u0010S\u001a\u00020\u0005HÆ\u0003J\t\u0010T\u001a\u00020\u0005HÆ\u0003J\t\u0010U\u001a\u00020\u0005HÆ\u0003J\t\u0010V\u001a\u00020\u0005HÆ\u0003J\t\u0010W\u001a\u00020\u0005HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\t\u0010Y\u001a\u00020\u0005HÆ\u0003J\t\u0010Z\u001a\u00020\u0005HÆ\u0003J\t\u0010[\u001a\u00020\u0005HÆ\u0003J\t\u0010\\\u001a\u00020\u0005HÆ\u0003JÛ\u0001\u0010]\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0005HÆ\u0001J\u0013\u0010^\u001a\u00020_2\b\u0010`\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010a\u001a\u00020bHÖ\u0001J\t\u0010c\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R\u001a\u0010\u000f\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!R\u001a\u0010\u0010\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010\u0011\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001f\"\u0004\b)\u0010!R\u001a\u0010\u0012\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010!R\u001a\u0010\u0013\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R\u001a\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001f\"\u0004\b/\u0010!R\u001a\u0010\u0015\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001f\"\u0004\b1\u0010!R\u001a\u0010\u0016\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R\u001a\u0010\u0017\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001f\"\u0004\b5\u0010!R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001f\"\u0004\b7\u0010!R\u001a\u0010\u0018\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R\u001a\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001f\"\u0004\b;\u0010!R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001f\"\u0004\b=\u0010!R\u001a\u0010\t\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001f\"\u0004\b?\u0010!R\u001a\u0010\n\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010!R\u001a\u0010\u000b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001f\"\u0004\bC\u0010!R\u001a\u0010\f\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001f\"\u0004\bE\u0010!R\u001a\u0010\r\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001f\"\u0004\bG\u0010!¨\u0006e"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CoreEntity;", "", "_id", "", CoreEntity.DATA1, "", CoreEntity.DATA2, CoreEntity.DATA3, CoreEntity.DATA4, CoreEntity.DATA5, CoreEntity.DATA6, CoreEntity.DATA7, CoreEntity.DATA8, CoreEntity.DATA9, CoreEntity.DATA10, CoreEntity.DATA11, CoreEntity.DATA12, CoreEntity.DATA13, CoreEntity.DATA14, CoreEntity.DATA15, CoreEntity.DATA16, CoreEntity.DATA17, CoreEntity.DATA18, CoreEntity.DATA19, CoreEntity.DATA20, "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "get_id", "()J", "set_id", "(J)V", "getData1", "()Ljava/lang/String;", "setData1", "(Ljava/lang/String;)V", "getData10", "setData10", "getData11", "setData11", "getData12", "setData12", "getData13", "setData13", "getData14", "setData14", "getData15", "setData15", "getData16", "setData16", "getData17", "setData17", "getData18", "setData18", "getData19", "setData19", "getData2", "setData2", "getData20", "setData20", "getData3", "setData3", "getData4", "setData4", "getData5", "setData5", "getData6", "setData6", "getData7", "setData7", "getData8", "setData8", "getData9", "setData9", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CoreEntity {
    public static final Companion Companion = new Companion(null);
    public static final String DATA1 = "data1";
    public static final String DATA10 = "data10";
    public static final String DATA11 = "data11";
    public static final String DATA12 = "data12";
    public static final String DATA13 = "data13";
    public static final String DATA14 = "data14";
    public static final String DATA15 = "data15";
    public static final String DATA16 = "data16";
    public static final String DATA17 = "data17";
    public static final String DATA18 = "data18";
    public static final String DATA19 = "data19";
    public static final String DATA2 = "data2";
    public static final String DATA20 = "data20";
    public static final String DATA3 = "data3";
    public static final String DATA4 = "data4";
    public static final String DATA5 = "data5";
    public static final String DATA6 = "data6";
    public static final String DATA7 = "data7";
    public static final String DATA8 = "data8";
    public static final String DATA9 = "data9";
    public static final String ID = "_id";
    public static final String TABLE = "hey_config";
    private long _id;
    private String data1;
    private String data10;
    private String data11;
    private String data12;
    private String data13;
    private String data14;
    private String data15;
    private String data16;
    private String data17;
    private String data18;
    private String data19;
    private String data2;
    private String data20;
    private String data3;
    private String data4;
    private String data5;
    private String data6;
    private String data7;
    private String data8;
    private String data9;

    /* compiled from: CoreEntity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CoreEntity$Companion;", "", "()V", "DATA1", "", "DATA10", "DATA11", "DATA12", "DATA13", "DATA14", "DATA15", "DATA16", "DATA17", "DATA18", "DATA19", "DATA2", "DATA20", "DATA3", "DATA4", "DATA5", "DATA6", "DATA7", "DATA8", "DATA9", "ID", "TABLE", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CoreEntity() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
    }

    public final long component1() {
        return this._id;
    }

    public final String component10() {
        return this.data9;
    }

    public final String component11() {
        return this.data10;
    }

    public final String component12() {
        return this.data11;
    }

    public final String component13() {
        return this.data12;
    }

    public final String component14() {
        return this.data13;
    }

    public final String component15() {
        return this.data14;
    }

    public final String component16() {
        return this.data15;
    }

    public final String component17() {
        return this.data16;
    }

    public final String component18() {
        return this.data17;
    }

    public final String component19() {
        return this.data18;
    }

    public final String component2() {
        return this.data1;
    }

    public final String component20() {
        return this.data19;
    }

    public final String component21() {
        return this.data20;
    }

    public final String component3() {
        return this.data2;
    }

    public final String component4() {
        return this.data3;
    }

    public final String component5() {
        return this.data4;
    }

    public final String component6() {
        return this.data5;
    }

    public final String component7() {
        return this.data6;
    }

    public final String component8() {
        return this.data7;
    }

    public final String component9() {
        return this.data8;
    }

    public final CoreEntity copy(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        Intrinsics.checkParameterIsNotNull(str, DATA1);
        Intrinsics.checkParameterIsNotNull(str2, DATA2);
        Intrinsics.checkParameterIsNotNull(str3, DATA3);
        Intrinsics.checkParameterIsNotNull(str4, DATA4);
        Intrinsics.checkParameterIsNotNull(str5, DATA5);
        Intrinsics.checkParameterIsNotNull(str6, DATA6);
        Intrinsics.checkParameterIsNotNull(str7, DATA7);
        Intrinsics.checkParameterIsNotNull(str8, DATA8);
        Intrinsics.checkParameterIsNotNull(str9, DATA9);
        Intrinsics.checkParameterIsNotNull(str10, DATA10);
        Intrinsics.checkParameterIsNotNull(str11, DATA11);
        Intrinsics.checkParameterIsNotNull(str12, DATA12);
        Intrinsics.checkParameterIsNotNull(str13, DATA13);
        Intrinsics.checkParameterIsNotNull(str14, DATA14);
        Intrinsics.checkParameterIsNotNull(str15, DATA15);
        Intrinsics.checkParameterIsNotNull(str16, DATA16);
        Intrinsics.checkParameterIsNotNull(str17, DATA17);
        Intrinsics.checkParameterIsNotNull(str18, DATA18);
        Intrinsics.checkParameterIsNotNull(str19, DATA19);
        Intrinsics.checkParameterIsNotNull(str20, DATA20);
        return new CoreEntity(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoreEntity)) {
            return false;
        }
        CoreEntity coreEntity = (CoreEntity) obj;
        if (this._id != coreEntity._id || !Intrinsics.areEqual(this.data1, coreEntity.data1) || !Intrinsics.areEqual(this.data2, coreEntity.data2) || !Intrinsics.areEqual(this.data3, coreEntity.data3) || !Intrinsics.areEqual(this.data4, coreEntity.data4) || !Intrinsics.areEqual(this.data5, coreEntity.data5) || !Intrinsics.areEqual(this.data6, coreEntity.data6) || !Intrinsics.areEqual(this.data7, coreEntity.data7) || !Intrinsics.areEqual(this.data8, coreEntity.data8) || !Intrinsics.areEqual(this.data9, coreEntity.data9) || !Intrinsics.areEqual(this.data10, coreEntity.data10) || !Intrinsics.areEqual(this.data11, coreEntity.data11) || !Intrinsics.areEqual(this.data12, coreEntity.data12) || !Intrinsics.areEqual(this.data13, coreEntity.data13) || !Intrinsics.areEqual(this.data14, coreEntity.data14) || !Intrinsics.areEqual(this.data15, coreEntity.data15) || !Intrinsics.areEqual(this.data16, coreEntity.data16) || !Intrinsics.areEqual(this.data17, coreEntity.data17) || !Intrinsics.areEqual(this.data18, coreEntity.data18) || !Intrinsics.areEqual(this.data19, coreEntity.data19) || !Intrinsics.areEqual(this.data20, coreEntity.data20)) {
            return false;
        }
        return true;
    }

    public final String getData1() {
        return this.data1;
    }

    public final String getData10() {
        return this.data10;
    }

    public final String getData11() {
        return this.data11;
    }

    public final String getData12() {
        return this.data12;
    }

    public final String getData13() {
        return this.data13;
    }

    public final String getData14() {
        return this.data14;
    }

    public final String getData15() {
        return this.data15;
    }

    public final String getData16() {
        return this.data16;
    }

    public final String getData17() {
        return this.data17;
    }

    public final String getData18() {
        return this.data18;
    }

    public final String getData19() {
        return this.data19;
    }

    public final String getData2() {
        return this.data2;
    }

    public final String getData20() {
        return this.data20;
    }

    public final String getData3() {
        return this.data3;
    }

    public final String getData4() {
        return this.data4;
    }

    public final String getData5() {
        return this.data5;
    }

    public final String getData6() {
        return this.data6;
    }

    public final String getData7() {
        return this.data7;
    }

    public final String getData8() {
        return this.data8;
    }

    public final String getData9() {
        return this.data9;
    }

    public final long get_id() {
        return this._id;
    }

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
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int hashCode = Long.hashCode(this._id) * 31;
        String str = this.data1;
        int i20 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i21 = (hashCode + i) * 31;
        String str2 = this.data2;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i22 = (i21 + i2) * 31;
        String str3 = this.data3;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i23 = (i22 + i3) * 31;
        String str4 = this.data4;
        if (str4 != null) {
            i4 = str4.hashCode();
        } else {
            i4 = 0;
        }
        int i24 = (i23 + i4) * 31;
        String str5 = this.data5;
        if (str5 != null) {
            i5 = str5.hashCode();
        } else {
            i5 = 0;
        }
        int i25 = (i24 + i5) * 31;
        String str6 = this.data6;
        if (str6 != null) {
            i6 = str6.hashCode();
        } else {
            i6 = 0;
        }
        int i26 = (i25 + i6) * 31;
        String str7 = this.data7;
        if (str7 != null) {
            i7 = str7.hashCode();
        } else {
            i7 = 0;
        }
        int i27 = (i26 + i7) * 31;
        String str8 = this.data8;
        if (str8 != null) {
            i8 = str8.hashCode();
        } else {
            i8 = 0;
        }
        int i28 = (i27 + i8) * 31;
        String str9 = this.data9;
        if (str9 != null) {
            i9 = str9.hashCode();
        } else {
            i9 = 0;
        }
        int i29 = (i28 + i9) * 31;
        String str10 = this.data10;
        if (str10 != null) {
            i10 = str10.hashCode();
        } else {
            i10 = 0;
        }
        int i30 = (i29 + i10) * 31;
        String str11 = this.data11;
        if (str11 != null) {
            i11 = str11.hashCode();
        } else {
            i11 = 0;
        }
        int i31 = (i30 + i11) * 31;
        String str12 = this.data12;
        if (str12 != null) {
            i12 = str12.hashCode();
        } else {
            i12 = 0;
        }
        int i32 = (i31 + i12) * 31;
        String str13 = this.data13;
        if (str13 != null) {
            i13 = str13.hashCode();
        } else {
            i13 = 0;
        }
        int i33 = (i32 + i13) * 31;
        String str14 = this.data14;
        if (str14 != null) {
            i14 = str14.hashCode();
        } else {
            i14 = 0;
        }
        int i34 = (i33 + i14) * 31;
        String str15 = this.data15;
        if (str15 != null) {
            i15 = str15.hashCode();
        } else {
            i15 = 0;
        }
        int i35 = (i34 + i15) * 31;
        String str16 = this.data16;
        if (str16 != null) {
            i16 = str16.hashCode();
        } else {
            i16 = 0;
        }
        int i36 = (i35 + i16) * 31;
        String str17 = this.data17;
        if (str17 != null) {
            i17 = str17.hashCode();
        } else {
            i17 = 0;
        }
        int i37 = (i36 + i17) * 31;
        String str18 = this.data18;
        if (str18 != null) {
            i18 = str18.hashCode();
        } else {
            i18 = 0;
        }
        int i38 = (i37 + i18) * 31;
        String str19 = this.data19;
        if (str19 != null) {
            i19 = str19.hashCode();
        } else {
            i19 = 0;
        }
        int i39 = (i38 + i19) * 31;
        String str20 = this.data20;
        if (str20 != null) {
            i20 = str20.hashCode();
        }
        return i39 + i20;
    }

    public final void setData1(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data1 = str;
    }

    public final void setData10(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data10 = str;
    }

    public final void setData11(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data11 = str;
    }

    public final void setData12(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data12 = str;
    }

    public final void setData13(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data13 = str;
    }

    public final void setData14(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data14 = str;
    }

    public final void setData15(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data15 = str;
    }

    public final void setData16(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data16 = str;
    }

    public final void setData17(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data17 = str;
    }

    public final void setData18(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data18 = str;
    }

    public final void setData19(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data19 = str;
    }

    public final void setData2(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data2 = str;
    }

    public final void setData20(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data20 = str;
    }

    public final void setData3(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data3 = str;
    }

    public final void setData4(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data4 = str;
    }

    public final void setData5(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data5 = str;
    }

    public final void setData6(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data6 = str;
    }

    public final void setData7(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data7 = str;
    }

    public final void setData8(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data8 = str;
    }

    public final void setData9(String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.data9 = str;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CoreEntity(_id=");
        sb.append(this._id);
        sb.append(", data1=");
        sb.append(this.data1);
        sb.append(", data2=");
        sb.append(this.data2);
        sb.append(", data3=");
        sb.append(this.data3);
        sb.append(", data4=");
        sb.append(this.data4);
        sb.append(", data5=");
        sb.append(this.data5);
        sb.append(", data6=");
        sb.append(this.data6);
        sb.append(", data7=");
        sb.append(this.data7);
        sb.append(", data8=");
        sb.append(this.data8);
        sb.append(", data9=");
        sb.append(this.data9);
        sb.append(", data10=");
        sb.append(this.data10);
        sb.append(", data11=");
        sb.append(this.data11);
        sb.append(", data12=");
        sb.append(this.data12);
        sb.append(", data13=");
        sb.append(this.data13);
        sb.append(", data14=");
        sb.append(this.data14);
        sb.append(", data15=");
        sb.append(this.data15);
        sb.append(", data16=");
        sb.append(this.data16);
        sb.append(", data17=");
        sb.append(this.data17);
        sb.append(", data18=");
        sb.append(this.data18);
        sb.append(", data19=");
        sb.append(this.data19);
        sb.append(", data20=");
        return vdo.a(sb, this.data20, ")");
    }

    public CoreEntity(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        Intrinsics.checkParameterIsNotNull(str, DATA1);
        Intrinsics.checkParameterIsNotNull(str2, DATA2);
        Intrinsics.checkParameterIsNotNull(str3, DATA3);
        Intrinsics.checkParameterIsNotNull(str4, DATA4);
        Intrinsics.checkParameterIsNotNull(str5, DATA5);
        Intrinsics.checkParameterIsNotNull(str6, DATA6);
        Intrinsics.checkParameterIsNotNull(str7, DATA7);
        Intrinsics.checkParameterIsNotNull(str8, DATA8);
        Intrinsics.checkParameterIsNotNull(str9, DATA9);
        Intrinsics.checkParameterIsNotNull(str10, DATA10);
        Intrinsics.checkParameterIsNotNull(str11, DATA11);
        Intrinsics.checkParameterIsNotNull(str12, DATA12);
        Intrinsics.checkParameterIsNotNull(str13, DATA13);
        Intrinsics.checkParameterIsNotNull(str14, DATA14);
        Intrinsics.checkParameterIsNotNull(str15, DATA15);
        Intrinsics.checkParameterIsNotNull(str16, DATA16);
        Intrinsics.checkParameterIsNotNull(str17, DATA17);
        Intrinsics.checkParameterIsNotNull(str18, DATA18);
        Intrinsics.checkParameterIsNotNull(str19, DATA19);
        Intrinsics.checkParameterIsNotNull(str20, DATA20);
        this._id = j;
        this.data1 = str;
        this.data2 = str2;
        this.data3 = str3;
        this.data4 = str4;
        this.data5 = str5;
        this.data6 = str6;
        this.data7 = str7;
        this.data8 = str8;
        this.data9 = str9;
        this.data10 = str10;
        this.data11 = str11;
        this.data12 = str12;
        this.data13 = str13;
        this.data14 = str14;
        this.data15 = str15;
        this.data16 = str16;
        this.data17 = str17;
        this.data18 = str18;
        this.data19 = str19;
        this.data20 = str20;
    }

    public /* synthetic */ CoreEntity(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0 : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? "" : str5, (i & 64) != 0 ? "" : str6, (i & 128) != 0 ? "" : str7, (i & 256) != 0 ? "" : str8, (i & 512) != 0 ? "" : str9, (i & 1024) != 0 ? "" : str10, (i & 2048) != 0 ? "" : str11, (i & 4096) != 0 ? "" : str12, (i & 8192) != 0 ? "" : str13, (i & 16384) != 0 ? "" : str14, (i & 32768) != 0 ? "" : str15, (i & 65536) != 0 ? "" : str16, (i & 131072) != 0 ? "" : str17, (i & 262144) != 0 ? "" : str18, (i & 524288) != 0 ? "" : str19, (i & 1048576) != 0 ? "" : str20);
    }
}
