package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class rgb implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9468a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rgb(int i, ArrayList arrayList) {
        this.b = i;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f9468a;
        int i2 = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return dic.a((List) obj, be8.a("getSubMediaSet, invalid index=", i2, ",mLabelAlbums size = "));
            default:
                return "updateAlbumFilterDirs " + que.b.a(((n05) ((o05) obj).f11770a).d()) + "," + i2;
        }
    }

    public /* synthetic */ rgb(o05 o05, int i) {
        this.c = o05;
        this.b = i;
    }
}
