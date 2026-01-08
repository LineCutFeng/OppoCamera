package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlgoBootstrap.kt */
@SourceDebugExtension({"SMAP\nAlgoBootstrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlgoBootstrap.kt\ncom/oplus/gallery/framework/editingability/bootstrap/AlgoBootstrap\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n526#2:166\n511#2,6:167\n526#2:176\n511#2,6:177\n526#2:185\n511#2,6:186\n215#3:173\n216#3:175\n215#3,2:183\n215#3,2:192\n1#4:174\n*S KotlinDebug\n*F\n+ 1 AlgoBootstrap.kt\ncom/oplus/gallery/framework/editingability/bootstrap/AlgoBootstrap\n*L\n64#1:166\n64#1:167,6\n84#1:176\n84#1:177,6\n116#1:185\n116#1:186,6\n66#1:173\n66#1:175\n90#1:183,2\n124#1:192,2\n*E\n"})
/* loaded from: classes9.dex */
public final class co0 {

    /* renamed from: a  reason: collision with root package name */
    public final e3a f2918a;
    public final e3a b;
    public final rg1 c;
    public List<AvEffect> d = new ArrayList();

    public co0(Application application, e3a e3a, e3a e3a2, rg1 rg1) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(e3a, "localBootstrapConfig");
        Intrinsics.checkNotNullParameter(e3a2, "globalAlgoBootstrapConfig");
        Intrinsics.checkNotNullParameter(rg1, "algoManager");
        this.f2918a = e3a;
        this.b = e3a2;
        this.c = rg1;
    }
}
