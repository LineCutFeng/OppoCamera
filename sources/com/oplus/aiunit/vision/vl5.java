package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DisplayFoldModeManagerImpl.kt */
@SourceDebugExtension({"SMAP\nDisplayFoldModeManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisplayFoldModeManagerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/DisplayFoldModeManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,158:1\n1#2:159\n1855#3,2:160\n*S KotlinDebug\n*F\n+ 1 DisplayFoldModeManagerImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/DisplayFoldModeManagerImpl\n*L\n118#1:160,2\n*E\n"})
/* loaded from: classes9.dex */
public final class vl5 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f11314a;
    public final Lazy b;
    public final LinkedHashSet c = new LinkedHashSet();
    public final ReentrantReadWriteLock d = new ReentrantReadWriteLock();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final a f = new a();
    public final Lazy g;
    public final Lazy h;

    public vl5(Context context, m7a m7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11314a = LazyKt.lazy(new yl5(m7a));
        this.b = LazyKt.lazy(new xl5(context));
        this.g = LazyKt.lazy(new wl5(context));
        this.h = LazyKt.lazy(new am5(this, context));
    }

    public final IDisplay.a a() {
        boolean z;
        if (!((Boolean) this.f11314a.getValue()).booleanValue()) {
            return IDisplay.a.b.f14137a;
        }
        Display display = (Display) this.g.getValue();
        if (display == null) {
            return IDisplay.a.c.f14138a;
        }
        Display display2 = (Display) this.h.getValue();
        if (display2 == null) {
            return IDisplay.a.c.f14138a;
        }
        boolean z2 = false;
        if (display.getState() != 1) {
            z = true;
        } else {
            z = false;
        }
        if (display2.getState() != 1) {
            z2 = true;
        }
        if (z) {
            return IDisplay.a.c.f14138a;
        }
        if (z2) {
            return IDisplay.a.C0788a.f14136a;
        }
        return IDisplay.a.c.f14138a;
    }

    /* compiled from: DisplayFoldModeManagerImpl.kt */
    /* loaded from: classes9.dex */
    public final class a implements DisplayManager.DisplayListener {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        /* JADX INFO: finally extract failed */
        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i) {
            boolean z;
            vl5 vl5 = vl5.this;
            Display display = (Display) vl5.g.getValue();
            boolean z2 = true;
            if (display == null || i != display.getDisplayId()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                Display display2 = (Display) vl5.h.getValue();
                if (display2 == null || i != display2.getDisplayId()) {
                    z2 = false;
                }
                if (!z2) {
                    return;
                }
            }
            IDisplay.a a2 = vl5.a();
            ReentrantReadWriteLock.ReadLock readLock = vl5.d.readLock();
            Intrinsics.checkNotNullExpressionValue(readLock, "readLock(...)");
            readLock.lock();
            try {
                List<IDisplay.b> list = CollectionsKt.toList(vl5.c);
                readLock.unlock();
                for (IDisplay.b bVar : list) {
                    bVar.a(a2);
                }
            } catch (Throwable th) {
                readLock.unlock();
                throw th;
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i) {
        }
    }
}
