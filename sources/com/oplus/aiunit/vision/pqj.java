package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import java.io.Writer;
import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class pqj implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8618a;

    public /* synthetic */ pqj(int i) {
        this.f8618a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f8618a) {
            case 0:
                if ((((Integer) obj).intValue() & 15) > 0) {
                    return true;
                }
                return false;
            case 1:
                return MeicamTimeline.lambda$hasSpeedEffect$1((y3l) obj);
            default:
                return Objects.nonNull((Writer) obj);
        }
    }
}
