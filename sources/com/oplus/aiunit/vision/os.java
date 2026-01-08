package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ActionBuilder.kt */
@SourceDebugExtension({"SMAP\nActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/ActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes8.dex */
public abstract class os {

    /* renamed from: a  reason: collision with root package name */
    public TrackCallerEntry f8198a;
    public WeakReference<gxc.a> b;
    public WeakReference<Lifecycle> c;

    public final HashMap<String, Object> a() {
        HashMap<String, Object> b = b();
        b.put("track_caller_entry", this.f8198a);
        b.put("menu_event_notifier", this.b);
        b.put("key_lifecycle_ref", this.c);
        return b;
    }

    public abstract HashMap<String, Object> b();

    public final void c(gxc.a aVar) {
        this.b = new WeakReference<>(aVar);
    }

    public final void d(Lifecycle lifecycle) {
        this.c = new WeakReference<>(lifecycle);
    }
}
