package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserAssetsTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.UserAssetsTrackHelper$track$1", f = "UserAssetsTrackHelper.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class w8n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public w8n(Continuation<? super w8n> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w8n(continuation);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (r15v2 java.lang.Object), (wrap: char : ?: SGET   org.apache.commons.codec.language.Soundex.SILENT_MARKER char), (r11v22 java.lang.Object)] */
    /* JADX WARNING: Can't wrap try/catch for region: R(61:47|51|52|(0)(0)|56|(0)|59|(0)|300|62|301|63|(55:65|68|69|303|70|(0)|84|85|86|(0)|89|332|90|(0)|101|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284|285|286)|79|86|(0)|89|332|90|(0)|101|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284|285|286) */
    /* JADX WARNING: Can't wrap try/catch for region: R(63:17|(2:18|(1:20)(1:338))|21|319|22|(10:24|317|25|26|(5:29|(2:31|356)(1:357)|32|315|27)|355|33|326|34|35)(1:48)|52|(1:54)(1:55)|56|(1:58)|59|(1:61)|300|62|301|63|(52:68|69|303|70|(3:313|72|(47:74|85|86|(1:88)|89|332|90|(42:95|(3:307|97|(40:99|108|109|(1:111)|112|336|113|(3:334|115|(33:117|118|127|330|128|(30:133|(13:136|(1:138)|139|140|(6:(1:143)|144|(1:146)(1:147)|(1:149)(1:150)|151|(3:153|(1:155)(1:156)|(1:160))(2:161|(1:163)))|(1:165)|166|(1:168)(1:169)|(1:171)(1:172)|173|(3:175|(1:177)(1:178)|(2:182|343))(2:183|(2:185|340)(1:344))|186|134)|339|190|191|(1:193)|194|(1:196)(1:197)|(1:199)(1:200)|201|(3:305|203|(15:205|237|321|238|(13:243|(8:246|(1:248)|249|(1:251)|252|(2:254|347)(1:348)|255|244)|346|259|260|(6:263|(1:265)|266|(2:268|350)(1:351)|269|261)|349|270|(6:273|(1:275)|276|(2:278|353)(1:354)|279|271)|352|280|(1:282)(1:283)|284)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)(3:206|207|208))|215|309|216|(2:218|(3:220|(9:223|(1:225)|226|(1:228)|229|(1:231)|232|233|221)|345))|236|237|321|238|(14:240|243|(1:244)|346|259|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284))|126|127|330|128|(31:130|133|(1:134)|339|190|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284))|107|108|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|101|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284))|84|85|86|(0)|89|332|90|(43:92|95|(0)|107|108|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|101|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284)|79|86|(0)|89|332|90|(0)|101|109|(0)|112|336|113|(0)|126|127|330|128|(0)|187|191|(0)|194|(0)(0)|(0)(0)|201|(0)|215|309|216|(0)|236|237|321|238|(0)|256|260|(1:261)|349|270|(1:271)|352|280|(0)(0)|284) */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02bc, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02bd, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02c0, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02c1, code lost:
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x034d, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x034e, code lost:
        r14 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0351, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0352, code lost:
        r6 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x0447, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x0448, code lost:
        com.oplus.aiunit.vision.kg8.l("UserAssetsTrackHelper", 3, "addAlbumSetFirst7AlbumsMap, error:", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x0537, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x0538, code lost:
        com.oplus.aiunit.vision.kg8.l("UserAssetsTrackHelper", 3, "addLocationAlbumsMap, error:", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x05d6, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:0x05d7, code lost:
        com.oplus.aiunit.vision.kg8.l("UserAssetsTrackHelper", 3, "addAllAlbumSetMap: ", r0);
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x02ee  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x037a A[Catch: Exception -> 0x0447, TryCatch #23 {Exception -> 0x0447, blocks: (B:128:0x0374, B:130:0x037a, B:133:0x0382, B:134:0x0387, B:136:0x038d, B:138:0x0395, B:139:0x0398, B:143:0x03a1, B:144:0x03a4, B:146:0x03ab, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c2, B:158:0x03c9, B:160:0x03cf, B:161:0x03dc, B:163:0x03e2, B:165:0x03f0, B:166:0x03f3, B:168:0x03fa, B:171:0x0401, B:173:0x0407, B:175:0x040d, B:177:0x0411, B:180:0x0418, B:182:0x041e, B:183:0x042b, B:185:0x0431, B:187:0x0440), top: B:330:0x0374 }] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x038d A[Catch: Exception -> 0x0447, TryCatch #23 {Exception -> 0x0447, blocks: (B:128:0x0374, B:130:0x037a, B:133:0x0382, B:134:0x0387, B:136:0x038d, B:138:0x0395, B:139:0x0398, B:143:0x03a1, B:144:0x03a4, B:146:0x03ab, B:149:0x03b2, B:151:0x03b8, B:153:0x03be, B:155:0x03c2, B:158:0x03c9, B:160:0x03cf, B:161:0x03dc, B:163:0x03e2, B:165:0x03f0, B:166:0x03f3, B:168:0x03fa, B:171:0x0401, B:173:0x0407, B:175:0x040d, B:177:0x0411, B:180:0x0418, B:182:0x041e, B:183:0x042b, B:185:0x0431, B:187:0x0440), top: B:330:0x0374 }] */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x0468  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x0474  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0477  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x047a  */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0481  */
    /* JADX WARNING: Removed duplicated region for block: B:218:0x04c5 A[Catch: Exception -> 0x0537, TryCatch #5 {Exception -> 0x0537, blocks: (B:216:0x04bb, B:218:0x04c5, B:220:0x04db, B:221:0x04e2, B:223:0x04e8, B:225:0x04f0, B:226:0x04f3, B:228:0x0508, B:229:0x050b, B:231:0x051e, B:232:0x0521), top: B:309:0x04bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x0565 A[Catch: Exception -> 0x05d6, TryCatch #15 {Exception -> 0x05d6, blocks: (B:238:0x055f, B:240:0x0565, B:243:0x056c, B:244:0x0571, B:246:0x0577, B:248:0x057f, B:249:0x0582, B:251:0x0586, B:252:0x0589, B:254:0x05a6, B:255:0x05b2, B:256:0x05cf), top: B:321:0x055f }] */
    /* JADX WARNING: Removed duplicated region for block: B:246:0x0577 A[Catch: Exception -> 0x05d6, TryCatch #15 {Exception -> 0x05d6, blocks: (B:238:0x055f, B:240:0x0565, B:243:0x056c, B:244:0x0571, B:246:0x0577, B:248:0x057f, B:249:0x0582, B:251:0x0586, B:252:0x0589, B:254:0x05a6, B:255:0x05b2, B:256:0x05cf), top: B:321:0x055f }] */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x063e  */
    /* JADX WARNING: Removed duplicated region for block: B:273:0x0675  */
    /* JADX WARNING: Removed duplicated region for block: B:282:0x06c7  */
    /* JADX WARNING: Removed duplicated region for block: B:283:0x06c9  */
    /* JADX WARNING: Removed duplicated region for block: B:305:0x048d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x02ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:334:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01ca A[Catch: Exception -> 0x022b, all -> 0x0233, TryCatch #1 {Exception -> 0x022b, blocks: (B:63:0x01c4, B:65:0x01ca, B:68:0x01d1), top: B:301:0x01c4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0253  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x025e A[Catch: Exception -> 0x02c0, all -> 0x02bc, TryCatch #25 {Exception -> 0x02c0, all -> 0x02bc, blocks: (B:90:0x0258, B:92:0x025e, B:95:0x0265), top: B:332:0x0258 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
        // Method dump skipped, instructions count: 1835
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w8n.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((w8n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
