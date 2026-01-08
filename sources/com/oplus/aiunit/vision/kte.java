package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParsingRecords.kt */
/* loaded from: classes8.dex */
public final class kte {

    /* renamed from: a  reason: collision with root package name */
    public final rz9 f6465a;
    public final a b;
    public final b0l c;
    public final pfj d;
    public final List<pb7> e;
    public final List<Object> f;

    /* compiled from: ParsingRecords.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6466a;
        public boolean b;
        public bo4 c;
        public pan d;
        public final Stack<pb7> e;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f6466a == aVar.f6466a && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = rd5.a(this.b, Boolean.hashCode(this.f6466a) * 31, 31);
            bo4 bo4 = this.c;
            int i2 = 0;
            if (bo4 == null) {
                i = 0;
            } else {
                i = bo4.hashCode();
            }
            int i3 = (a2 + i) * 31;
            pan pan = this.d;
            if (pan != null) {
                i2 = pan.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            boolean z = this.f6466a;
            boolean z2 = this.b;
            bo4 bo4 = this.c;
            pan pan = this.d;
            StringBuilder b = nx9.b("ParseCursor(isUnderSolution=", z, ", isUnderScene=", z2, ", currentParsingComponent=");
            b.append(bo4);
            b.append(", currentParsingValueArray=");
            b.append(pan);
            b.append(")");
            return b.toString();
        }

        public a(int i) {
            this.f6466a = false;
            this.b = false;
            this.c = null;
            this.d = null;
            this.e = new Stack<>();
        }
    }

    public kte() {
        throw null;
    }

    public kte(rz9 rz9) {
        a aVar = new a(0);
        b0l b0l = new b0l(0);
        pfj pfj = new pfj(0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Intrinsics.checkNotNullParameter(rz9, EventType.ResidenceFenceExtra.TYPE_HOME);
        Intrinsics.checkNotNullParameter(aVar, "cursor");
        Intrinsics.checkNotNullParameter(b0l, "solutionRecord");
        Intrinsics.checkNotNullParameter(pfj, "sceneRecord");
        Intrinsics.checkNotNullParameter(arrayList, "entityRecords");
        Intrinsics.checkNotNullParameter(arrayList2, "referenceRecords");
        this.f6465a = rz9;
        this.b = aVar;
        this.c = b0l;
        this.d = pfj;
        this.e = arrayList;
        this.f = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kte)) {
            return false;
        }
        kte kte = (kte) obj;
        if (Intrinsics.areEqual(this.f6465a, kte.f6465a) && Intrinsics.areEqual(this.b, kte.b) && Intrinsics.areEqual(this.c, kte.c) && Intrinsics.areEqual(this.d, kte.d) && Intrinsics.areEqual(this.e, kte.e) && Intrinsics.areEqual(this.f, kte.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return this.f.hashCode() + ra3.a(this.e, (hashCode3 + ((hashCode2 + ((hashCode + (this.f6465a.hashCode() * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "ParseRecords(home=" + this.f6465a + ", cursor=" + this.b + ", solutionRecord=" + this.c + ", sceneRecord=" + this.d + ", entityRecords=" + this.e + ", referenceRecords=" + this.f + ")";
    }
}
