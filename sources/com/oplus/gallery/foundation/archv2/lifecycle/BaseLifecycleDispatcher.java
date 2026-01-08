package com.oplus.gallery.foundation.archv2.lifecycle;

import androidx.annotation.MainThread;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.tca;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseLifecycleDispatcher.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/archv2/lifecycle/BaseLifecycleDispatcher;", "Lcom/oplus/aiunit/vision/tca;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LifecycleEventObserver;", "<init>", "()V", "libarchv2_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBaseLifecycleDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLifecycleDispatcher.kt\ncom/oplus/gallery/foundation/archv2/lifecycle/BaseLifecycleDispatcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1855#2,2:148\n766#2:150\n857#2,2:151\n1855#2,2:153\n766#2:155\n857#2,2:156\n1855#2,2:158\n1747#2,3:160\n1855#2,2:164\n1#3:163\n*S KotlinDebug\n*F\n+ 1 BaseLifecycleDispatcher.kt\ncom/oplus/gallery/foundation/archv2/lifecycle/BaseLifecycleDispatcher\n*L\n58#1:148,2\n70#1:150\n70#1:151,2\n70#1:153,2\n83#1:155\n83#1:156,2\n83#1:158,2\n96#1:160,3\n128#1:164,2\n*E\n"})
/* loaded from: classes9.dex */
public class BaseLifecycleDispatcher<T extends tca> implements LifecycleEventObserver {

    /* renamed from: a  reason: collision with root package name */
    public Lifecycle.Event f13952a = Lifecycle.Event.ON_RESUME;
    public final LinkedHashSet<SectionLifecycleOwner<T>> b = new LinkedHashSet<>(0);
    public final LinkedHashSet<SectionLifecycleOwner<T>> c = new LinkedHashSet<>(0);

    /* compiled from: BaseLifecycleDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ BaseLifecycleDispatcher<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseLifecycleDispatcher<T> baseLifecycleDispatcher) {
            super(0);
            this.this$0 = baseLifecycleDispatcher;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeAllObserver: " + this.this$0 + " , size = " + this.this$0.b.size();
        }
    }

    /* compiled from: BaseLifecycleDispatcher.kt */
    /* JADX WARN: Incorrect field signature: TT; */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ tca $observer;
        final /* synthetic */ BaseLifecycleDispatcher<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(BaseLifecycleDispatcher<T> baseLifecycleDispatcher, T t) {
            super(0);
            this.this$0 = baseLifecycleDispatcher;
            this.$observer = t;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "removeObserver: " + this.this$0 + " , observer= " + this.$observer + ", size = " + this.this$0.b.size();
        }
    }

    @MainThread
    public final void b(T t) {
        boolean z;
        Intrinsics.checkNotNullParameter(t, "observer");
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet = this.b;
        if (!(linkedHashSet instanceof Collection) || !linkedHashSet.isEmpty()) {
            Iterator<T> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((SectionLifecycleOwner) it.next()).f13953a, t)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z) {
            SectionLifecycleOwner<T> c = c(t);
            c.a(Lifecycle.Event.ON_CREATE);
            linkedHashSet.add(c);
        }
    }

    public SectionLifecycleOwner<T> c(T t) {
        Intrinsics.checkNotNullParameter(t, "observer");
        return new SectionLifecycleOwner<>(t);
    }

    @MainThread
    public final void d(Set<? extends T> set) {
        Intrinsics.checkNotNullParameter(set, "targetObservers");
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet = this.b;
        ArrayList<SectionLifecycleOwner<T>> arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (set.contains(((SectionLifecycleOwner) obj).f13953a)) {
                arrayList.add(obj);
            }
        }
        for (SectionLifecycleOwner<T> sectionLifecycleOwner : arrayList) {
            this.c.add(sectionLifecycleOwner);
            sectionLifecycleOwner.a(this.f13952a);
        }
    }

    @MainThread
    public final void e(Set<? extends T> set) {
        Intrinsics.checkNotNullParameter(set, "targetObservers");
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet = this.b;
        ArrayList<SectionLifecycleOwner> arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (set.contains(((SectionLifecycleOwner) obj).f13953a)) {
                arrayList.add(obj);
            }
        }
        for (SectionLifecycleOwner sectionLifecycleOwner : arrayList) {
            sectionLifecycleOwner.a(Lifecycle.Event.ON_STOP);
            this.c.remove(sectionLifecycleOwner);
        }
    }

    @MainThread
    public final void f() {
        kg8.c("BaseLifecycleDispatcher", 3, new a(this));
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet = this.b;
        Iterator<T> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            SectionLifecycleOwner sectionLifecycleOwner = (SectionLifecycleOwner) it.next();
            sectionLifecycleOwner.a(Lifecycle.Event.ON_DESTROY);
            sectionLifecycleOwner.b.removeObserver(sectionLifecycleOwner.c);
        }
        this.c.clear();
        linkedHashSet.clear();
    }

    @MainThread
    public final void g(T t) {
        Object obj;
        Intrinsics.checkNotNullParameter(t, "observer");
        kg8.c("BaseLifecycleDispatcher", 3, new b(this, t));
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet = this.b;
        Iterator<T> it = linkedHashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((SectionLifecycleOwner) obj).f13953a, t)) {
                break;
            }
        }
        SectionLifecycleOwner sectionLifecycleOwner = (SectionLifecycleOwner) obj;
        if (sectionLifecycleOwner != null) {
            sectionLifecycleOwner.a(Lifecycle.Event.ON_DESTROY);
            sectionLifecycleOwner.b.removeObserver(sectionLifecycleOwner.c);
            this.c.remove(sectionLifecycleOwner);
            linkedHashSet.remove(sectionLifecycleOwner);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        LinkedHashSet<SectionLifecycleOwner<T>> linkedHashSet;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "source");
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        kg8.e("BaseLifecycleDispatcher", "onStateChanged: source = " + lifecycleOwner + " , event = " + event + " , targetState = " + event.getTargetState(), null);
        if (event != Lifecycle.Event.ON_DESTROY) {
            linkedHashSet = this.c;
        } else {
            linkedHashSet = this.b;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((SectionLifecycleOwner) it.next()).a(event);
        }
        this.f13952a = event;
    }
}
