package com.oplus.aiunit.aikit.base.http.utils;

import android.content.Context;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.ydo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OdinHeaderConfig {
    private final String aiunitPlgVersion;
    private final String aiunitVersion;
    private final String appPackageName;
    private final String appTag;
    private final String bc;
    private final Context context;
    private final boolean isSellMode;

    public OdinHeaderConfig(Context context, String str, String str2, String str3, String str4, boolean z, String str5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "aiunitVersion");
        Intrinsics.checkNotNullParameter(str2, "aiunitPlgVersion");
        Intrinsics.checkNotNullParameter(str3, "appPackageName");
        Intrinsics.checkNotNullParameter(str4, "appTag");
        this.context = context;
        this.aiunitVersion = str;
        this.aiunitPlgVersion = str2;
        this.appPackageName = str3;
        this.appTag = str4;
        this.isSellMode = z;
        this.bc = str5;
    }

    public static /* synthetic */ OdinHeaderConfig copy$default(OdinHeaderConfig odinHeaderConfig, Context context, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            context = odinHeaderConfig.context;
        }
        if ((i & 2) != 0) {
            str = odinHeaderConfig.aiunitVersion;
        }
        if ((i & 4) != 0) {
            str2 = odinHeaderConfig.aiunitPlgVersion;
        }
        if ((i & 8) != 0) {
            str3 = odinHeaderConfig.appPackageName;
        }
        if ((i & 16) != 0) {
            str4 = odinHeaderConfig.appTag;
        }
        if ((i & 32) != 0) {
            z = odinHeaderConfig.isSellMode;
        }
        if ((i & 64) != 0) {
            str5 = odinHeaderConfig.bc;
        }
        return odinHeaderConfig.copy(context, str, str2, str3, str4, z, str5);
    }

    public final Context component1() {
        return this.context;
    }

    public final String component2() {
        return this.aiunitVersion;
    }

    public final String component3() {
        return this.aiunitPlgVersion;
    }

    public final String component4() {
        return this.appPackageName;
    }

    public final String component5() {
        return this.appTag;
    }

    public final boolean component6() {
        return this.isSellMode;
    }

    public final String component7() {
        return this.bc;
    }

    public final OdinHeaderConfig copy(Context context, String str, String str2, String str3, String str4, boolean z, String str5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "aiunitVersion");
        Intrinsics.checkNotNullParameter(str2, "aiunitPlgVersion");
        Intrinsics.checkNotNullParameter(str3, "appPackageName");
        Intrinsics.checkNotNullParameter(str4, "appTag");
        return new OdinHeaderConfig(context, str, str2, str3, str4, z, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OdinHeaderConfig)) {
            return false;
        }
        OdinHeaderConfig odinHeaderConfig = (OdinHeaderConfig) obj;
        if (Intrinsics.areEqual(this.context, odinHeaderConfig.context) && Intrinsics.areEqual(this.aiunitVersion, odinHeaderConfig.aiunitVersion) && Intrinsics.areEqual(this.aiunitPlgVersion, odinHeaderConfig.aiunitPlgVersion) && Intrinsics.areEqual(this.appPackageName, odinHeaderConfig.appPackageName) && Intrinsics.areEqual(this.appTag, odinHeaderConfig.appTag) && this.isSellMode == odinHeaderConfig.isSellMode && Intrinsics.areEqual(this.bc, odinHeaderConfig.bc)) {
            return true;
        }
        return false;
    }

    public final String getAiunitPlgVersion() {
        return this.aiunitPlgVersion;
    }

    public final String getAiunitVersion() {
        return this.aiunitVersion;
    }

    public final String getAppPackageName() {
        return this.appPackageName;
    }

    public final String getAppTag() {
        return this.appTag;
    }

    public final String getBc() {
        return this.bc;
    }

    public final Context getContext() {
        return this.context;
    }

    public int hashCode() {
        int i;
        int a2 = rd5.a(this.isSellMode, nl.b(this.appTag, nl.b(this.appPackageName, nl.b(this.aiunitPlgVersion, nl.b(this.aiunitVersion, this.context.hashCode() * 31, 31), 31), 31), 31), 31);
        String str = this.bc;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return a2 + i;
    }

    public final boolean isSellMode() {
        return this.isSellMode;
    }

    public String toString() {
        Context context = this.context;
        String str = this.aiunitVersion;
        String str2 = this.aiunitPlgVersion;
        String str3 = this.appPackageName;
        String str4 = this.appTag;
        boolean z = this.isSellMode;
        String str5 = this.bc;
        StringBuilder sb = new StringBuilder("OdinHeaderConfig(context=");
        sb.append(context);
        sb.append(", aiunitVersion=");
        sb.append(str);
        sb.append(", aiunitPlgVersion=");
        ydo.a(sb, str2, ", appPackageName=", str3, ", appTag=");
        sb.append(str4);
        sb.append(", isSellMode=");
        sb.append(z);
        sb.append(", bc=");
        return vdo.a(sb, str5, ")");
    }

    public /* synthetic */ OdinHeaderConfig(Context context, String str, String str2, String str3, String str4, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, str3, str4, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : str5);
    }
}
