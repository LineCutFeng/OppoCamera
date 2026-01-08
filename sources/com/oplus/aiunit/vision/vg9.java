package com.oplus.aiunit.vision;

import androidx.annotation.MainThread;
import com.oplus.gallery.foundation.guide.GuideDispatchRule;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GuideEventDispatcher.kt */
@SourceDebugExtension({"SMAP\nGuideEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideEventDispatcher.kt\ncom/oplus/gallery/foundation/guide/GuideEventDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
/* loaded from: classes9.dex */
public final class vg9 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>>> f11251a = new ArrayList<>();
    public GuideDispatchRule b = GuideDispatchRule.HandleAllEvents;

    @MainThread
    public final void a() {
        ArrayList<Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>>> arrayList = this.f11251a;
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>> pair = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(pair, "get(...)");
            Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>> pair2 = pair;
            pair2.getSecond().invoke(pair2.getFirst(), new ug9(this, pair2));
        }
    }
}
