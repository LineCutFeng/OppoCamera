package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.jd8;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateSection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class cok implements ListenerSet.Event, jd8.a, COUIToolTips.OnCloseIconClickListener, bkl, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f2928a;

    public /* synthetic */ cok(Object obj) {
        this.f2928a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return UncheckedFilterInputStream.a((UncheckedFilterInputStream) this.f2928a, (byte[]) obj);
    }

    @Override // com.oplus.aiunit.vision.jd8.a
    public final void b(ArrayList arrayList, boolean z) {
        ydd ydd = (ydd) this.f2928a;
        Intrinsics.checkNotNullParameter(ydd, "this$0");
        synchronized (ydd) {
            if (z) {
                ydd.c = new LinkedHashMap();
                String[] strArr = ydd.b;
                for (String str : strArr) {
                    LinkedHashMap linkedHashMap = ydd.c;
                    if (linkedHashMap != null) {
                        Boolean bool = (Boolean) linkedHashMap.put(str, Boolean.valueOf(hd8.b(str, false)));
                    }
                }
            }
            kg8.e(ydd.f12513a, "[setSwitchEnable]:requestedSwitchFromOnline->" + z + ",switchMap->" + ydd.c, null);
        }
        jd8.a aVar = ydd.d;
        if (aVar != null) {
            aVar.b(arrayList, z);
        }
        ydd.d = null;
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.f2928a).toString();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$46((SimpleBasePlayer.State) this.f2928a, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.tooltips.COUIToolTips.OnCloseIconClickListener
    public final void onCloseIconClick() {
        EliminateSection eliminateSection = (EliminateSection) this.f2928a;
        doj doj = EliminateSection.g0;
        Intrinsics.checkNotNullParameter(eliminateSection, "this$0");
        eliminateSection.D0();
    }
}
