package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupRequestParam.kt */
/* loaded from: classes8.dex */
public final class zf9 {
    @SerializedName("varRequestList")

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<a> f12974a = new ArrayList<>();

    /* compiled from: GroupRequestParam.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @SerializedName("groupName")

        /* renamed from: a  reason: collision with root package name */
        private String f12975a;
        @SerializedName("moduleReqs")
        private ArrayList<Object> b;
        @SerializedName("type")
        private Integer c;

        public final void a(String str) {
            this.f12975a = str;
        }

        public final void b() {
            this.c = null;
        }
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "groupName");
        a aVar = new a();
        aVar.a(str);
        aVar.b();
        this.f12974a.add(aVar);
    }

    public final ArrayList<a> b() {
        return this.f12974a;
    }
}
