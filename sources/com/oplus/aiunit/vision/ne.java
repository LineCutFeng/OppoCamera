package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiVM.kt */
/* loaded from: classes10.dex */
public final class ne extends Lambda implements Function1<Bitmap, Unit> {
    final /* synthetic */ de this$0;

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[checkAndExecute] error, can't not previewBitmap";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ne(de deVar) {
        super(1);
        this.this$0 = deVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
        invoke(bitmap);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap) {
        if (bitmap == null) {
            k8i<be> k8i = this.this$0.f;
            if (k8i != null) {
                k8i.a(new be(null, false, null, null, false, null, false, AIGraffitiStatus.STATUS_FAIL, 5, 45055));
            }
            this.this$0.o(AIGraffitiStatus.STATUS_FAIL);
            kg8.s("AIGraffitiVM", 3, null, a.INSTANCE, 4);
        }
    }
}
