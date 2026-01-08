package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.coui.appcompat.tablayout.COUITab;
import com.coui.appcompat.tablayout.COUITabLayoutMediator;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabFragment;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class pnk implements ListenerSet.Event, n2l.a, COUITabLayoutMediator.OnConfigureTabCallback, bkl, IOTriFunction, IOTriConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f8581a;

    public /* synthetic */ pnk(Object obj) {
        this.f8581a = obj;
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public final void accept(Object obj, Object obj2, Object obj3) {
        UncheckedFilterWriter.k((UncheckedFilterWriter) this.f8581a, (char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return UncheckedBufferedReader.n0((UncheckedBufferedReader) this.f8581a, (char[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        xf9 xf9 = (xf9) this.f8581a;
        Intrinsics.checkNotNullParameter(xf9, "this$0");
        new a7l.a((Object) xf9.e, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return sn4.a("intent getBooleanExtra exception:", (Exception) this.f8581a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$35((SimpleBasePlayer.State) this.f8581a, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.tablayout.COUITabLayoutMediator.OnConfigureTabCallback
    public final void onConfigureTab(COUITab cOUITab, int i) {
        ArrayList arrayList = (ArrayList) this.f8581a;
        int i2 = BaseSharedAlbumTabFragment.g0;
        Intrinsics.checkNotNullParameter(arrayList, "$fragmentTitles");
        Intrinsics.checkNotNullParameter(cOUITab, "tab");
        Object obj = arrayList.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        cOUITab.setText(((Number) obj).intValue());
    }
}
