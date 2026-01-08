package com.oplus.aiunit.vision;

import android.content.Intent;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.onetouchshare.OneTouchShareController;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.interconnect.share.sdk.ShareAgent;
import com.oplus.interconnect.share.sdk.ShareOperationCallback;
import com.oplus.interconnect.share.sdk.data.OperationCode;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OneTouchShareController.kt */
@SourceDebugExtension({"SMAP\nOneTouchShareController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTouchShareController.kt\ncom/oplus/gallery/business_lib/onetouchshare/OneTouchShareController$replayAgentFound$optionCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,730:1\n1#2:731\n*E\n"})
/* loaded from: classes8.dex */
public final class vbe implements ShareOperationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Intent f11180a;
    public final /* synthetic */ OneTouchShareController b;
    public final /* synthetic */ ShareAgent c;

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ EnumEntries<OperationCode> f11181a = EnumEntriesKt.enumEntries(OperationCode.values());
    }

    /* compiled from: OneTouchShareController.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11182a;

        static {
            int[] iArr = new int[OperationCode.values().length];
            try {
                iArr[OperationCode.OPERATION_SENDER_AGREE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OperationCode.OPERATION_RECEIVER_AGREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OperationCode.OPERATION_SENDER_CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OperationCode.OPERATION_SENDER_TIME_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OperationCode.OPERATION_RECEIVER_CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OperationCode.OPERATION_RECEIVER_TIMEOUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OperationCode.OPERATION_RECEIVER_REJECT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f11182a = iArr;
        }
    }

    public vbe(Intent intent, OneTouchShareController oneTouchShareController, ShareAgent shareAgent) {
        this.f11180a = intent;
        this.b = oneTouchShareController;
        this.c = shareAgent;
    }

    @Override // com.oplus.interconnect.share.sdk.ShareOperationCallback
    public final void onShareOperationCallback(int i) {
        Object obj;
        int i2;
        boolean z;
        mq.b("[replayAgentFound] ShareOperationCallback code = ", i, "OneTouchShareController", 3);
        Iterator<E> it = a.f11181a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((OperationCode) obj).getValue() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                break;
            }
        }
        OperationCode operationCode = (OperationCode) obj;
        if (operationCode == null) {
            i2 = -1;
        } else {
            i2 = b.f11182a[operationCode.ordinal()];
        }
        OneTouchShareController oneTouchShareController = this.b;
        switch (i2) {
            case 1:
                byte[] bArr = new byte[0];
                String[] strArr = ShareUtils.f13714a;
                Intent intent = this.f11180a;
                Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
                Intrinsics.checkNotNullParameter(bArr, "deviceId");
                intent.putExtra("transmit_ready_target_id", bArr);
                kg8.c("ShareUtils", 3, new t9k(intent));
                oneTouchShareController.c(intent, this.c);
                oneTouchShareController.m(true, true);
                return;
            case 2:
                return;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                oneTouchShareController.m(false, true);
                return;
            default:
                kg8.G(3, "OneTouchShareController", "[replayAgentFound] OperationCode error");
                return;
        }
    }
}
