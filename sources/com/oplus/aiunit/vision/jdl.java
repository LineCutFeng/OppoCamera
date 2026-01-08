package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Objects;

/* compiled from: StreamPlay.java */
/* loaded from: classes7.dex */
public class jdl {
    @SerializedName("callerAppName")

    /* renamed from: a  reason: collision with root package name */
    protected String f5852a = null;
    @SerializedName("streamPlayCmdType")
    protected String b = null;

    /* compiled from: StreamPlay.java */
    /* loaded from: classes7.dex */
    public class a {
        @SerializedName(Constants.MessagerConstants.INTENT_KEY)

        /* renamed from: a  reason: collision with root package name */
        public String f5853a = null;
    }

    public final String a() {
        return this.f5852a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        jdl jdl = (jdl) obj;
        String str = this.f5852a;
        if (str != null && !str.equals(jdl.f5852a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null || str2.equals(jdl.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f5852a, this.b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StreamPlay{mCallerAppName='");
        sb.append(this.f5852a);
        sb.append("', mStreamPlayCmdType='");
        return vdo.a(sb, this.b, "'}");
    }
}
