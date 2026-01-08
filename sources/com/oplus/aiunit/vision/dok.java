package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.jd8;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedFilterInputStream;
import org.apache.commons.io.output.ThresholdingOutputStream;
import org.apache.commons.io.output.UnsynchronizedByteArrayOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class dok implements ListenerSet.Event, jd8.a, by2, IOFunction, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f3368a;

    public /* synthetic */ dok(Object obj) {
        this.f3368a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        y0h y0h = (y0h) this.f3368a;
        Intrinsics.checkNotNullParameter(y0h, "this$0");
        gxc.m(y0h, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, "download cancel"), false, 10);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return IOUtils.c((UnsynchronizedByteArrayOutputStream) this.f3368a, (ThresholdingOutputStream) obj);
    }

    @Override // com.oplus.aiunit.vision.jd8.a
    public final void b(ArrayList arrayList, boolean z) {
        dsk dsk = (dsk) this.f3368a;
        Intrinsics.checkNotNullParameter(dsk, "this$0");
        String str = dsk.b;
        if (z) {
            dsk.c = Boolean.valueOf(hd8.b(str, false));
        }
        kg8.e(dsk.f3401a, "[setSwitchEnable]:requestedSwitchFromOnline->" + z + ",preferenceKey->" + str + ",isSwitchEnable->" + dsk.c, null);
        jd8.a aVar = dsk.d;
        if (aVar != null) {
            aVar.b(arrayList, z);
        }
        dsk.d = null;
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return UncheckedFilterInputStream.c((UncheckedFilterInputStream) this.f3368a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.b0((SimpleBasePlayer.State) this.f3368a, (Player.Listener) obj);
    }
}
