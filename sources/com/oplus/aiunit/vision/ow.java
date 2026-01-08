package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskState;
import com.oplus.dmp.sdk.aiask.data.Reference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAskResultData.kt */
/* loaded from: classes8.dex */
public final class ow {

    /* renamed from: a  reason: collision with root package name */
    public AIAskState<?, ?> f8247a;
    public transient AIAskState<?, ?> b;
    public boolean c;
    public transient Boolean d;
    public transient boolean e;
    public transient boolean f;
    public String g;
    public String h;
    public String i;
    public StringBuilder j;
    public boolean k;
    public CopyOnWriteArrayList<Reference> l;
    public CopyOnWriteArrayList<String> m;

    public ow() {
        this(null, false, null, null, false, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow)) {
            return false;
        }
        ow owVar = (ow) obj;
        if (Intrinsics.areEqual(this.f8247a, owVar.f8247a) && Intrinsics.areEqual(this.b, owVar.b) && this.c == owVar.c && Intrinsics.areEqual(this.d, owVar.d) && this.e == owVar.e && this.f == owVar.f && Intrinsics.areEqual(this.g, owVar.g) && Intrinsics.areEqual(this.h, owVar.h) && Intrinsics.areEqual(this.i, owVar.i) && Intrinsics.areEqual(this.j, owVar.j) && this.k == owVar.k && Intrinsics.areEqual(this.l, owVar.l) && Intrinsics.areEqual(this.m, owVar.m)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        AIAskState<?, ?> aIAskState = this.f8247a;
        int i6 = 0;
        if (aIAskState == null) {
            i = 0;
        } else {
            i = aIAskState.hashCode();
        }
        int i7 = i * 31;
        AIAskState<?, ?> aIAskState2 = this.b;
        if (aIAskState2 == null) {
            i2 = 0;
        } else {
            i2 = aIAskState2.hashCode();
        }
        int a2 = rd5.a(this.c, (i7 + i2) * 31, 31);
        Boolean bool = this.d;
        if (bool == null) {
            i3 = 0;
        } else {
            i3 = bool.hashCode();
        }
        int a3 = rd5.a(this.f, rd5.a(this.e, (a2 + i3) * 31, 31), 31);
        String str = this.g;
        if (str == null) {
            i4 = 0;
        } else {
            i4 = str.hashCode();
        }
        int i8 = (a3 + i4) * 31;
        String str2 = this.h;
        if (str2 == null) {
            i5 = 0;
        } else {
            i5 = str2.hashCode();
        }
        int i9 = (i8 + i5) * 31;
        String str3 = this.i;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return this.m.hashCode() + ((this.l.hashCode() + rd5.a(this.k, (this.j.hashCode() + ((i9 + i6) * 31)) * 31, 31)) * 31);
    }

    public final String toString() {
        AIAskState<?, ?> aIAskState = this.f8247a;
        AIAskState<?, ?> aIAskState2 = this.b;
        boolean z = this.c;
        Boolean bool = this.d;
        boolean z2 = this.e;
        boolean z3 = this.f;
        String str = this.g;
        String str2 = this.h;
        String str3 = this.i;
        StringBuilder sb = this.j;
        boolean z4 = this.k;
        CopyOnWriteArrayList<Reference> copyOnWriteArrayList = this.l;
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = this.m;
        StringBuilder sb2 = new StringBuilder("AiAskResultData(aiAskState=");
        sb2.append(aIAskState);
        sb2.append(", lastAIAskState=");
        sb2.append(aIAskState2);
        sb2.append(", inRequestStage=");
        sb2.append(z);
        sb2.append(", lastInRequestState=");
        sb2.append(bool);
        sb2.append(", innerViewNeedAnimation=");
        cm0.b(sb2, z2, ", innerViewResultAnimation=", z3, ", queryId=");
        ydo.a(sb2, str, ", currentQuery=", str2, ", currentQueryId=");
        sb2.append(str3);
        sb2.append(", content=");
        sb2.append((Object) sb);
        sb2.append(", hasCompleted=");
        sb2.append(z4);
        sb2.append(", references=");
        sb2.append(copyOnWriteArrayList);
        sb2.append(", queries=");
        sb2.append(copyOnWriteArrayList2);
        sb2.append(")");
        return sb2.toString();
    }

    public ow(AIAskState aIAskState, boolean z, String str, StringBuilder sb, boolean z2, CopyOnWriteArrayList copyOnWriteArrayList, CopyOnWriteArrayList copyOnWriteArrayList2, int i) {
        aIAskState = (i & 1) != 0 ? null : aIAskState;
        z = (i & 4) != 0 ? false : z;
        boolean z3 = (i & 16) != 0;
        str = (i & 64) != 0 ? null : str;
        sb = (i & 512) != 0 ? new StringBuilder() : sb;
        z2 = (i & 1024) != 0 ? false : z2;
        copyOnWriteArrayList = (i & 2048) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
        copyOnWriteArrayList2 = (i & 4096) != 0 ? new CopyOnWriteArrayList() : copyOnWriteArrayList2;
        Intrinsics.checkNotNullParameter(sb, "content");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "references");
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList2, "queries");
        this.f8247a = aIAskState;
        this.b = null;
        this.c = z;
        this.d = null;
        this.e = z3;
        this.f = false;
        this.g = str;
        this.h = null;
        this.i = null;
        this.j = sb;
        this.k = z2;
        this.l = copyOnWriteArrayList;
        this.m = copyOnWriteArrayList2;
    }
}
