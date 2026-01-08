package com.oplus.gallery.foundation.arch.sectionpage;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.gla;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.uha;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PageViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/foundation/arch/sectionpage/SectionViewModelSetManager;", "Lcom/oplus/gallery/foundation/arch/sectionpage/ISectionViewModelSet;", com.baidu.mapauto.auth.net.a.b, "libarch_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageViewModel.kt\ncom/oplus/gallery/foundation/arch/sectionpage/SectionViewModelSetManager\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,236:1\n215#2,2:237\n1855#3,2:239\n1855#3,2:241\n1855#3,2:243\n1855#3,2:245\n1855#3,2:247\n1855#3,2:249\n1855#3,2:251\n*S KotlinDebug\n*F\n+ 1 PageViewModel.kt\ncom/oplus/gallery/foundation/arch/sectionpage/SectionViewModelSetManager\n*L\n123#1:237,2\n157#1:239,2\n166#1:241,2\n175#1:243,2\n184#1:245,2\n193#1:247,2\n202#1:249,2\n211#1:251,2\n*E\n"})
/* loaded from: classes9.dex */
public class SectionViewModelSetManager implements ISectionViewModelSet {

    /* renamed from: a  reason: collision with root package name */
    public final uha f13949a;
    public final LinkedHashMap b;

    /* compiled from: PageViewModel.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final gla f13950a;
        public boolean b = false;

        public a(gla gla) {
            Intrinsics.checkNotNullParameter(gla, "viewModel");
            this.f13950a = gla;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13950a, aVar.f13950a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (this.f13950a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SectionViewModelWrapper(viewModel=");
            sb.append(this.f13950a);
            sb.append(", inUsing=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: PageViewModel.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13951a;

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
            f13951a = iArr;
        }
    }

    public SectionViewModelSetManager(uha uha) {
        Intrinsics.checkNotNullParameter(uha, "pageViewModel");
        this.f13949a = uha;
        Lifecycle d = uha.d();
        if (d != null) {
            d.addObserver(this);
        }
        Map<Class<? extends gla>, gla> g = uha.g();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Class<? extends gla>, gla> entry : g.entrySet()) {
            linkedHashMap.put(entry.getKey(), new a(entry.getValue()));
        }
        this.b = linkedHashMap;
    }

    @Override // com.oplus.gallery.foundation.arch.sectionpage.ISectionViewModelSet
    public final <T extends gla> T a(Class<? extends T> cls) {
        boolean z;
        Intrinsics.checkNotNullParameter(cls, "name");
        a aVar = (a) this.b.get(cls);
        if (aVar == null || aVar.b) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            aVar.b = true;
            aVar.f13950a.b();
        }
        if (aVar != null) {
            return (T) aVar.f13950a;
        }
        return null;
    }

    public final void b() {
        for (a aVar : this.b.values()) {
            aVar.f13950a.d();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        int i = b.f13951a[event.ordinal()];
        LinkedHashMap linkedHashMap = this.b;
        switch (i) {
            case 1:
                for (a aVar : linkedHashMap.values()) {
                    aVar.f13950a.onCreate();
                }
                return;
            case 2:
                for (a aVar2 : linkedHashMap.values()) {
                    aVar2.f13950a.onStart();
                }
                return;
            case 3:
                for (a aVar3 : linkedHashMap.values()) {
                    aVar3.f13950a.onResume();
                }
                return;
            case 4:
                for (a aVar4 : linkedHashMap.values()) {
                    aVar4.f13950a.onPause();
                }
                return;
            case 5:
                for (a aVar5 : linkedHashMap.values()) {
                    aVar5.f13950a.onStop();
                }
                return;
            case 6:
                for (a aVar6 : linkedHashMap.values()) {
                    aVar6.f13950a.onDestroy();
                }
                Lifecycle d = this.f13949a.d();
                if (d != null) {
                    d.removeObserver(this);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
