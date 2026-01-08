package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.language.Soundex;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class bjd {

    /* renamed from: a  reason: collision with root package name */
    public final String f2394a;
    public final List<String> b;

    public bjd() {
        throw null;
    }

    public bjd(String str) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(str, "callStartType");
        Intrinsics.checkNotNullParameter(arrayList, "subType");
        this.f2394a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bjd)) {
            return false;
        }
        bjd bjd = (bjd) obj;
        if (!Intrinsics.areEqual(this.f2394a, bjd.f2394a) || !Intrinsics.areEqual(this.b, bjd.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f2394a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        List<String> list = this.b;
        if (list != null) {
            i2 = list.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        boolean z;
        String str;
        List<String> list = this.b;
        List<String> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = "null";
        } else {
            str = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.DataMigration.SPLIT_TAG, null, null, 0, null, null, 62, null);
        }
        return sd5.a(new StringBuilder(), this.f2394a, Soundex.SILENT_MARKER, str);
    }
}
