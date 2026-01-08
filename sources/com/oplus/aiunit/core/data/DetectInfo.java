package com.oplus.aiunit.core.data;

import com.oplus.aiunit.vision.lg2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bB\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB\u001f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fJ\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u0018\u001a\u00020\nJ\u0006\u0010\u0019\u001a\u00020\nJ\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u000e\u0010\u0010\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/core/data/DetectInfo;", "", "detectName", "", "list", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "enabled", "", "(Ljava/lang/String;Z)V", "runAvailable", "support", "(Ljava/lang/String;ZZ)V", "(Ljava/lang/String;)V", "available", "getDetectName", "()Ljava/lang/String;", "state", "", "unavailableBySelf", "unitList", "getSpecificState", "isAvailable", "isUnAvailableBySelf", "toString", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DetectInfo {
    private boolean available;
    private final String detectName;
    private int state;
    private boolean unavailableBySelf;
    private ArrayList<SimpleUnitInfo> unitList;

    private DetectInfo(String str) {
        this.detectName = str;
        this.unitList = new ArrayList<>();
    }

    public final String getDetectName() {
        return this.detectName;
    }

    public final int getSpecificState() {
        return this.state;
    }

    public final boolean isAvailable() {
        return this.available;
    }

    public final boolean isUnAvailableBySelf() {
        return this.unavailableBySelf;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DetectInfo(");
        sb.append(this.detectName);
        sb.append(", ");
        sb.append(this.state);
        sb.append(" -> ");
        sb.append(this.unitList);
        sb.append(", ");
        sb.append(this.available);
        sb.append(", ");
        return lg2.c(sb, this.unavailableBySelf, ')');
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DetectInfo(String str, ArrayList<SimpleUnitInfo> arrayList) {
        this(str);
        Intrinsics.checkNotNullParameter(str, "detectName");
        Intrinsics.checkNotNullParameter(arrayList, "list");
        this.unitList = arrayList;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            } else if (this.unitList.get(i).isAvailable()) {
                this.available = true;
                this.unavailableBySelf = this.unitList.get(i).isUnsupportedBySelf();
                this.state = this.unitList.get(i).getState();
                break;
            } else {
                i++;
            }
        }
        if (!this.available && (!this.unitList.isEmpty())) {
            this.state = this.unitList.get(0).getState();
            this.unavailableBySelf = this.unitList.get(0).isUnsupportedBySelf();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DetectInfo(String str, boolean z) {
        this(str);
        Intrinsics.checkNotNullParameter(str, "detectName");
        this.available = z;
        this.state = z ? 1 : 0;
        this.unavailableBySelf = !z ? 1 : 0;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public DetectInfo(String str, boolean z, boolean z2) {
        this(str);
        Intrinsics.checkNotNullParameter(str, "detectName");
        this.available = z;
        this.state = z ? 1 : 0;
        this.unavailableBySelf = !z2;
    }
}
