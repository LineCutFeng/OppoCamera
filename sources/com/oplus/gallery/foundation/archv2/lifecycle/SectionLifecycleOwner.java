package com.oplus.gallery.foundation.archv2.lifecycle;

import androidx.annotation.MainThread;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.onj;
import com.oplus.aiunit.vision.tca;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionLifecycleOwner.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/lifecycle/SectionLifecycleOwner;", "Lcom/oplus/aiunit/vision/tca;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LifecycleOwner;", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SectionLifecycleOwner<T extends tca> implements LifecycleOwner {

    /* renamed from: a  reason: collision with root package name */
    public final T f13953a;
    public final LifecycleRegistry b;
    public final onj c;

    /* compiled from: SectionLifecycleOwner.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13954a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f13954a = iArr;
        }
    }

    public SectionLifecycleOwner(T t) {
        Intrinsics.checkNotNullParameter(t, "lifecycleObserver");
        this.f13953a = t;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.b = lifecycleRegistry;
        onj onj = new onj(this);
        lifecycleRegistry.addObserver(onj);
        this.c = onj;
    }

    @MainThread
    public final void a(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        LifecycleRegistry lifecycleRegistry = this.b;
        Lifecycle.State currentState = lifecycleRegistry.getCurrentState();
        if (currentState == Lifecycle.State.DESTROYED) {
            kg8.K("SectionLifecycleOwner", "dispatchLifecycleEvent: It's already on DESTROYED state.", null);
        } else if (currentState == event.getTargetState()) {
            kg8.K("SectionLifecycleOwner", "dispatchLifecycleEvent: It's already on " + event.getTargetState() + " state.", null);
        } else {
            lifecycleRegistry.handleLifecycleEvent(event);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }
}
