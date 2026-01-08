package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class tpl implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10464a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tpl(Object obj, int i) {
        this.f10464a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f10464a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) obj2;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return ((Boolean) function1.invoke(obj)).booleanValue();
            case 1:
                Function1 function12 = (Function1) obj2;
                ys2 ys2 = ys2.f12691a;
                Intrinsics.checkNotNullParameter(function12, "$tmp0");
                return ((Boolean) function12.invoke(obj)).booleanValue();
            default:
                if (((BaseVideoClipEffect) obj).getEffectType() == ((BaseVideoClipEffect) obj2).getEffectType()) {
                    return true;
                }
                return false;
        }
    }
}
