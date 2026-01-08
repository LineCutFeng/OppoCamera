package com.oplus.aiunit.travelalbum.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class BaseConfigData {

    /* renamed from: a  reason: collision with root package name */
    public final String f1730a;
    public final String b;

    public BaseConfigData() {
        this(null, null, 3, null);
    }

    public String getAppTag() {
        return this.f1730a;
    }

    public String getSubAppTag() {
        return this.b;
    }

    public BaseConfigData(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appTag");
        this.f1730a = str;
        this.b = str2;
    }

    public /* synthetic */ BaseConfigData(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
