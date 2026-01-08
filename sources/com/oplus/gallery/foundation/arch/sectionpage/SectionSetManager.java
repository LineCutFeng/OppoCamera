package com.oplus.gallery.foundation.arch.sectionpage;

import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.cla;
import com.oplus.aiunit.vision.ela;
import com.oplus.aiunit.vision.uha;
import com.oplus.aiunit.vision.zka;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SectionPage.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/foundation/arch/sectionpage/SectionSetManager;", "Lcom/oplus/aiunit/vision/ela;", "Landroidx/lifecycle/LifecycleEventObserver;", "libarch_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSectionPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SectionPage.kt\ncom/oplus/gallery/foundation/arch/sectionpage/SectionSetManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,412:1\n1855#2,2:413\n1855#2,2:415\n1855#2,2:417\n1855#2,2:419\n1855#2,2:421\n1855#2,2:423\n1855#2,2:425\n1855#2,2:427\n1855#2,2:429\n1747#2,3:431\n1855#2,2:434\n1747#2,3:436\n1747#2,3:439\n1747#2,3:442\n1747#2,3:445\n1855#2,2:448\n1855#2,2:450\n1855#2,2:452\n1855#2,2:454\n1855#2,2:456\n1855#2,2:458\n*S KotlinDebug\n*F\n+ 1 SectionPage.kt\ncom/oplus/gallery/foundation/arch/sectionpage/SectionSetManager\n*L\n219#1:413,2\n228#1:415,2\n237#1:417,2\n246#1:419,2\n255#1:421,2\n264#1:423,2\n273#1:425,2\n282#1:427,2\n291#1:429,2\n310#1:431,3\n318#1:434,2\n330#1:436,3\n339#1:439,3\n348#1:442,3\n357#1:445,3\n365#1:448,2\n374#1:450,2\n384#1:452,2\n393#1:454,2\n399#1:456,2\n408#1:458,2\n*E\n"})
/* loaded from: classes9.dex */
public class SectionSetManager implements ela, LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public final cla<?, ?> f13947a;
    public final Map<Class<? extends zka>, zka> b;

    /* compiled from: SectionPage.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13948a;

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
            f13948a = iArr;
        }
    }

    public SectionSetManager(cla<?, ?> cla) {
        Intrinsics.checkNotNullParameter(cla, "sectionPage");
        this.f13947a = cla;
        this.b = cla.Z();
        cla.d().addObserver(this);
        Object B0 = cla.B0();
        if (B0 instanceof uha) {
            ((uha) B0).f(cla.d());
        }
    }

    @Override // com.oplus.aiunit.vision.ela
    public final <T extends zka> T a(Class<? extends T> cls) {
        Intrinsics.checkNotNullParameter(cls, "name");
        zka zka = this.b.get(cls);
        if (zka instanceof zka) {
            return (T) zka;
        }
        return null;
    }

    public final void b(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        for (zka zka : this.b.values()) {
            zka.d(bVar);
        }
    }

    public final boolean c() {
        boolean z;
        Map<Class<? extends zka>, zka> map = this.b;
        Collection<zka> values = map.values();
        boolean z2 = false;
        if (!(values instanceof Collection) || !values.isEmpty()) {
            for (zka zka : values) {
                if (zka.z()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (z) {
            return true;
        }
        for (zka zka2 : map.values()) {
            z2 |= zka2.m(z2);
        }
        return z2;
    }

    public final void d(View view) {
        Intrinsics.checkNotNullParameter(view, "contentView");
        for (zka zka : this.b.values()) {
            zka.j(view);
        }
    }

    public final void e() {
        for (zka zka : this.b.values()) {
            zka.s();
        }
    }

    public final void f(boolean z) {
        for (zka zka : this.b.values()) {
            zka.h(z);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<zka> iterator() {
        return this.b.values().iterator();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        int i = a.f13948a[event.ordinal()];
        Map<Class<? extends zka>, zka> map = this.b;
        switch (i) {
            case 1:
                for (zka zka : map.values()) {
                    zka.t();
                }
                return;
            case 2:
                for (zka zka2 : map.values()) {
                    zka2.e();
                }
                return;
            case 3:
                for (zka zka3 : map.values()) {
                    zka3.l();
                }
                return;
            case 4:
                for (zka zka4 : map.values()) {
                    zka4.b();
                }
                return;
            case 5:
                for (zka zka5 : map.values()) {
                    zka5.c();
                }
                return;
            case 6:
                for (zka zka6 : map.values()) {
                    zka6.n();
                }
                cla<?, ?> cla = this.f13947a;
                cla.d().removeObserver(this);
                Object B0 = cla.B0();
                if (B0 instanceof uha) {
                    ((uha) B0).f(null);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
