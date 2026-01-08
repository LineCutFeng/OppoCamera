package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.oplus.gallery.addon.oshare.OplusOshareDeviceWrapper;
import com.oplus.gallery.sharepage.sendbyoshare.SendByOShareFragment;
import com.oplus.gallery.sharepage.sendbyoshare.a;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class tvj implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SendByOShareFragment f10551a;
    public final /* synthetic */ int b;
    public final /* synthetic */ OplusOshareDeviceWrapper c;

    public /* synthetic */ tvj(SendByOShareFragment sendByOShareFragment, int i, OplusOshareDeviceWrapper oplusOshareDeviceWrapper) {
        this.f10551a = sendByOShareFragment;
        this.b = i;
        this.c = oplusOshareDeviceWrapper;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        SendByOShareFragment sendByOShareFragment = this.f10551a;
        Intrinsics.checkNotNullParameter(sendByOShareFragment, "this$0");
        OplusOshareDeviceWrapper oplusOshareDeviceWrapper = this.c;
        Intrinsics.checkNotNullParameter(oplusOshareDeviceWrapper, "$receiver");
        lsj<fue> lsj = sendByOShareFragment.G;
        boolean z = false;
        if (lsj != null) {
            AtomicInteger atomicInteger = lsj.h;
            if (lsj.f(false) == 0) {
                z = true;
            }
        }
        if (z) {
            kg8.K("SendByOShareFragment", "[onClick]: No item selected.", null);
            return;
        }
        Intent intent = sendByOShareFragment.H;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!(StringsKt__StringsJVMKt.equals("android.intent.action.SEND", str, true)) && !(StringsKt__StringsJVMKt.equals("android.intent.action.SEND_MULTIPLE", str, true))) {
            kg8.K("SendByOShareFragment", "[onClick]: No item support share.", null);
        } else if (sendByOShareFragment.getActivity() != null) {
            int i = this.b;
            sendByOShareFragment.C = i;
            q6k q6k = (q6k) sendByOShareFragment.Z.getValue();
            a aVar = new a(sendByOShareFragment, oplusOshareDeviceWrapper);
            Function2<? super Activity, ? super Function1<? super Set<fue>, Unit>, Unit> function2 = sendByOShareFragment.E;
            if (function2 != null) {
                function2.invoke(sendByOShareFragment.getActivity(), new uvj(sendByOShareFragment, q6k, i, aVar));
            }
        }
    }
}
