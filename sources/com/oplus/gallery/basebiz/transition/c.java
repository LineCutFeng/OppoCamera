package com.oplus.gallery.basebiz.transition;

import com.oplus.aiunit.vision.fmg;
import com.oplus.aiunit.vision.lmg;
import com.oplus.aiunit.vision.xx0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: PhotoPageTransition.kt */
/* loaded from: classes8.dex */
public interface c<Value> {

    /* compiled from: PhotoPageTransition.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: com.oplus.gallery.basebiz.transition.c */
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void a(c cVar, xx0 xx0, Function0 function0, Function0 function02, lmg lmg, fmg fmg, int i) {
            if ((i & 2) != 0) {
                function0 = f.INSTANCE;
            }
            if ((i & 4) != 0) {
                function02 = g.INSTANCE;
            }
            Function0 function03 = lmg;
            if ((i & 8) != 0) {
                function03 = h.INSTANCE;
            }
            Function0 function04 = fmg;
            if ((i & 16) != 0) {
                function04 = i.INSTANCE;
            }
            cVar.a(xx0, function0, function02, function03, function04);
        }
    }

    void a(xx0<Value> xx0, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04);
}
