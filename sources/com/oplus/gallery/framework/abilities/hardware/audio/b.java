package com.oplus.gallery.framework.abilities.hardware.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.m7a;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.rn9;
import com.oplus.aiunit.vision.sn9;
import com.oplus.aiunit.vision.tn9;
import com.oplus.aiunit.vision.v3a;
import com.oplus.aiunit.vision.zt4;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HardwareAudioVolumeImpl.kt */
@SourceDebugExtension({"SMAP\nHardwareAudioVolumeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareAudioVolumeImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/audio/HardwareAudioVolumeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,252:1\n1855#2,2:253\n1855#2,2:255\n*S KotlinDebug\n*F\n+ 1 HardwareAudioVolumeImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/audio/HardwareAudioVolumeImpl\n*L\n166#1:253,2\n97#1:255,2\n*E\n"})
/* loaded from: classes9.dex */
public final class b implements v3a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14143a;
    public final h7a b;
    public final Lazy c;
    public boolean d;
    public final sn9 e;
    public final rn9 f;
    public final HashMap<String, IAudioVolumeController> g;
    public BroadcastReceiver h;
    public final CopyOnWriteArrayList<a> i;

    /* compiled from: HardwareAudioVolumeImpl.kt */
    /* loaded from: classes9.dex */
    public interface a {
        void a(Intent intent);
    }

    public b(Context context, m7a m7a) {
        boolean z;
        Boolean l6;
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14143a = context;
        this.b = m7a;
        Lazy lazy = LazyKt.lazy(new tn9(this));
        this.c = lazy;
        if (m7a == null || (l6 = m7a.l6("video_auto_play", ((Boolean) lazy.getValue()).booleanValue())) == null) {
            z = true;
        } else {
            z = l6.booleanValue();
        }
        this.d = z;
        sn9 sn9 = new sn9(this);
        this.e = sn9;
        rn9 rn9 = new rn9(this);
        this.f = rn9;
        this.g = new HashMap<>();
        this.i = new CopyOnWriteArrayList<>();
        nt ntVar = nt.f7752a;
        nt.a(sn9);
        if (m7a != null) {
            m7a.Y7("video_auto_play", rn9);
        }
    }

    @Override // com.oplus.aiunit.vision.v3a
    public final IAudioVolumeController L3(String str) {
        IAudioVolumeController iAudioVolumeController;
        Intrinsics.checkNotNullParameter(str, "uniqueName");
        synchronized (this) {
            iAudioVolumeController = this.g.get(str);
        }
        return iAudioVolumeController;
    }

    @Override // com.oplus.aiunit.vision.v3a
    public final a b1(String str, boolean z) {
        a aVar;
        Intrinsics.checkNotNullParameter(str, "uniqueName");
        synchronized (this) {
            if (Intrinsics.areEqual(str, "")) {
                str = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            }
            aVar = new a(this.f14143a, this, z);
            this.g.put(str, aVar);
        }
        return aVar;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.g.clear();
            this.i.clear();
            BroadcastReceiver broadcastReceiver = this.h;
            if (broadcastReceiver != null) {
                nf2 nf2 = nf2.f7573a;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                nf2.getClass();
                nf2.i(context, broadcastReceiver);
            }
            this.h = null;
            nt ntVar = nt.f7752a;
            nt.d(this.e);
            h7a h7a = this.b;
            if (h7a != null) {
                h7a.i8("video_auto_play", this.f);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
