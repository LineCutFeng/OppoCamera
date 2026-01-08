package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.util.ArraySet;
import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: MediaDataEntryHelper.kt */
@SourceDebugExtension({"SMAP\nMediaDataEntryHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,834:1\n693#1,10:873\n693#1,10:883\n693#1,10:893\n693#1,10:903\n693#1,10:913\n693#1,10:923\n693#1,10:933\n693#1,10:943\n693#1,10:953\n693#1,10:963\n693#1,10:973\n693#1,10:983\n693#1,10:993\n693#1,10:1003\n693#1,10:1013\n693#1,10:1023\n693#1,10:1033\n693#1,10:1043\n693#1,10:1053\n693#1,10:1063\n693#1,10:1073\n693#1,10:1083\n693#1,10:1093\n693#1,10:1103\n693#1,10:1113\n693#1,10:1123\n693#1,10:1133\n693#1,10:1143\n693#1,10:1153\n693#1,10:1163\n693#1,10:1173\n693#1,10:1183\n693#1,10:1193\n13309#2,2:835\n1855#3,2:837\n1855#3:839\n1856#3:849\n1855#3:851\n1856#3:853\n1179#3,2:854\n1253#3,4:856\n1179#3,2:860\n1253#3,4:862\n1179#3,2:866\n1253#3,4:868\n25#4,6:840\n31#4,2:847\n1#5:846\n1#5:852\n215#6:850\n216#6:872\n*S KotlinDebug\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper\n*L\n635#1:873,10\n651#1:883,10\n652#1:893,10\n653#1:903,10\n654#1:913,10\n655#1:923,10\n656#1:933,10\n657#1:943,10\n658#1:953,10\n659#1:963,10\n660#1:973,10\n661#1:983,10\n662#1:993,10\n663#1:1003,10\n664#1:1013,10\n665#1:1023,10\n666#1:1033,10\n667#1:1043,10\n668#1:1053,10\n669#1:1063,10\n670#1:1073,10\n671#1:1083,10\n672#1:1093,10\n673#1:1103,10\n674#1:1113,10\n675#1:1123,10\n678#1:1133,10\n679#1:1143,10\n680#1:1153,10\n681#1:1163,10\n682#1:1173,10\n683#1:1183,10\n684#1:1193,10\n146#1:835,2\n300#1:837,2\n376#1:839\n376#1:849\n600#1:851\n600#1:853\n610#1:854,2\n610#1:856,4\n614#1:860,2\n614#1:862,4\n618#1:866,2\n618#1:868,4\n384#1:840,6\n384#1:847,2\n384#1:846\n585#1:850\n585#1:872\n*E\n"})
/* loaded from: classes9.dex */
public final class hjc {

    /* renamed from: a  reason: collision with root package name */
    public static final hjc f5106a = new hjc();
    public static final a b = new a(0);
    public static final a c = new a(0);
    public static final a d = new a(0);
    public static final a e = new a(0);
    public static final a f = new a(0);

    /* compiled from: MediaDataEntryHelper.kt */
    @SourceDebugExtension({"SMAP\nMediaDataEntryHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper$TableQueryCollection\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,834:1\n18#2:835\n18#2:837\n26#3:836\n26#3:838\n1855#4,2:839\n1#5:841\n*S KotlinDebug\n*F\n+ 1 MediaDataEntryHelper.kt\ncom/oplus/gallery/framework/abilities/search/isolate/MediaDataEntryHelper$TableQueryCollection\n*L\n782#1:835\n783#1:837\n782#1:836\n783#1:838\n789#1:839,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList<String> f5107a;
        public final ArrayList<String> b;
        public final ArraySet<String> c;
        public final ArrayList<String> d;

        /* compiled from: MediaDataEntryHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.hjc$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public /* synthetic */ class C0235a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f5108a;

            static {
                int[] iArr = new int[DataObserver$Operation.values().length];
                try {
                    iArr[DataObserver$Operation.DELETE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DataObserver$Operation.UPDATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f5108a = iArr;
            }
        }

        static {
            Pattern.compile("_id IN \\((.*?)\\)");
            Pattern.compile("\"(\\d+)\"");
        }

        public a(int i) {
            ArrayList<String> arrayList = new ArrayList<>();
            ArrayList<String> arrayList2 = new ArrayList<>();
            ArraySet<String> arraySet = new ArraySet<>();
            ArrayList<String> arrayList3 = new ArrayList<>();
            Intrinsics.checkNotNullParameter(arrayList, "tableUpdateSelectionList");
            Intrinsics.checkNotNullParameter(arrayList2, "tableUpdateSelectionArgsList");
            Intrinsics.checkNotNullParameter(arraySet, "tableUpdateProjectionSet");
            Intrinsics.checkNotNullParameter(arrayList3, "tableDeleteIDList");
            this.f5107a = arrayList;
            this.b = arrayList2;
            this.c = arraySet;
            this.d = arrayList3;
        }

        public final void a(DataObserver$Operation dataObserver$Operation, ijc ijc) {
            Intrinsics.checkNotNullParameter(dataObserver$Operation, "operation");
            Intrinsics.checkNotNullParameter(ijc, "queryReq");
            String str = null;
            if (C0235a.f5108a[dataObserver$Operation.ordinal()] == 2) {
                StringBuilder sb = new StringBuilder();
                ArrayList<String> arrayList = this.f5107a;
                if (!arrayList.isEmpty()) {
                    for (String str2 : arrayList) {
                        sb.append(str2);
                        sb.append(" OR ");
                    }
                    if (StringsKt__StringsKt.endsWith$default((CharSequence) sb, (CharSequence) " OR ", false, 2, (Object) null)) {
                        Intrinsics.checkNotNullExpressionValue(sb.delete(sb.lastIndexOf(" OR "), sb.length()), "delete(...)");
                    }
                }
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                if (!StringsKt.isBlank(sb2)) {
                    str = sb2;
                }
                if (str != null) {
                    ArrayList<String> arrayList2 = this.b;
                    ArraySet<String> arraySet = this.c;
                    ijc.invoke((ijc) str, (String) arrayList2, (ArrayList<String>) arraySet);
                    arrayList.clear();
                    arrayList2.clear();
                    arraySet.clear();
                    return;
                }
                return;
            }
            kg8.K("Search.MediaDataEntryHelper", "[collectQueryByOperation] Unexpected operation", null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1000:0x1120, code lost:
        r9 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1007:0x113a, code lost:
        if (r17 == null) goto L_0x1180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1015:0x115c, code lost:
        if (r17 == null) goto L_0x1180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:1023:0x117e, code lost:
        if (r17 == null) goto L_0x1180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x01ed, code lost:
        if (r11 == null) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0038, code lost:
        if (r2 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x021a, code lost:
        if (r12 == null) goto L_0x0270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0232, code lost:
        if (r12 == null) goto L_0x0270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003b, code lost:
        r4 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x0250, code lost:
        if (r12 == null) goto L_0x0270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x026e, code lost:
        if (r12 == null) goto L_0x0270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x029b, code lost:
        if (r8 == null) goto L_0x02ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02b1, code lost:
        if (r8 == null) goto L_0x02ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x02cf, code lost:
        if (r8 == null) goto L_0x02ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x02ed, code lost:
        if (r8 == null) goto L_0x02ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x031b, code lost:
        if (r8 == null) goto L_0x036f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x0331, code lost:
        if (r8 == null) goto L_0x036f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x034f, code lost:
        if (r8 == null) goto L_0x036f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0052, code lost:
        if (r2 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x036d, code lost:
        if (r8 == null) goto L_0x036f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x039a, code lost:
        if (r5 == null) goto L_0x03ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x03b0, code lost:
        if (r5 == null) goto L_0x03ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:0x03ce, code lost:
        if (r5 == null) goto L_0x03ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x03ec, code lost:
        if (r5 == null) goto L_0x03ee;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x041a, code lost:
        if (r3 == null) goto L_0x046e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0430, code lost:
        if (r3 == null) goto L_0x046e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x044e, code lost:
        if (r3 == null) goto L_0x046e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x046c, code lost:
        if (r3 == null) goto L_0x046e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
        if (r2 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:268:0x049f, code lost:
        if (r3 == null) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x04b5, code lost:
        if (r3 == null) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x04d3, code lost:
        if (r3 == null) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:288:0x04f1, code lost:
        if (r3 == null) goto L_0x04f3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:299:0x0520, code lost:
        if (r3 == null) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:305:0x0536, code lost:
        if (r3 == null) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:312:0x0554, code lost:
        if (r3 == null) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:319:0x0572, code lost:
        if (r3 == null) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008e, code lost:
        if (r2 == null) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:330:0x05af, code lost:
        if (r1 == null) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x05c7, code lost:
        if (r1 == null) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:341:0x05de, code lost:
        if (r1 == null) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:348:0x05fc, code lost:
        if (r1 == null) goto L_0x05fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:359:0x062d, code lost:
        if (r1 == null) goto L_0x0681;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:365:0x0643, code lost:
        if (r1 == null) goto L_0x0681;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:372:0x0661, code lost:
        if (r1 == null) goto L_0x0681;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:379:0x067f, code lost:
        if (r1 == null) goto L_0x0681;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:390:0x06b4, code lost:
        if (r1 == null) goto L_0x070b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:391:0x06b7, code lost:
        r20 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:397:0x06cd, code lost:
        if (r1 == null) goto L_0x070b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:404:0x06eb, code lost:
        if (r1 == null) goto L_0x070b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:411:0x0709, code lost:
        if (r1 == null) goto L_0x070b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:421:0x0736, code lost:
        if (r1 == null) goto L_0x078a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:427:0x074c, code lost:
        if (r1 == null) goto L_0x078a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:434:0x076a, code lost:
        if (r1 == null) goto L_0x078a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:441:0x0788, code lost:
        if (r1 == null) goto L_0x078a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:452:0x07b9, code lost:
        if (r1 == null) goto L_0x080d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:458:0x07cf, code lost:
        if (r1 == null) goto L_0x080d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:465:0x07ed, code lost:
        if (r1 == null) goto L_0x080d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:472:0x080b, code lost:
        if (r1 == null) goto L_0x080d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:483:0x0840, code lost:
        if (r1 == null) goto L_0x0894;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:489:0x0856, code lost:
        if (r1 == null) goto L_0x0894;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:496:0x0874, code lost:
        if (r1 == null) goto L_0x0894;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:503:0x0892, code lost:
        if (r1 == null) goto L_0x0894;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:514:0x08cd, code lost:
        if (r4 == null) goto L_0x091c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:521:0x08e5, code lost:
        if (r4 == null) goto L_0x091c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:525:0x08fc, code lost:
        if (r4 == null) goto L_0x091c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:532:0x091a, code lost:
        if (r4 == null) goto L_0x091c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:543:0x094b, code lost:
        if (r4 == null) goto L_0x099f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:549:0x0961, code lost:
        if (r4 == null) goto L_0x099f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0115, code lost:
        if (r10 == null) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:556:0x097f, code lost:
        if (r4 == null) goto L_0x099f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0118, code lost:
        r8 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:563:0x099d, code lost:
        if (r4 == null) goto L_0x099f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:574:0x09cf, code lost:
        if (r4 == null) goto L_0x0a23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:580:0x09e5, code lost:
        if (r4 == null) goto L_0x0a23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:587:0x0a03, code lost:
        if (r4 == null) goto L_0x0a23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:594:0x0a21, code lost:
        if (r4 == null) goto L_0x0a23;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:605:0x0a52, code lost:
        if (r4 == null) goto L_0x0aa6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:611:0x0a68, code lost:
        if (r4 == null) goto L_0x0aa6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:618:0x0a86, code lost:
        if (r4 == null) goto L_0x0aa6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:625:0x0aa4, code lost:
        if (r4 == null) goto L_0x0aa6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x012f, code lost:
        if (r10 == null) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:636:0x0ad5, code lost:
        if (r4 == null) goto L_0x0b29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:642:0x0aeb, code lost:
        if (r4 == null) goto L_0x0b29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:649:0x0b09, code lost:
        if (r4 == null) goto L_0x0b29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:656:0x0b27, code lost:
        if (r4 == null) goto L_0x0b29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:667:0x0b59, code lost:
        if (r4 == null) goto L_0x0bad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:673:0x0b6f, code lost:
        if (r4 == null) goto L_0x0bad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:680:0x0b8d, code lost:
        if (r4 == null) goto L_0x0bad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:687:0x0bab, code lost:
        if (r4 == null) goto L_0x0bad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:698:0x0bdc, code lost:
        if (r4 == null) goto L_0x0c30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x014d, code lost:
        if (r10 == null) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:704:0x0bf2, code lost:
        if (r4 == null) goto L_0x0c30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:711:0x0c10, code lost:
        if (r4 == null) goto L_0x0c30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:718:0x0c2e, code lost:
        if (r4 == null) goto L_0x0c30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:729:0x0c5f, code lost:
        if (r4 == null) goto L_0x0cb3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:735:0x0c75, code lost:
        if (r4 == null) goto L_0x0cb3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:742:0x0c93, code lost:
        if (r4 == null) goto L_0x0cb3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:749:0x0cb1, code lost:
        if (r4 == null) goto L_0x0cb3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:760:0x0ce7, code lost:
        if (r4 == null) goto L_0x0d3b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:766:0x0cfd, code lost:
        if (r4 == null) goto L_0x0d3b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x016b, code lost:
        if (r10 == null) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:773:0x0d1b, code lost:
        if (r4 == null) goto L_0x0d3b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:780:0x0d39, code lost:
        if (r4 == null) goto L_0x0d3b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:791:0x0d6e, code lost:
        if (r4 == null) goto L_0x0dc2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:797:0x0d84, code lost:
        if (r4 == null) goto L_0x0dc2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:804:0x0da2, code lost:
        if (r4 == null) goto L_0x0dc2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:811:0x0dc0, code lost:
        if (r4 == null) goto L_0x0dc2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:819:0x0df7, code lost:
        if (r4 == null) goto L_0x0e4d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:826:0x0e0f, code lost:
        if (r4 == null) goto L_0x0e4d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0197, code lost:
        if (r11 == null) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:833:0x0e2d, code lost:
        if (r4 == null) goto L_0x0e4d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x019a, code lost:
        r8 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:840:0x0e4b, code lost:
        if (r4 == null) goto L_0x0e4d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:848:0x0e7e, code lost:
        if (r4 == null) goto L_0x0ed4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:855:0x0e96, code lost:
        if (r4 == null) goto L_0x0ed4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:862:0x0eb4, code lost:
        if (r4 == null) goto L_0x0ed4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:869:0x0ed2, code lost:
        if (r4 == null) goto L_0x0ed4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:877:0x0f05, code lost:
        if (r4 == null) goto L_0x0f5b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:884:0x0f1d, code lost:
        if (r4 == null) goto L_0x0f5b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:891:0x0f3b, code lost:
        if (r4 == null) goto L_0x0f5b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:898:0x0f59, code lost:
        if (r4 == null) goto L_0x0f5b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:906:0x0f8c, code lost:
        if (r4 == null) goto L_0x0fe2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x01b1, code lost:
        if (r11 == null) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:913:0x0fa4, code lost:
        if (r4 == null) goto L_0x0fe2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:920:0x0fc2, code lost:
        if (r4 == null) goto L_0x0fe2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:927:0x0fe0, code lost:
        if (r4 == null) goto L_0x0fe2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:935:0x100f, code lost:
        if (r6 == null) goto L_0x1065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:942:0x1027, code lost:
        if (r6 == null) goto L_0x1065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:949:0x1045, code lost:
        if (r6 == null) goto L_0x1065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:956:0x1063, code lost:
        if (r6 == null) goto L_0x1065;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:967:0x1094, code lost:
        if (r6 == null) goto L_0x10e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:973:0x10aa, code lost:
        if (r6 == null) goto L_0x10e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01cf, code lost:
        if (r11 == null) goto L_0x01ef;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:980:0x10c8, code lost:
        if (r6 == null) goto L_0x10e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:987:0x10e6, code lost:
        if (r6 == null) goto L_0x10e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:999:0x111d, code lost:
        if (r17 == null) goto L_0x1180;
     */
    /* JADX WARNING: Removed duplicated region for block: B:415:0x0717  */
    /* JADX WARNING: Removed duplicated region for block: B:445:0x0794  */
    /* JADX WARNING: Removed duplicated region for block: B:446:0x0798  */
    /* JADX WARNING: Removed duplicated region for block: B:476:0x081b  */
    /* JADX WARNING: Removed duplicated region for block: B:477:0x081f  */
    /* JADX WARNING: Removed duplicated region for block: B:507:0x08a8  */
    /* JADX WARNING: Removed duplicated region for block: B:508:0x08ac  */
    /* JADX WARNING: Removed duplicated region for block: B:536:0x0926  */
    /* JADX WARNING: Removed duplicated region for block: B:537:0x092a  */
    /* JADX WARNING: Removed duplicated region for block: B:567:0x09aa  */
    /* JADX WARNING: Removed duplicated region for block: B:568:0x09ae  */
    /* JADX WARNING: Removed duplicated region for block: B:598:0x0a2d  */
    /* JADX WARNING: Removed duplicated region for block: B:599:0x0a31  */
    /* JADX WARNING: Removed duplicated region for block: B:629:0x0ab0  */
    /* JADX WARNING: Removed duplicated region for block: B:630:0x0ab4  */
    /* JADX WARNING: Removed duplicated region for block: B:660:0x0b34  */
    /* JADX WARNING: Removed duplicated region for block: B:661:0x0b38  */
    /* JADX WARNING: Removed duplicated region for block: B:691:0x0bb7  */
    /* JADX WARNING: Removed duplicated region for block: B:692:0x0bbb  */
    /* JADX WARNING: Removed duplicated region for block: B:722:0x0c3a  */
    /* JADX WARNING: Removed duplicated region for block: B:723:0x0c3e  */
    /* JADX WARNING: Removed duplicated region for block: B:753:0x0cc2  */
    /* JADX WARNING: Removed duplicated region for block: B:754:0x0cc6  */
    /* JADX WARNING: Removed duplicated region for block: B:784:0x0d49  */
    /* JADX WARNING: Removed duplicated region for block: B:785:0x0d4d  */
    /* JADX WARNING: Removed duplicated region for block: B:815:0x0dd5  */
    /* JADX WARNING: Removed duplicated region for block: B:816:0x0ddb  */
    /* JADX WARNING: Removed duplicated region for block: B:844:0x0e5c  */
    /* JADX WARNING: Removed duplicated region for block: B:845:0x0e62  */
    /* JADX WARNING: Removed duplicated region for block: B:873:0x0ee3  */
    /* JADX WARNING: Removed duplicated region for block: B:874:0x0ee9  */
    /* JADX WARNING: Removed duplicated region for block: B:902:0x0f6a  */
    /* JADX WARNING: Removed duplicated region for block: B:903:0x0f70  */
    /* JADX WARNING: Removed duplicated region for block: B:931:0x0ff1  */
    /* JADX WARNING: Removed duplicated region for block: B:932:0x0ff5  */
    /* JADX WARNING: Removed duplicated region for block: B:960:0x106f  */
    /* JADX WARNING: Removed duplicated region for block: B:961:0x1073  */
    /* JADX WARNING: Removed duplicated region for block: B:991:0x10f2  */
    /* JADX WARNING: Removed duplicated region for block: B:992:0x10f8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList a(android.database.Cursor r45) {
        /*
        // Method dump skipped, instructions count: 4550
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hjc.a(android.database.Cursor):java.util.ArrayList");
    }

    public static ArrayList c(ArrayList arrayList, MutablePropertyReference1Impl mutablePropertyReference1Impl) {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Object collect = arrayList.stream().collect(Collectors.groupingBy(new s3h(mutablePropertyReference1Impl, 1)));
        Intrinsics.checkNotNullExpressionValue(collect, "collect(...)");
        for (Map.Entry entry : ((Map) collect).entrySet()) {
            List<wt0> list = (List) entry.getValue();
            if (list.size() == 1) {
                arrayList2.addAll(list);
            } else {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                wt0 wt0 = (wt0) list.get(0);
                for (wt0 wt02 : list) {
                    List<String> list2 = wt02.n;
                    if (list2 != null) {
                        arrayList3.addAll(list2);
                    }
                    List<String> list3 = wt02.o;
                    if (list3 != null) {
                        arrayList4.addAll(list3);
                    }
                    List<String> list4 = wt02.y;
                    if (list4 != null) {
                        arrayList5.addAll(list4);
                    }
                    List<String> list5 = wt02.x;
                    if (list5 != null) {
                        arrayList6.addAll(list5);
                    }
                    List<String> list6 = wt02.z;
                    if (list6 != null) {
                        arrayList7.addAll(list6);
                    }
                    List<String> list7 = wt02.A;
                    if (list7 != null) {
                        arrayList8.addAll(list7);
                    }
                    List<String> list8 = wt02.k;
                    if (list8 != null) {
                        linkedHashSet.addAll(list8);
                    }
                }
                List<Pair> zip = CollectionsKt.zip(arrayList3, arrayList4);
                LinkedHashMap linkedHashMap = new LinkedHashMap(z53.a(zip, 16));
                for (Pair pair : zip) {
                    Pair pair2 = TuplesKt.to(pair.getFirst(), pair.getSecond());
                    linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                }
                wt0.n = CollectionsKt.toMutableList((Collection) linkedHashMap.keySet());
                wt0.o = CollectionsKt.toMutableList(linkedHashMap.values());
                List<Pair> zip2 = CollectionsKt.zip(arrayList7, arrayList8);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(z53.a(zip2, 16));
                for (Pair pair3 : zip2) {
                    Pair pair4 = TuplesKt.to(pair3.getFirst(), pair3.getSecond());
                    linkedHashMap2.put(pair4.getFirst(), pair4.getSecond());
                }
                wt0.z = CollectionsKt.toMutableList((Collection) linkedHashMap2.keySet());
                wt0.A = CollectionsKt.toMutableList(linkedHashMap2.values());
                List<Pair> zip3 = CollectionsKt.zip(arrayList5, arrayList6);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(z53.a(zip3, 16));
                for (Pair pair5 : zip3) {
                    Pair pair6 = TuplesKt.to(pair5.getFirst(), pair5.getSecond());
                    linkedHashMap3.put(pair6.getFirst(), pair6.getSecond());
                }
                wt0.y = CollectionsKt.toMutableList((Collection) linkedHashMap3.keySet());
                wt0.x = CollectionsKt.toMutableList(linkedHashMap3.values());
                wt0.k = CollectionsKt.toMutableList((Collection) linkedHashSet);
                arrayList2.add(wt0);
            }
        }
        if (bi8.f2380a) {
            StringBuilder sb = new StringBuilder("[mergeMediaDataEntries] costTime:");
            kg8 kg8 = kg8.f6299a;
            n4c.a(currentTimeMillis, sb, "Search.MediaDataEntryHelper");
        }
        return arrayList2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x0121 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0116 A[SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<com.oplus.aiunit.vision.wt0> d(com.oplus.andes.photos.kit.search.common.DataObserver$Operation r15) {
        /*
        // Method dump skipped, instructions count: 739
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hjc.d(com.oplus.andes.photos.kit.search.common.DataObserver$Operation):java.util.List");
    }

    public static ArrayList e(String str, Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            if (cursor.getCount() == 0) {
                kg8.K("Search.MediaDataEntryHelper", "[queryReqToMediaDataEntry] Query " + str + " no result!", null);
                return arrayList;
            }
            arrayList.addAll(a(cursor));
            if (Intrinsics.areEqual(str, "geo_route")) {
                return c(arrayList, mjc.INSTANCE);
            }
            return c(arrayList, njc.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.o("Search.MediaDataEntryHelper", "[queryReqToMediaDataEntry] Query " + str + " failed! ", c2);
            }
            return arrayList;
        }
    }

    public final ArrayList b(String str, int i, a aVar, DataObserver$Operation dataObserver$Operation) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (dataObserver$Operation == DataObserver$Operation.DELETE) {
            for (String str2 : aVar.d) {
                if (bi8.f2380a) {
                    kg8.e("Search.MediaDataEntryHelper", "[cursorBuildByQueryReq] DELETE _id:" + str2, null);
                }
                arrayList.add(new wt0(Integer.parseInt(str2), -1, -1, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -1, -1, -1, null, null));
            }
            aVar.d.clear();
            return arrayList;
        }
        aVar.a(dataObserver$Operation, new ijc(dataObserver$Operation, str, i, this, arrayList));
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("Search.MediaDataEntryHelper", "[cursorBuildByQueryReq] tableType:" + str + " cursor build failed!", r0);
        }
        if (bi8.f2380a) {
            StringBuilder sb = new StringBuilder("[cursorBuildByQueryReq] cost:");
            kg8 kg8 = kg8.f6299a;
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append(",size:");
            sb.append(arrayList.size());
            kg8.e("Search.MediaDataEntryHelper", sb.toString(), null);
        }
        return arrayList;
    }
}
