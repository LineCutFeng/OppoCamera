package com.oplus.aiunit.vision;

import androidx.tracing.Trace;
import com.bumptech.glide.Registry;
import com.bumptech.glide.a;
import com.bumptech.glide.module.AppGlideModule;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RegistryFactory.java */
/* loaded from: classes5.dex */
public final class rni implements a79<Registry> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f9552a;
    public final /* synthetic */ a b;
    public final /* synthetic */ List c;

    public rni(a aVar, ArrayList arrayList, AppGlideModule appGlideModule) {
        this.b = aVar;
        this.c = arrayList;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.a79
    public final Registry get() {
        if (!this.f9552a) {
            Trace.beginSection("Glide registry");
            this.f9552a = true;
            try {
                return sni.a(this.b, this.c);
            } finally {
                this.f9552a = false;
                Trace.endSection();
            }
        } else {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
    }
}
