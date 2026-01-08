package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;

/* compiled from: ParseDetail.java */
/* loaded from: classes9.dex */
public final class hte {

    /* renamed from: a  reason: collision with root package name */
    public final long f5223a;
    public final int b;
    public String c;
    public long d;
    public long e;
    public long f;
    public long g;
    public String h;
    public final StringBuilder i = new StringBuilder();

    public hte(int i, long j) {
        this.b = i;
        this.f5223a = j;
    }

    public final void a(String str) {
        mu4.c(this.i, "<", str, ">");
    }

    public final void b(String str, String str2) {
        StringBuilder sb = this.i;
        ydo.a(sb, "<", str, EventType.EventAssociationExtra.JOINT, str2);
        sb.append(">");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParseDetail{mediaId=");
        sb.append(this.f5223a);
        sb.append(", from=");
        sb.append(this.b);
        sb.append(", reason=");
        sb.append(this.c);
        sb.append(", dateTaken=");
        sb.append(this.d);
        sb.append(", oldDateTaken=");
        sb.append(this.e);
        sb.append(", dateModified=");
        sb.append(this.f);
        sb.append(", oldDateModified=");
        sb.append(this.g);
        sb.append(", filePath='");
        xr4.c(que.b, this.h, sb, "', processInfo=");
        sb.append(this.i.toString());
        sb.append('}');
        return sb.toString();
    }
}
