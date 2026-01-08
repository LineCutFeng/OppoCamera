package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkDownloadAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class fqn implements x41<z2j> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ypn f4245a;
    public final /* synthetic */ Function2<Boolean, c5i, Unit> b;

    /* compiled from: WatermarkDownloadAbilityImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $code;
        final /* synthetic */ String $msg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, String str) {
            super(0);
            this.$code = i;
            this.$msg = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onFailed] enqueue failed. ErrorCode: " + this.$code + ", msg: " + this.$msg;
        }
    }

    public fqn(ypn ypn, sa3 sa3) {
        this.f4245a = ypn;
        this.b = sa3;
    }

    @Override // com.oplus.aiunit.vision.x41
    public final void onFailed(int i, String str) {
        kg8.s("WatermarkDownloadAbilityImpl", 3, null, new a(i, str), 4);
        this.b.invoke(Boolean.FALSE, new c5i(ProcessResultCode.FAIL_DOWNLOAD_RESULT_ERROR));
        ypn.j = null;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:456:0x0314 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r8v45. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r9v41. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r6v29. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.oplus.aiunit.vision.l3j, com.oplus.aiunit.vision.kh2] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v41, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x04b8, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9.d, r6.d()) != false) goto L_0x04bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x05e4, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11.n, r2) != false) goto L_0x05e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:366:0x06a0, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2.n, r11) != false) goto L_0x06a4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x037e  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x03a0  */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x03bf  */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x03d1  */
    /* JADX WARNING: Removed duplicated region for block: B:214:0x03e3  */
    /* JADX WARNING: Removed duplicated region for block: B:220:0x03f5  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x0411  */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0415  */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x05b1  */
    /* JADX WARNING: Removed duplicated region for block: B:304:0x05b3  */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x05b6  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x05cf  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x05d2  */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x066c  */
    /* JADX WARNING: Removed duplicated region for block: B:350:0x066e  */
    /* JADX WARNING: Removed duplicated region for block: B:352:0x0671  */
    /* JADX WARNING: Removed duplicated region for block: B:358:0x0689  */
    /* JADX WARNING: Removed duplicated region for block: B:359:0x068b  */
    /* JADX WARNING: Removed duplicated region for block: B:361:0x068e  */
    /* JADX WARNING: Unknown variable types count: 2 */
    @Override // com.oplus.aiunit.vision.x41
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onSuccess(com.oplus.aiunit.vision.z2j r28) {
        /*
        // Method dump skipped, instructions count: 2227
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fqn.onSuccess(java.lang.Object):void");
    }
}
