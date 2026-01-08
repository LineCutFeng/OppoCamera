package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsGalleryImageBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class am extends Lambda implements Function0<dsa> {
    final /* synthetic */ gm.h $decodeOption;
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
            return "decodeFromExtendedIfNeed Meta data is null when parse from file.";
        }
    }

    /* compiled from: AbsGalleryImageBitmapRequester.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ gm.h $decodeOption;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gm.h hVar, Throwable th) {
            super(0);
            this.$decodeOption = hVar;
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("decodeFromExtendedIfNeed filePath:");
            sb.append(hma.l(this.$decodeOption.f4641a));
            sb.append(" error:");
            return hb5.b(this.$it, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public am(sl slVar, gm.h hVar) {
        super(0);
        this.this$0 = slVar;
        this.$decodeOption = hVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #2 {all -> 0x0053, blocks: (B:3:0x0006, B:17:0x0044, B:4:0x000d, B:6:0x001c, B:12:0x0025, B:13:0x0033, B:15:0x003b), top: B:28:0x0006 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0076  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.dsa invoke() {
        /*
            r11 = this;
            java.lang.String r0 = "AbsGalleryImageBitmapRequester"
            com.oplus.aiunit.vision.gm$h r1 = r11.$decodeOption
            r2 = 3
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0053
            com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer r4 = new com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer     // Catch: all -> 0x0053
            r4.<init>()     // Catch: all -> 0x0053
            java.lang.String r1 = r1.f4641a     // Catch: all -> 0x004c
            com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode r5 = com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode.MODE_READ     // Catch: all -> 0x004c
            r4.setDataSource(r1, r5)     // Catch: all -> 0x004c
            java.lang.String r1 = "final.quick.jpegr"
            byte[] r5 = r4.getExtensionData(r1)     // Catch: all -> 0x004c
            if (r5 == 0) goto L_0x0033
            int r1 = r5.length     // Catch: all -> 0x004c
            if (r1 != 0) goto L_0x0021
            r1 = 1
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            if (r1 == 0) goto L_0x0025
            goto L_0x0033
        L_0x0025:
            r6 = 0
            int r7 = r5.length     // Catch: all -> 0x004c
            android.graphics.BitmapFactory$Options r8 = new android.graphics.BitmapFactory$Options     // Catch: all -> 0x004c
            r8.<init>()     // Catch: all -> 0x004c
            r9 = 0
            r10 = 0
            android.graphics.Bitmap r1 = com.oplus.aiunit.vision.w42.d(r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x004c
            goto L_0x0039
        L_0x0033:
            com.oplus.aiunit.vision.am$a r1 = com.oplus.aiunit.vision.am.a.INSTANCE     // Catch: all -> 0x004c
            com.oplus.aiunit.vision.kg8.c(r0, r2, r1)     // Catch: all -> 0x004c
            r1 = r3
        L_0x0039:
            if (r1 == 0) goto L_0x0043
            com.oplus.aiunit.vision.dsa r5 = new com.oplus.aiunit.vision.dsa     // Catch: all -> 0x004c
            com.oplus.gallery.standard_lib.codec.ImageCode r6 = com.oplus.gallery.standard_lib.codec.ImageCode.SUCCESS     // Catch: all -> 0x004c
            r5.<init>(r1, r6)     // Catch: all -> 0x004c
            goto L_0x0044
        L_0x0043:
            r5 = r3
        L_0x0044:
            kotlin.io.CloseableKt.closeFinally(r4, r3)     // Catch: all -> 0x0053
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r5)     // Catch: all -> 0x0053
            goto L_0x005e
        L_0x004c:
            r1 = move-exception
            throw r1     // Catch: all -> 0x004e
        L_0x004e:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch: all -> 0x0053
            throw r5     // Catch: all -> 0x0053
        L_0x0053:
            r1 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x005e:
            com.oplus.aiunit.vision.gm$h r11 = r11.$decodeOption
            java.lang.Throwable r4 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r4 == 0) goto L_0x006f
            com.oplus.aiunit.vision.am$b r5 = new com.oplus.aiunit.vision.am$b
            r5.<init>(r11, r4)
            r11 = 4
            com.oplus.aiunit.vision.kg8.s(r0, r2, r3, r5, r11)
        L_0x006f:
            boolean r11 = kotlin.Result.m105isFailureimpl(r1)
            if (r11 == 0) goto L_0x0076
            goto L_0x0077
        L_0x0076:
            r3 = r1
        L_0x0077:
            com.oplus.aiunit.vision.dsa r3 = (com.oplus.aiunit.vision.dsa) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.am.invoke():com.oplus.aiunit.vision.dsa");
    }
}
