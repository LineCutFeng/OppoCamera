package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.extensions.core.util.function.Predicate;
import com.coui.appcompat.tooltips.COUIToolTips;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.fel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import com.oplus.gallery.videoeditorpage.memories.business.time.TimeSetPickerView;
import com.oplus.gallery.videoeditorpage.memories.ui.LocalNumberPicker;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.input.UncheckedFilterInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class gok implements ListenerSet.Event, Predicate, fel.a, COUIToolTips.OnCloseIconClickListener, LocalNumberPicker.a, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f4683a;

    public /* synthetic */ gok(Object obj) {
        this.f4683a = obj;
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.ui.LocalNumberPicker.a
    public final void a(int i) {
        TimeSetPickerView timeSetPickerView = (TimeSetPickerView) this.f4683a;
        int i2 = TimeSetPickerView.k;
        kg8.e("TimeSetPickerView", yge.a(new StringBuilder("onTouchEnd mCurrentMinute = "), timeSetPickerView.i, ", value = ", i), null);
        timeSetPickerView.a();
        timeSetPickerView.i = i;
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return UncheckedFilterInputStream.k((UncheckedFilterInputStream) this.f4683a, (byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        Context context = (Context) this.f4683a;
        int i = mwe.f7357a;
        Intrinsics.checkNotNullParameter(context, "$context");
        new a7l.a((Object) context, new Bundle(), new pkh("router://setting/user_agreement"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$50((SimpleBasePlayer.State) this.f4683a, (Player.Listener) obj);
    }

    @Override // com.coui.appcompat.tooltips.COUIToolTips.OnCloseIconClickListener
    public final void onCloseIconClick() {
        e.d dVar = (e.d) this.f4683a;
        Intrinsics.checkNotNullParameter(dVar, "$textTips");
        dVar.e.invoke();
    }

    @Override // androidx.window.extensions.core.util.function.Predicate
    public final boolean test(Object obj) {
        return EmbeddingAdapter.translateSplitPairRule$lambda$5((SplitPairRule) this.f4683a, (Pair) obj);
    }
}
