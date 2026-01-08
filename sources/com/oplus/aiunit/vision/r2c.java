package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MagicEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class r2c extends f27 {
    public final /* synthetic */ g9a d;
    public na1.a<yyl> e;
    public final String f = "MagicEliminateRequester";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r2c(stl stl, d27 d27, y27.c cVar) {
        super(stl, d27, cVar);
        Intrinsics.checkNotNullParameter(stl, "glScope");
        Intrinsics.checkNotNullParameter(d27, "eliminateParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
        this.d = stl;
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final void cancel() {
        na1.a<yyl> aVar = this.e;
        if (aVar != null) {
            aVar.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.f27
    public final String d() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final void execute() {
        this.b.a(new v37(EliminateState.LAYER_RECOGNIZE_START, this, null, 508));
        d27 d27 = this.f3933a;
        Bitmap f = w52.f(d27.b, null);
        this.e = g(new w2c(d27.f3092a, f, d27.c), new na1.c(f) { // from class: com.oplus.aiunit.vision.q2c
            public final /* synthetic */ Bitmap b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                yyl yyl = (yyl) obj;
                r2c r2c = r2c.this;
                Intrinsics.checkNotNullParameter(r2c, "this$0");
                r2c.b.a(new v37(EliminateState.FINAL_RESULT, r2c, this.b, 504));
            }
        });
    }

    @Override // com.oplus.aiunit.vision.f27, com.oplus.aiunit.vision.g9a
    public final <T> na1.a<T> g(re8.a<T> aVar, na1.c<T> cVar) {
        Intrinsics.checkNotNullParameter(aVar, "job");
        return this.d.g(aVar, cVar);
    }
}
