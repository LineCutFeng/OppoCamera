package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class bv8 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2541a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bv8(Object obj, int i) {
        this.f2541a = i;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.f2541a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return cv8.invoke$lambda$0((Function1) obj2, obj);
            default:
                if (((BaseVideoClipEffect) obj).getEffectType() == ((BaseVideoClipEffect) obj2).getEffectType()) {
                    return true;
                }
                return false;
        }
    }
}
