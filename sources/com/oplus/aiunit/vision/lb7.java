package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class lb7 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6693a;

    public /* synthetic */ lb7(int i) {
        this.f6693a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f6693a) {
            case 0:
                if ((((Integer) obj).intValue() & 15) > 0) {
                    return true;
                }
                return false;
            default:
                int i = EditorActivity.p0;
                return !((o7h) obj).l;
        }
    }
}
