package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.heytap.accessory.nfc.sdk.NfcAction;
import com.heytap.accessory.nfc.sdk.NfcScenes;
import com.heytap.accessory.nfc.sdk.ipc.data.NfcEventParcelize;
import com.heytap.accessory.nfc.sdk.logger.Logger;
import com.heytap.accessory.nfc.sdk.logger.b;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.framework.abilities.sharing.nfc.Constants$ContractEventType;
import com.oplus.gallery.framework.abilities.sharing.nfc.Constants$EventRoleType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneTouchSharingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class kce extends fl implements hga {
    public final ljd c;
    public u9a e;
    public final kce b = this;
    public final ArrayList d = new ArrayList();
    public final a f = new a(this);

    public kce(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ljd ljd = new ljd(context);
        Intrinsics.checkNotNullExpressionValue(ljd, "create(...)");
        this.c = ljd;
    }

    @Override // com.oplus.aiunit.vision.hga
    public final void C(OneTouchShareController.d dVar) {
        if (dVar != null) {
            kg8.e("OneTouchSharingAbility", "[registerShareEvent] >>> shareType = " + dVar.f13597a + " , count = " + dVar.b + " , scene = " + dVar.c + ", callback = " + dVar, null);
            int i = dVar.f13597a;
            ArrayList arrayList = this.d;
            if (i != 0 && i != 1) {
                kg8.e("OneTouchSharingAbility", "[registerShareEvent] Invalid share type!", null);
            } else if (!arrayList.contains(dVar)) {
                kg8.e("OneTouchSharingAbility", "[registerShareEvent] Callback not in callback list, register NFC event ", null);
                arrayList.add(dVar);
                a1(dVar, this.e);
                this.e = dVar;
            } else if (Intrinsics.areEqual(this.e, dVar)) {
                kg8.e("OneTouchSharingAbility", "[registerShareEvent] Same as current callback, register NFC event again", null);
                Y0(dVar);
            } else {
                kg8.e("OneTouchSharingAbility", "[registerShareEvent] Skip register NFC event", null);
            }
            ra3.b(arrayList, new StringBuilder("[registerShareEvent] <<< callback list size = "), "OneTouchSharingAbility", null);
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void G0(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.G0(z1a, a2a);
        kg8.e("OneTouchSharingAbility", "[onLoad]", null);
    }

    public final void Y0(u9a u9a) {
        NfcScenes nfcScenes;
        if (u9a != null) {
            kg8.e("OneTouchSharingAbility", "[registerEvent] >>> [NFC] shareType = " + u9a.m() + " , count = " + u9a.getCount() + " , scene = " + u9a.i(), null);
            int m = u9a.m();
            int count = u9a.getCount();
            NfcAction nfcAction = NfcAction.SHARE;
            if (u9a.i() == 2) {
                nfcScenes = NfcScenes.GALLERY_SHARE;
            } else {
                nfcScenes = NfcScenes.GALLERY_SELECT;
            }
            ljd ljd = this.c;
            b bVar = ljd.b;
            bVar.getClass();
            bVar.a("registerEvent", Logger.Level.INFO);
            NfcEventParcelize nfcEventParcelize = new NfcEventParcelize(ljd.f6798a.getPackageName(), nfcAction.getValue(), m, count);
            a aVar = this.f;
            try {
                new njd(ljd, nfcEventParcelize, nfcScenes, new mjd(ljd, aVar)).invoke();
            } catch (Exception unused) {
                b bVar2 = ljd.b;
                bVar2.getClass();
                bVar2.a("not support nfc", Logger.Level.ERROR);
                if (aVar != null) {
                    aVar.onError(1003);
                }
                Bundle bundle = Bundle.EMPTY;
            }
        }
    }

    public final void a1(u9a u9a, u9a u9a2) {
        boolean z;
        if (u9a != null) {
            if (u9a2 == null || u9a.m() != u9a2.m()) {
                z = false;
            } else {
                z = true;
            }
            if (z && u9a.getCount() == u9a2.getCount() && u9a.i() == u9a2.i()) {
                kg8.e("OneTouchSharingAbility", "[registerEvent] Callback(Data) not changed, skip register NFC event", null);
                return;
            }
            kg8.e("OneTouchSharingAbility", "[registerEvent] Callback(Data) changed , register NFC event", null);
            Y0(u9a);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        kg8.e("OneTouchSharingAbility", "[close]", null);
        if (this.d.isEmpty()) {
            this.e = null;
            r1();
        }
    }

    @Override // com.oplus.aiunit.vision.hga
    public final void e(OneTouchShareController.d dVar) {
        kg8.e("OneTouchSharingAbility", "[unRegisterShareEvent] >>> callback = " + dVar, null);
        ArrayList arrayList = this.d;
        if (arrayList.contains(dVar)) {
            arrayList.remove(dVar);
            kg8.e("OneTouchSharingAbility", "[unRegisterShareEvent] remove callback = " + dVar, null);
            u9a u9a = (u9a) CollectionsKt.lastOrNull((List<? extends Object>) arrayList);
            if (u9a != null) {
                kg8.e("OneTouchSharingAbility", "[unRegisterShareEvent] get last callback to register NFC event", null);
                this.e = u9a;
                a1(u9a, dVar);
            }
        }
        if (arrayList.isEmpty()) {
            this.e = null;
            r1();
        }
        ra3.b(arrayList, new StringBuilder("[unRegisterShareEvent] <<< callback list size= "), "OneTouchSharingAbility", null);
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        kg8.e("OneTouchSharingAbility", "[onTrimMemory]", null);
    }

    @Override // com.oplus.aiunit.vision.hga
    public final void r1() {
        kg8.e("OneTouchSharingAbility", "[unRegisterEvent] Unregister NFC event", null);
        ljd ljd = this.c;
        b bVar = ljd.b;
        bVar.getClass();
        bVar.a("unRegisterEvent", Logger.Level.INFO);
        try {
            new ojd(ljd, new NfcEventParcelize(ljd.f6798a.getPackageName(), 0, 0, 0, 14, null)).invoke();
        } catch (Exception unused) {
            b bVar2 = ljd.b;
            bVar2.getClass();
            bVar2.a("not support nfc", Logger.Level.ERROR);
            Bundle bundle = Bundle.EMPTY;
        }
    }

    @Override // com.oplus.aiunit.vision.fl, com.oplus.aiunit.vision.m3a
    public final void s(z1a z1a, a2a a2a) {
        Intrinsics.checkNotNullParameter(z1a, "abilityBus");
        Intrinsics.checkNotNullParameter(a2a, "abilityConfig");
        super.s(z1a, a2a);
        kg8.e("OneTouchSharingAbility", "[onUnload]", null);
        if (this.d.isEmpty()) {
            this.e = null;
            r1();
        }
    }

    @Override // com.oplus.aiunit.vision.hga
    public final void u() {
        kg8.e("OneTouchSharingAbility", "[unRegisterAllShareEvent] Clear callbacks && Unregister NFC event", null);
        this.d.clear();
        this.e = null;
        r1();
    }

    /* compiled from: OneTouchSharingAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a implements hea {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ kce f6257a;

        public a(kce kce) {
            this.f6257a = kce;
        }

        @Override // com.oplus.aiunit.vision.hea
        public final boolean a(Bundle bundle) {
            Object obj;
            int i;
            int i2;
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            kce kce = this.f6257a;
            try {
                Result.Companion companion = Result.Companion;
                i = bundle.getInt("nfc_contract_event");
                i2 = bundle.getInt("nfc_event_role");
                kg8.e("OneTouchSharingAbility", "[EventCallback] onNfcContractEvent [eventType = " + i + " , roleType = " + i2 + ']', null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (i != Constants$ContractEventType.CONTRACT_START.getType()) {
                kg8.K("OneTouchSharingAbility", "[EventCallback] onNfcContractEvent : Unknown NFC contract event type!", null);
                return false;
            } else if (i2 == Constants$EventRoleType.SENDER.getType()) {
                kg8.e("OneTouchSharingAbility", "[EventCallback] onTransmitPreparing currentCallback = " + kce.e, null);
                u9a u9a = kce.e;
                if (u9a != null) {
                    return u9a.l();
                }
                return false;
            } else {
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                if (Result.m102exceptionOrNullimpl(obj) == null) {
                    return true;
                }
                kg8.o("OneTouchSharingAbility", "[EventCallback] handle onNfcContractEvent exception!", null);
                return false;
            }
        }

        @Override // com.oplus.aiunit.vision.hea
        public final void j(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            StringBuilder sb = new StringBuilder("[EventCallback] onTransmitReady bundle = ");
            sb.append(bundle);
            sb.append(", currentCallback = ");
            kce kce = this.f6257a;
            sb.append(kce.e);
            kg8.e("OneTouchSharingAbility", sb.toString(), null);
            u9a u9a = kce.e;
            if (u9a != null) {
                u9a.j(bundle);
            }
        }

        @Override // com.oplus.aiunit.vision.hea
        public final void k(boolean z) {
            StringBuilder a2 = ddo.a("[EventCallback] onRegistered result = ", z, ", currentCallback = ");
            kce kce = this.f6257a;
            a2.append(kce.e);
            kg8.e("OneTouchSharingAbility", a2.toString(), null);
            u9a u9a = kce.e;
            if (u9a != null) {
                u9a.k(z);
            }
        }

        @Override // com.oplus.aiunit.vision.hea
        public final void onError(int i) {
            StringBuilder a2 = be8.a("[EventCallback] onError errorCode = ", i, ", currentCallback = ");
            kce kce = this.f6257a;
            a2.append(kce.e);
            kg8.e("OneTouchSharingAbility", a2.toString(), null);
            u9a u9a = kce.e;
            if (u9a != null) {
                u9a.onError(i);
            }
        }

        @Override // com.oplus.aiunit.vision.hea
        @Deprecated(message = "Use onTransmitReady(bundle: Bundle) instead")
        public final void b() {
        }
    }
}
