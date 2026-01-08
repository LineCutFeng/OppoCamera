package com.oplus.gallery.framework.synergy;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gol;
import com.oplus.aiunit.vision.hol;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mol;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yu7;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.api.ISynergyDM;
import com.oplus.synergy.sdk.SynergyClientManager;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SynergyDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/synergy/SynergyDM;", "Lcom/oplus/gallery/business_lib/api/ISynergyDM;", "<init>", "()V", "synergyability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SynergyDM implements ISynergyDM {

    /* compiled from: SynergyDM.kt */
    @DebugMetadata(c = "com.oplus.gallery.framework.synergy.SynergyDM$dragFileOnRemote$1", f = "SynergyDM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<fue> $paths;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<fue> set, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$paths = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$paths, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                gol gol = gol.g;
                Set<fue> set = this.$paths;
                gol.getClass();
                kg8.e("SynergyHelper", "dragFileOnRemote. size=" + set.size(), null);
                ArrayList a2 = gol.a(set, new yu7(zt4.f13129a));
                hol hol = gol.f4684a;
                hol.getClass();
                try {
                    kg8.e("SynergyManagerImpl", "[dragFileOnRemote]", null);
                    SynergyClientManager synergyClientManager = hol.f5162a;
                    if (synergyClientManager != null) {
                        synergyClientManager.dragFileOnRemote(a2);
                    }
                } catch (Exception e) {
                    kg8.o("SynergyManagerImpl", "[dragFileOnRemote]  Exception : ", e);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.ISynergyDM
    public final void a(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "paths");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new a(set, null), 2, null);
    }

    @Override // com.oplus.gallery.business_lib.api.ISynergyDM
    public final boolean b(MotionEvent motionEvent) {
        String str;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        mol mol = mol.f7264a;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (motionEvent == null) {
            Log.d("CommonUtil", "event is null");
        } else {
            Log.d("CommonUtil", "event.deviceID:" + motionEvent.getDeviceId());
            if (motionEvent.getDeviceId() >= 989 && motionEvent.getDeviceId() <= 998) {
                str = "PAD_UIBC";
            } else if (motionEvent.getDeviceId() >= 999 && motionEvent.getDeviceId() <= 1008) {
                str = "PC_UIBC";
            } else if (motionEvent.getDeviceId() >= 979 && motionEvent.getDeviceId() <= 988) {
                str = "Vehicle_UIBC";
            } else if (motionEvent.getDeviceId() >= 969 && motionEvent.getDeviceId() <= 978) {
                str = "TV_UIBC";
            }
            return TextUtils.equals("PAD_UIBC", str);
        }
        str = "UNKNOWN";
        return TextUtils.equals("PAD_UIBC", str);
    }

    @Override // com.oplus.gallery.business_lib.api.ISynergyDM
    public final boolean c() {
        return gol.g.e;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a0  */
    @Override // com.oplus.gallery.business_lib.api.ISynergyDM
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r6 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            com.oplus.aiunit.vision.mol r0 = com.oplus.aiunit.vision.mol.f7264a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r6)
            com.oplus.gallery.business_lib.api.ISynergyDM r6 = com.oplus.aiunit.vision.e01.n()
            boolean r6 = r6.c()
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            r1 = 0
            if (r0 == 0) goto L_0x0024
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.S1
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L_0x0025
        L_0x0024:
            r0 = r1
        L_0x0025:
            r2 = 3
            java.lang.String r3 = "SynergyTouchHelper"
            if (r0 == 0) goto L_0x0032
            com.oplus.aiunit.vision.kol r0 = new com.oplus.aiunit.vision.kol
            r0.<init>(r6)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r0)
        L_0x0032:
            if (r6 != 0) goto L_0x0036
            goto L_0x00a9
        L_0x0036:
            kotlin.Lazy r6 = com.oplus.aiunit.vision.y11.b.f12348a
            java.lang.Object r6 = r6.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            long r4 = r6.longValue()
            int r6 = (int) r4
            java.lang.String r0 = "CommonUtil"
            if (r7 != 0) goto L_0x004d
            java.lang.String r6 = "event is null"
            android.util.Log.d(r0, r6)
            goto L_0x008d
        L_0x004d:
            java.lang.String r4 = "versionCode:"
            java.lang.String r5 = ", event.deviceID:"
            java.lang.StringBuilder r4 = com.oplus.aiunit.vision.be8.a(r4, r6, r5)
            int r5 = r7.getDeviceId()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.d(r0, r4)
            r0 = 41029(0xa045, float:5.7494E-41)
            if (r6 >= r0) goto L_0x007b
            r0 = 4047(0xfcf, float:5.671E-42)
            if (r6 < r0) goto L_0x0073
            r0 = 41000(0xa028, float:5.7453E-41)
            if (r6 >= r0) goto L_0x0073
            goto L_0x007b
        L_0x0073:
            int r6 = r7.getDeviceId()
            r0 = -1
            if (r6 != r0) goto L_0x008d
            goto L_0x008b
        L_0x007b:
            int r6 = r7.getDeviceId()
            r0 = 969(0x3c9, float:1.358E-42)
            if (r6 < r0) goto L_0x008d
            int r6 = r7.getDeviceId()
            r0 = 1008(0x3f0, float:1.413E-42)
            if (r6 > r0) goto L_0x008d
        L_0x008b:
            r6 = 1
            goto L_0x008e
        L_0x008d:
            r6 = r1
        L_0x008e:
            boolean r0 = com.oplus.aiunit.vision.bi8.f2380a
            if (r0 == 0) goto L_0x009e
            kotlin.Lazy r0 = com.oplus.aiunit.vision.ci8.S1
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
        L_0x009e:
            if (r1 == 0) goto L_0x00a8
            com.oplus.aiunit.vision.lol r0 = new com.oplus.aiunit.vision.lol
            r0.<init>(r6, r7)
            com.oplus.aiunit.vision.kg8.c(r3, r2, r0)
        L_0x00a8:
            r1 = r6
        L_0x00a9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.synergy.SynergyDM.d(android.view.MotionEvent):boolean");
    }

    @Override // com.oplus.gallery.business_lib.api.ISynergyDM
    public final boolean e() {
        mol.f7264a.getClass();
        return mol.c;
    }
}
