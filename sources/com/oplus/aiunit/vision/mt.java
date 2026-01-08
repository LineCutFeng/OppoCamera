package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ActivityInstanceManager.kt */
@SourceDebugExtension({"SMAP\nActivityInstanceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1603#2,9:144\n1855#2:153\n1856#2:155\n1612#2:156\n766#2:157\n857#2,2:158\n2634#2:160\n1#3:154\n1#3:161\n*S KotlinDebug\n*F\n+ 1 ActivityInstanceManager.kt\ncom/oplus/gallery/foundation/uikit/lifecycle/ActivityInstanceManager\n*L\n81#1:144,9\n81#1:153\n81#1:155\n81#1:156\n82#1:157\n82#1:158,2\n83#1:160\n81#1:154\n83#1:161\n*E\n"})
/* loaded from: classes9.dex */
public final class mt<T extends Activity> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<T> f7318a;
    public final long b;
    public final String c;

    public mt() {
        throw null;
    }

    public mt(int i) {
        Intrinsics.checkNotNullParameter(EditorActivity.class, "targetActivityClass");
        Intrinsics.checkNotNullParameter("ActivityInstanceManager", TriggerEvent.NOTIFICATION_TAG);
        this.f7318a = EditorActivity.class;
        this.b = 5000;
        this.c = "ActivityInstanceManager";
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(android.app.Activity r4, com.oplus.aiunit.vision.mt r5, kotlin.coroutines.Continuation r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.jt
            if (r0 == 0) goto L_0x0016
            r0 = r6
            com.oplus.aiunit.vision.jt r0 = (com.oplus.aiunit.vision.jt) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.aiunit.vision.jt r0 = new com.oplus.aiunit.vision.jt
            r0.<init>(r5, r6)
        L_0x001b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L_0x0055
        L_0x002c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0034:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r4.isDestroyed()
            if (r6 != 0) goto L_0x0064
            boolean r6 = r4.isFinishing()
            if (r6 == 0) goto L_0x0044
            goto L_0x0064
        L_0x0044:
            com.oplus.aiunit.vision.lt r6 = new com.oplus.aiunit.vision.lt
            r2 = 0
            r6.<init>(r4, r5, r2)
            r0.label = r3
            long r4 = r5.b
            java.lang.Object r6 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r6, r0)
            if (r6 != r1) goto L_0x0055
            goto L_0x0073
        L_0x0055:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            if (r6 == 0) goto L_0x005e
            boolean r4 = r6.booleanValue()
            goto L_0x005f
        L_0x005e:
            r4 = 0
        L_0x005f:
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            goto L_0x0073
        L_0x0064:
            com.oplus.aiunit.vision.kt r6 = new com.oplus.aiunit.vision.kt
            r6.<init>(r4)
            java.lang.String r4 = r5.c
            r5 = 3
            com.oplus.aiunit.vision.kg8.c(r4, r5, r6)
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mt.a(android.app.Activity, com.oplus.aiunit.vision.mt, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArrayList b() {
        nt ntVar = nt.f7752a;
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : nt.b()) {
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                arrayList.add(activity);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f7318a.isInstance((Activity) next)) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            kg8.c(this.c, 3, new ht(this, (Activity) it2.next()));
        }
        return arrayList2;
    }
}
