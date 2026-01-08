package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.extensions.core.util.function.Predicate;
import com.coui.appcompat.picker.COUINumberPicker;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.rtb;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.videoeditorpage.memories.business.time.TimeSetPickerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.input.UncheckedFilterReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class kok implements ListenerSet.Event, Predicate, n2l.a, fel.a, rtb.c, COUINumberPicker.OnValueChangeListener, bkl, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6411a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kok(Object obj, int i) {
        this.f6411a = i;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return ((UncheckedFilterReader) this.b).lambda$read$3((char[]) obj);
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        int i = this.f6411a;
        Object obj = this.b;
        switch (i) {
            case 2:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
            default:
                Context context = (Context) obj;
                int i2 = mwe.f7357a;
                Intrinsics.checkNotNullParameter(context, "$context");
                new a7l.a((Object) context, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.b).toString();
    }

    @Override // com.oplus.aiunit.vision.rtb.c
    public final void i() {
        zd6.a aVar = zd6.a.this;
        zd6 zd6 = zd6.this;
        zd6.b.F.h(zd6);
        zd6.this.j.f9614a = null;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$53((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.picker.COUINumberPicker.OnValueChangeListener
    public final void onValueChange(COUINumberPicker cOUINumberPicker, int i, int i2) {
        TimeSetPickerView timeSetPickerView = (TimeSetPickerView) this.b;
        if (i2 != i) {
            int i3 = TimeSetPickerView.k;
            timeSetPickerView.a();
        }
        timeSetPickerView.h = i2;
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateActivityRule$lambda$13((ActivityRule) this.b, (Activity) obj);
    }
}
