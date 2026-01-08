package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class fm extends Lambda implements Function0<dsa> {
    final /* synthetic */ BitmapFactory.Options $bitmapOptions;
    final /* synthetic */ k5a $cancelable;
    final /* synthetic */ gm.h $decodeOption;
    final /* synthetic */ int $targetSize;
    final /* synthetic */ int $type;
    final /* synthetic */ sl this$0;

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isInterceptDecode so return";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fm(sl slVar, gm.h hVar, k5a k5a, BitmapFactory.Options options, int i, int i2) {
        super(0);
        this.this$0 = slVar;
        this.$decodeOption = hVar;
        this.$cancelable = k5a;
        this.$bitmapOptions = options;
        this.$targetSize = i;
        this.$type = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final dsa invoke() {
        if (((Boolean) this.this$0.v.getValue()).booleanValue()) {
            sl slVar = this.this$0;
            qwb qwb = slVar.b.f10117a;
            if (q64.l(slVar.f4639a, (long) qwb.R(), (long) qwb.y(), qwb.w(), String.valueOf(qwb.F()))) {
                kg8.c("AbsGalleryImageBitmapRequester", 5, a.INSTANCE);
                return null;
            } else if (kni.c(this.$decodeOption.d)) {
                lyi lyi = new lyi(this.$cancelable);
                gm.h hVar = this.$decodeOption;
                String str = hVar.f4641a;
                String valueOf = String.valueOf(hVar.c);
                BitmapFactory.Options options = this.$bitmapOptions;
                int i = this.$targetSize;
                int i2 = this.$type;
                boolean booleanValue = this.$decodeOption.e.invoke(Integer.valueOf(i2)).booleanValue();
                long b = this.this$0.b.b();
                ParcelFileDescriptor i3 = q64.i(str, valueOf);
                if (i3 == null) {
                    return null;
                }
                return q64.c(lyi, i3, options, i, i2, str, true, booleanValue, b, false);
            } else {
                lyi lyi2 = new lyi(this.$cancelable);
                gm.h hVar2 = this.$decodeOption;
                String str2 = hVar2.f4641a;
                String valueOf2 = String.valueOf(hVar2.c);
                BitmapFactory.Options options2 = this.$bitmapOptions;
                int i4 = this.$targetSize;
                int i5 = this.$type;
                return q64.e(lyi2, str2, valueOf2, options2, i4, i5, this.$decodeOption.e.invoke(Integer.valueOf(i5)).booleanValue(), this.this$0.b.b(), false);
            }
        } else {
            lyi lyi3 = new lyi(this.$cancelable);
            gm.h hVar3 = this.$decodeOption;
            String str3 = hVar3.f4641a;
            String valueOf3 = String.valueOf(hVar3.c);
            BitmapFactory.Options options3 = this.$bitmapOptions;
            int i6 = this.$targetSize;
            int i7 = this.$type;
            return q64.e(lyi3, str3, valueOf3, options3, i6, i7, this.$decodeOption.e.invoke(Integer.valueOf(i7)).booleanValue(), this.this$0.b.b(), false);
        }
    }
}
