package com.oplus.aiunit.travelalbum.data;

import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.vdo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ConfigData extends BaseConfigData {
    public final int c;
    public final String d;
    public final String e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigData(int i, String str, String str2) {
        super(str, str2);
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(str2, "subAppTag");
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    public static /* synthetic */ ConfigData copy$default(ConfigData configData, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = configData.c;
        }
        if ((i2 & 2) != 0) {
            str = configData.d;
        }
        if ((i2 & 4) != 0) {
            str2 = configData.e;
        }
        return configData.copy(i, str, str2);
    }

    public final int component1() {
        return this.c;
    }

    public final String component2() {
        return this.d;
    }

    public final String component3() {
        return this.e;
    }

    public final ConfigData copy(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(str2, "subAppTag");
        return new ConfigData(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConfigData)) {
            return false;
        }
        ConfigData configData = (ConfigData) obj;
        if (this.c == configData.c && Intrinsics.areEqual(this.d, configData.d) && Intrinsics.areEqual(this.e, configData.e)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.travelalbum.data.BaseConfigData
    public String getAppTag() {
        return this.d;
    }

    @Override // com.oplus.aiunit.travelalbum.data.BaseConfigData
    public String getSubAppTag() {
        return this.e;
    }

    public final int getType() {
        return this.c;
    }

    public int hashCode() {
        return this.e.hashCode() + nl.b(this.d, Integer.hashCode(this.c) * 31, 31);
    }

    public String toString() {
        int i = this.c;
        String str = this.d;
        return vdo.a(s13.b("ConfigData(type=", i, ", appTag=", str, ", subAppTag="), this.e, ")");
    }
}
