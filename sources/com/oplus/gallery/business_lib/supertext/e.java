package com.oplus.gallery.business_lib.supertext;

import android.graphics.BitmapFactory;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.lu2;
import com.oplus.aiunit.vision.o90;
import com.oplus.aiunit.vision.w85;
import com.oplus.gallery.business_lib.supertext.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: SuperTextAbility.kt */
/* loaded from: classes8.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $destFilePath;
    final /* synthetic */ lu2 $newKey;
    final /* synthetic */ lu2 $oldKey;
    final /* synthetic */ String $srcFilePath;
    final /* synthetic */ a this$0;

    /* compiled from: SuperTextAbility.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<o90, Unit> {
        final /* synthetic */ String $destFilePath;
        final /* synthetic */ String $srcFilePath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(1);
            this.$destFilePath = str;
            this.$srcFilePath = str2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(o90 o90) {
            invoke(o90);
            return Unit.INSTANCE;
        }

        public final void invoke(o90 o90) {
            BitmapFactory.Options j = w85.j(this.$destFilePath);
            BitmapFactory.Options j2 = w85.j(this.$srcFilePath);
            a.C0667a aVar = a.h;
            int i = j.outWidth;
            int i2 = j.outHeight;
            int i3 = j2.outWidth;
            int i4 = j2.outHeight;
            aVar.getClass();
            float a2 = a.C0667a.a(i, i2, i3, i4);
            if (o90 != null) {
                eil.b(o90, a2, a2);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, lu2 lu2, lu2 lu22, String str, String str2) {
        super(0);
        this.this$0 = aVar;
        this.$oldKey = lu2;
        this.$newKey = lu22;
        this.$destFilePath = str;
        this.$srcFilePath = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.o(this.$oldKey, this.$newKey, new a(this.$destFilePath, this.$srcFilePath));
    }
}
