package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkStyleItemViewData.kt */
/* loaded from: classes10.dex */
public final class pzn extends sl6 {

    /* renamed from: a  reason: collision with root package name */
    public final String f8760a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public boolean h;

    public /* synthetic */ pzn(String str, String str2, String str3, int i) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : null, (i & 128) != 0, (i & 16) != 0 ? "" : null, (i & 32) != 0 ? "" : null, (i & 64) != 0 ? "" : null);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pzn(String str, String str2, String str3, String str4, boolean z, String str5, String str6, String str7) {
        super(0, false, false, false, 0, null, 0, 0, null, null, 0, false, false, false, false, false, false, 0.0f, null, 0, 0.0f, 0, null, null, 16777215, null);
        Intrinsics.checkNotNullParameter(str, "styleId");
        this.f8760a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = z;
    }
}
