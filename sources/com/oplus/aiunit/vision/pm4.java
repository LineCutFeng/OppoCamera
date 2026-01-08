package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: CommonSelectionSaveStrategyImpl.kt */
/* loaded from: classes8.dex */
public final class pm4 implements y18 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Bundle, Unit> f8565a;
    public final /* synthetic */ om4 b;
    public final /* synthetic */ SelectInputData c;
    public final /* synthetic */ String d;
    public final /* synthetic */ List<fue> e;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super android.os.Bundle, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public pm4(Function1<? super Bundle, Unit> function1, om4 om4, SelectInputData selectInputData, String str, List<fue> list) {
        this.f8565a = function1;
        this.b = om4;
        this.c = selectInputData;
        this.d = str;
        this.e = list;
    }

    @Override // com.oplus.aiunit.vision.y18
    public final void a(int i, String str, boolean z) {
        if (z) {
            this.b.getClass();
            this.f8565a.invoke(om4.e(this.c, this.d, this.e));
        }
    }
}
