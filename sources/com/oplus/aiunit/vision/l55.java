package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import java.util.LinkedHashMap;

/* compiled from: DataReq.java */
/* loaded from: classes9.dex */
public abstract class l55<T> implements s7a<z7a, ContentProviderOperation> {

    /* renamed from: a  reason: collision with root package name */
    public final int f6622a;
    public final int b;
    public final int c;
    public final String d;
    public final LinkedHashMap<String, String> e;

    /* compiled from: DataReq.java */
    /* loaded from: classes9.dex */
    public static abstract class a<T> {

        /* renamed from: a  reason: collision with root package name */
        public int f6623a;
        public int b;
        public final int c;
        public String d;
        public final LinkedHashMap<String, String> e = new LinkedHashMap<>();

        public a(int i) {
            this.c = i;
        }
    }

    public l55(a<T> aVar) {
        this.f6622a = aVar.f6623a;
        this.c = aVar.c;
        this.b = aVar.b;
        this.d = aVar.d;
        this.e = aVar.e;
    }
}
