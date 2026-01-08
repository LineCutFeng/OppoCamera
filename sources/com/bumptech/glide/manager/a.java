package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.manager.b;
import com.oplus.aiunit.vision.fvi;
import com.oplus.aiunit.vision.ivi;
import com.oplus.aiunit.vision.l9n;
import com.oplus.aiunit.vision.rmb;
import java.util.HashMap;

/* compiled from: LifecycleRequestManagerRetriever.java */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1275a = new HashMap();
    @NonNull
    public final b.AbstractC0063b b;

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* loaded from: classes5.dex */
    public final class b implements ivi {
        public b(a aVar, FragmentManager fragmentManager) {
        }
    }

    public a(@NonNull b.AbstractC0063b bVar) {
        this.b = bVar;
    }

    public final fvi a(Context context, com.bumptech.glide.a aVar, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z) {
        l9n.a();
        l9n.a();
        HashMap hashMap = this.f1275a;
        fvi fvi = (fvi) hashMap.get(lifecycle);
        if (fvi != null) {
            return fvi;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        b bVar = new b(this, fragmentManager);
        ((b.a) this.b).getClass();
        fvi fvi2 = new fvi(aVar, lifecycleLifecycle, bVar, context);
        hashMap.put(lifecycle, fvi2);
        lifecycleLifecycle.b(new C0062a(lifecycle));
        if (z) {
            fvi2.onStart();
        }
        return fvi2;
    }

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0062a implements rmb {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Lifecycle f1276a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public C0062a(Lifecycle lifecycle) {
            this.f1276a = lifecycle;
        }

        @Override // com.oplus.aiunit.vision.rmb
        public final void onDestroy() {
            a.this.f1275a.remove(this.f1276a);
        }

        @Override // com.oplus.aiunit.vision.rmb
        public final void onStart() {
        }

        @Override // com.oplus.aiunit.vision.rmb
        public final void onStop() {
        }
    }
}
