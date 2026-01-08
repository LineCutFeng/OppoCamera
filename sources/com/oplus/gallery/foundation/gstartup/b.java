package com.oplus.gallery.foundation.gstartup;

import android.app.Activity;
import android.app.Application;
import com.oplus.aiunit.vision.b7l;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ki8;
import com.oplus.aiunit.vision.mi8;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.wsl;
import com.oplus.gallery.foundation.gstartup.a;
import com.oplus.gallery.foundation.gstartup.b;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GStartup.kt */
@SourceDebugExtension({"SMAP\nGStartup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup$dispatchOnCreate$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,336:1\n31#2,6:337\n1855#3,2:343\n1855#3,2:345\n1855#3,2:347\n*S KotlinDebug\n*F\n+ 1 GStartup.kt\ncom/oplus/gallery/foundation/gstartup/GStartup$dispatchOnCreate$1\n*L\n242#1:337,6\n247#1:343,2\n253#1:345,2\n259#1:347,2\n*E\n"})
/* loaded from: classes9.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ Application $app;
    final /* synthetic */ List<mi8> $lifecycles;

    /* compiled from: GStartup.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<mi8> $lifecycles;
        final /* synthetic */ long $waitTime;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.mi8> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, List<? extends mi8> list) {
            super(0);
            this.$waitTime = j;
            this.$lifecycles = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("dispatchOnCreate. waitTime=");
            sb.append(this.$waitTime);
            sb.append(" ns, size=");
            return dic.a(this.$lifecycles, sb);
        }
    }

    /* compiled from: GStartup.kt */
    /* renamed from: com.oplus.gallery.foundation.gstartup.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0768b extends Lambda implements Function0<String> {
        public static final C0768b INSTANCE = new C0768b();

        public C0768b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchOnCreate onLaunchActivityCreated.";
        }
    }

    /* compiled from: GStartup.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "dispatchOnCreate onCPUIdle. ";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.mi8> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(List<? extends mi8> list, Application application) {
        super(0);
        this.$lifecycles = list;
        this.$app = application;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$3(List list, Activity activity, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(list, "$lifecycles");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wsl, "taskGroup");
        kg8.i("GStartup", C0768b.INSTANCE, 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((mi8) it.next()).b(activity, wsl, i);
        }
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$5(List list, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(list, "$lifecycles");
        Intrinsics.checkNotNullParameter(wsl, "taskGroup");
        kg8.i("GStartup", c.INSTANCE, 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((mi8) it.next()).a(wsl);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        long nanoTime = System.nanoTime();
        a aVar = a.f13978a;
        qi8.b("waitUntilFinish", ki8.INSTANCE);
        kg8.i("GStartup", new a(System.nanoTime() - nanoTime, this.$lifecycles), 2);
        mtl.b bVar = new mtl.b();
        bVar.g("onAppCreated");
        for (mi8 mi8 : this.$lifecycles) {
            mi8.d(bVar);
        }
        a aVar2 = a.f13978a;
        bVar.e();
        a.d(bVar.f7330a);
        a.c(new a.b(this.$lifecycles) { // from class: com.oplus.aiunit.vision.gi8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f4594a;

            {
                this.f4594a = r1;
            }

            @Override // com.oplus.gallery.foundation.gstartup.a.b
            public final void a(Activity activity, mtl.b bVar2, int i) {
                b.invoke$lambda$3(this.f4594a, activity, bVar2, i);
            }
        });
        a.b(new a.c(this.$lifecycles) { // from class: com.oplus.aiunit.vision.hi8

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f5085a;

            {
                this.f5085a = r1;
            }

            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar2, int i) {
                b.invoke$lambda$5(this.f5085a, bVar2, i);
            }
        });
        Application application = this.$app;
        application.registerActivityLifecycleCallbacks(new b7l(application));
    }
}
