package carambola;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import carambola.grapefruit;
import carambola.watermelon;
import cherry.a;
import com.google.protobuf.ByteString;
import com.oplus.aiunit.vision.bdo;
import com.oplus.aiunit.vision.sn4;
import com.oplus.aiunit.vision.z53;
import com.oplus.interconnect.share.InternalShareAgentClient;
import com.oplus.interconnect.share.InternalSharedButtonParams;
import com.oplus.interconnect.share.InternalSharedCardContentParams;
import com.oplus.interconnect.share.InternalSharedCardParams;
import com.oplus.interconnect.share.InternalSharedData;
import com.oplus.interconnect.share.InternalSharedRecord;
import com.oplus.interconnect.share.InternalSharedThumbnailParams;
import com.oplus.interconnect.share.RejectShareParams;
import com.oplus.interconnect.share.ResumeShareParams;
import com.oplus.interconnect.share.SealedResult;
import com.oplus.interconnect.share.ShareParams;
import com.oplus.interconnect.share.sdk.ShareAgent;
import com.oplus.interconnect.share.sdk.ShareOperationCallback;
import com.oplus.interconnect.share.sdk.data.ButtonOptions;
import com.oplus.interconnect.share.sdk.data.ButtonOptionsKt;
import com.oplus.interconnect.share.sdk.data.CardContent;
import com.oplus.interconnect.share.sdk.data.CardContentKt;
import com.oplus.interconnect.share.sdk.data.CardOptions;
import com.oplus.interconnect.share.sdk.data.RejectReason;
import com.oplus.interconnect.share.sdk.data.ResultCode;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.SharedRecord;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import com.oplus.interconnect.share.sdk.data.TextLine;
import com.oplus.interconnect.share.sdk.data.Thumbnail;
import com.oplus.interconnect.share.sdk.data.ThumbnailContent;
import com.oplus.interconnect.share.sdk.data.ThumbnailContentKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;
import watermelon.b;
import watermelon.cherry;

/* compiled from: ShareAgentImpl.kt */
@SourceDebugExtension({"SMAP\nShareAgentImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareAgentImpl.kt\ncom/oplus/interconnect/share/sdk/impl/ShareAgentImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,288:1\n1549#2:289\n1620#2,3:290\n766#2:293\n857#2,2:294\n1549#2:296\n1620#2,3:297\n1549#2:300\n1620#2,2:301\n1622#2:304\n1549#2:305\n1620#2,3:306\n1#3:303\n*S KotlinDebug\n*F\n+ 1 ShareAgentImpl.kt\ncom/oplus/interconnect/share/sdk/impl/ShareAgentImpl\n*L\n181#1:289\n181#1:290,3\n246#1:293\n246#1:294,2\n271#1:296\n271#1:297,3\n276#1:300\n276#1:301,2\n276#1:304\n281#1:305\n281#1:306,3\n*E\n"})
/* loaded from: classes.dex */
public final class grapefruit implements ShareAgent {

    /* renamed from: a  reason: collision with root package name */
    public final Context f368a;
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final b f = b.a.a("ShareAgent");
    public final bdo g = new bdo();

    /* compiled from: ShareAgentImpl.kt */
    /* loaded from: classes.dex */
    public static final class carambola extends Lambda implements Function3<String, byte[], Bundle, Boolean> {

        /* renamed from: carambola  reason: collision with root package name */
        public final /* synthetic */ Function3<String, byte[], Bundle, Boolean> f369carambola;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public carambola(carambola carambola2) {
            super(3);
            this.f369carambola = carambola2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public final Boolean invoke(String str, byte[] bArr, Bundle bundle) {
            return this.f369carambola.invoke(str, bArr, bundle);
        }
    }

    public grapefruit(Context context, String str, String str2, String str3, int i) {
        this.f368a = context;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }

    public static InternalSharedData a(SharedData sharedData) {
        InternalSharedData.Builder newBuilder = InternalSharedData.newBuilder();
        String geSharedDataName = sharedData.geSharedDataName();
        if (geSharedDataName == null) {
            geSharedDataName = "";
        }
        newBuilder.setName(geSharedDataName);
        List<SharedRecord> records = sharedData.getRecords();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(records, 10));
        for (SharedRecord sharedRecord : records) {
            InternalSharedRecord.Builder newBuilder2 = InternalSharedRecord.newBuilder();
            newBuilder2.setType(sharedRecord.getType().getValue());
            String content = sharedRecord.getContent();
            if (content == null) {
                content = "";
            }
            newBuilder2.setContent(content);
            byte[] extraData = sharedRecord.getExtraData();
            if (extraData == null) {
                extraData = new byte[0];
            }
            newBuilder2.setExtras(ByteString.copyFrom(extraData));
            String uri = sharedRecord.getUri();
            if (uri == null) {
                uri = "";
            }
            newBuilder2.setUri(uri);
            arrayList.add(newBuilder2.build());
        }
        newBuilder.addAllRecords(arrayList);
        List<String> pkgNames = sharedData.getPkgNames();
        if (pkgNames == null) {
            pkgNames = CollectionsKt.emptyList();
        }
        newBuilder.addAllPackageNames(pkgNames);
        return (InternalSharedData) newBuilder.build();
    }

    public static ArrayList c(SharedData sharedData, CardOptions cardOptions) {
        CardContent cardContent;
        List<TextLine> textLines;
        String uri;
        ThumbnailContent thumbnail;
        List<Thumbnail> thumbnailList;
        ArrayList arrayList = new ArrayList();
        if (!(cardOptions == null || (thumbnail = cardOptions.getThumbnail()) == null || (thumbnailList = thumbnail.getThumbnailList()) == null)) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(thumbnailList, 10));
            for (Thumbnail thumbnail2 : thumbnailList) {
                String uri2 = thumbnail2.getUri();
                if (!(uri2 == null || uri2.length() == 0 || Intrinsics.areEqual(thumbnail2.getUri(), "null"))) {
                    arrayList.add(thumbnail2.getUri());
                }
                arrayList2.add(Unit.INSTANCE);
            }
        }
        if (!(cardOptions == null || (cardContent = cardOptions.getCardContent()) == null || (textLines = cardContent.getTextLines()) == null)) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(textLines, 10));
            for (TextLine textLine : textLines) {
                Thumbnail icon = textLine.getIcon();
                Boolean bool = null;
                if (!(icon == null || (uri = icon.getUri()) == null)) {
                    if (uri.length() <= 0 || Intrinsics.areEqual(uri, "null")) {
                        uri = null;
                    }
                    if (uri != null) {
                        bool = Boolean.valueOf(arrayList.add(uri));
                    }
                }
                arrayList3.add(bool);
            }
        }
        List<SharedRecord> records = sharedData.getRecords();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(records, 10));
        for (SharedRecord sharedRecord : records) {
            String uri3 = sharedRecord.getUri();
            if (!(uri3 == null || uri3.length() == 0 || Intrinsics.areEqual(sharedRecord.getUri(), "null"))) {
                arrayList.add(sharedRecord.getUri());
            }
            arrayList4.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public final SealedResult b(Function0<byte[]> function0) {
        try {
            return SealedResult.parseFrom(function0.invoke());
        } catch (Exception e) {
            String a2 = sn4.a("not support share ", e);
            b bVar = this.f;
            bVar.getClass();
            bVar.a(a2, cherry.carambola.grapefruit);
            return SealedResult.newBuilder().setResultCode(ResultCode.INTERNAL_ERROR.getValue()).build();
        }
    }

    public final void d(ArrayList arrayList) {
        String b = z53.b(arrayList, new StringBuilder("uri list length："));
        b bVar = this.f;
        bVar.getClass();
        bVar.a(b, cherry.carambola.f16403carambola);
        CompletableFuture supplyAsync = CompletableFuture.supplyAsync(new Supplier(arrayList, this) { // from class: com.oplus.aiunit.vision.pfo

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f8488a;
            public final /* synthetic */ grapefruit b;

            {
                this.f8488a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                long currentTimeMillis = System.currentTimeMillis();
                List list = this.f8488a;
                if (list.size() > 20) {
                    list = CollectionsKt.slice(list, new IntRange(0, 20));
                }
                Iterator it = list.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    grapefruit grapefruit = this.b;
                    if (hasNext) {
                        grapefruit.g.a(grapefruit.f368a, "com.heytap.accessory", (String) it.next());
                    } else {
                        b bVar2 = grapefruit.f;
                        bVar2.getClass();
                        bVar2.a("grantPtc:" + (System.currentTimeMillis() - currentTimeMillis), cherry.carambola.f16403carambola);
                        return Unit.INSTANCE;
                    }
                }
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (true ^ StringsKt__StringsJVMKt.startsWith$default((String) next, "content://media", false, 2, null)) {
                arrayList2.add(next);
            }
        }
        bVar.a(z53.b(arrayList2, new StringBuilder("uri list length：")), cherry.carambola.f16403carambola);
        CompletableFuture.allOf(supplyAsync, CompletableFuture.supplyAsync(new Supplier(arrayList2, this) { // from class: com.oplus.aiunit.vision.qfo

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f8977a;
            public final /* synthetic */ grapefruit b;

            {
                this.f8977a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it2 = this.f8977a.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    grapefruit grapefruit = this.b;
                    if (hasNext) {
                        grapefruit.g.a(grapefruit.f368a, "com.coloros.oshare", (String) it2.next());
                    } else {
                        b bVar2 = grapefruit.f;
                        bVar2.getClass();
                        bVar2.a("grantOShare:" + (System.currentTimeMillis() - currentTimeMillis), cherry.carambola.f16403carambola);
                        return Unit.INSTANCE;
                    }
                }
            }
        }), CompletableFuture.supplyAsync(new Supplier(arrayList2, this) { // from class: com.oplus.aiunit.vision.rfo

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ List f9455a;
            public final /* synthetic */ grapefruit b;

            {
                this.f9455a = r1;
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it2 = this.f9455a.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    grapefruit grapefruit = this.b;
                    if (hasNext) {
                        grapefruit.g.a(grapefruit.f368a, "com.oneplus.oshare", (String) it2.next());
                    } else {
                        b bVar2 = grapefruit.f;
                        bVar2.getClass();
                        bVar2.a("grantOnePlus:" + (System.currentTimeMillis() - currentTimeMillis), cherry.carambola.f16403carambola);
                        return Unit.INSTANCE;
                    }
                }
            }
        })).join();
    }

    @Override // com.oplus.interconnect.share.sdk.ShareAgent
    public final void registerShareOperationCallback(ShareOperationCallback shareOperationCallback) {
        b bVar = this.f;
        bVar.getClass();
        bVar.a("registerShareOperationCallback start,callback:" + shareOperationCallback, cherry.carambola.f16403carambola);
        ShareParams.Builder newBuilder = ShareParams.newBuilder();
        InternalShareAgentClient.Builder newBuilder2 = InternalShareAgentClient.newBuilder();
        newBuilder2.setAgentId(this.b);
        newBuilder2.setPkg(this.c);
        newBuilder2.setPid(this.d);
        newBuilder2.setAppName(this.e);
        newBuilder.setClient(newBuilder2.build());
        a.b(this.f368a, "registerShareOperationCallback", newBuilder.build().toByteArray(), new Bundle(), new carambola(new carambola(this, shareOperationCallback)));
    }

    @Override // com.oplus.interconnect.share.sdk.ShareAgent
    @SuppressLint({"NewApi"})
    public final CompletableFuture<TaskResult> rejectShare(RejectReason rejectReason) {
        b bVar = this.f;
        bVar.getClass();
        bVar.a("rejectShare start", cherry.carambola.f16403carambola);
        return CompletableFuture.supplyAsync(new Supplier(rejectReason) { // from class: com.oplus.aiunit.vision.ofo
            public final /* synthetic */ RejectReason b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                grapefruit grapefruit = grapefruit.this;
                grapefruit.getClass();
                RejectShareParams.Builder newBuilder = RejectShareParams.newBuilder();
                InternalShareAgentClient.Builder newBuilder2 = InternalShareAgentClient.newBuilder();
                newBuilder2.setAgentId(grapefruit.b);
                newBuilder2.setPkg(grapefruit.c);
                newBuilder2.setPid(grapefruit.d);
                newBuilder2.setAppName(grapefruit.e);
                newBuilder.setClient(newBuilder2.build());
                newBuilder.setReason(this.b.getValue());
                b bVar2 = grapefruit.f;
                bVar2.getClass();
                cherry.carambola carambola2 = cherry.carambola.f16403carambola;
                bVar2.a("ipcRejectShare", carambola2);
                TaskResult taskResult = new TaskResult(SealedResult.parseFrom(a.a(grapefruit.f368a, "rejectShare", newBuilder.build().toByteArray(), null, 42)).getResultCode());
                bVar2.a("reject share sealedResult: " + taskResult, carambola2);
                return taskResult;
            }
        });
    }

    @Override // com.oplus.interconnect.share.sdk.ShareAgent
    @SuppressLint({"NewApi"})
    public final CompletableFuture<TaskResult> resumeShare(SharedData sharedData) {
        b bVar = this.f;
        bVar.getClass();
        bVar.a("resumeShare start", cherry.carambola.f16403carambola);
        return CompletableFuture.supplyAsync(new Supplier(sharedData) { // from class: com.oplus.aiunit.vision.nfo
            public final /* synthetic */ SharedData b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                grapefruit grapefruit = grapefruit.this;
                b bVar2 = grapefruit.f;
                StringBuilder sb = new StringBuilder("resumeShare,SharedData:");
                SharedData sharedData2 = this.b;
                sb.append(sharedData2);
                String sb2 = sb.toString();
                bVar2.getClass();
                cherry.carambola carambola2 = cherry.carambola.f16403carambola;
                bVar2.a(sb2, carambola2);
                ArrayList c = grapefruit.c(sharedData2, null);
                long currentTimeMillis = System.currentTimeMillis();
                grapefruit.d(c);
                String a2 = gg8.a(System.currentTimeMillis(), currentTimeMillis, new StringBuilder("resumeShare grant time："));
                b bVar3 = grapefruit.f;
                bVar3.getClass();
                bVar3.a(a2, carambola2);
                ResumeShareParams.Builder newBuilder = ResumeShareParams.newBuilder();
                InternalShareAgentClient.Builder newBuilder2 = InternalShareAgentClient.newBuilder();
                newBuilder2.setAgentId(grapefruit.b);
                newBuilder2.setPkg(grapefruit.c);
                newBuilder2.setPid(grapefruit.d);
                newBuilder2.setAppName(grapefruit.e);
                newBuilder.setClient(newBuilder2.build());
                newBuilder.setData(grapefruit.a(sharedData2));
                bVar3.a("ipcResumeShare", carambola2);
                SealedResult b = grapefruit.b(new carambola.cherry(grapefruit, newBuilder.build()));
                bVar3.a("resumeShare sealedResult: " + b, carambola2);
                return new TaskResult(b.getResultCode());
            }
        });
    }

    @Override // com.oplus.interconnect.share.sdk.ShareAgent
    @SuppressLint({"NewApi"})
    public final CompletableFuture<TaskResult> share(SharedData sharedData, CardOptions cardOptions, boolean z) {
        b bVar = this.f;
        bVar.getClass();
        bVar.a("share start", cherry.carambola.f16403carambola);
        return CompletableFuture.supplyAsync(new Supplier(sharedData, cardOptions, z) { // from class: com.oplus.aiunit.vision.mfo
            public final /* synthetic */ SharedData b;
            public final /* synthetic */ CardOptions c;
            public final /* synthetic */ boolean d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                InternalSharedButtonParams internalSharedButtonParams;
                InternalSharedThumbnailParams internalSharedThumbnailParams;
                InternalSharedCardContentParams internalSharedCardContentParams;
                grapefruit grapefruit = grapefruit.this;
                b bVar2 = grapefruit.f;
                StringBuilder sb = new StringBuilder("share,SharedData:");
                SharedData sharedData2 = this.b;
                sb.append(sharedData2);
                sb.append(",CardOptions:");
                CardOptions cardOptions2 = this.c;
                sb.append(cardOptions2);
                sb.append(",isReShare:");
                boolean z2 = this.d;
                sb.append(z2);
                String sb2 = sb.toString();
                bVar2.getClass();
                cherry.carambola carambola2 = cherry.carambola.f16403carambola;
                bVar2.a(sb2, carambola2);
                ArrayList c = grapefruit.c(sharedData2, cardOptions2);
                long currentTimeMillis = System.currentTimeMillis();
                grapefruit.d(c);
                String a2 = gg8.a(System.currentTimeMillis(), currentTimeMillis, new StringBuilder("share grant time："));
                b bVar3 = grapefruit.f;
                bVar3.getClass();
                bVar3.a(a2, carambola2);
                ShareParams.Builder newBuilder = ShareParams.newBuilder();
                InternalShareAgentClient.Builder newBuilder2 = InternalShareAgentClient.newBuilder();
                newBuilder2.setAgentId(grapefruit.b);
                newBuilder2.setPkg(grapefruit.c);
                newBuilder2.setPid(grapefruit.d);
                newBuilder2.setAppName(grapefruit.e);
                newBuilder.setClient(newBuilder2.build());
                newBuilder.setData(grapefruit.a(sharedData2));
                InternalSharedCardParams.Builder newBuilder3 = InternalSharedCardParams.newBuilder();
                newBuilder3.setType(cardOptions2.getCardType().getValue());
                newBuilder3.setTitle(cardOptions2.getTitle());
                String description = cardOptions2.getDescription();
                if (description == null) {
                    description = "";
                }
                newBuilder3.setDescription(description);
                Map<String, String> extraData = cardOptions2.getExtraData();
                if (extraData == null) {
                    extraData = MapsKt.emptyMap();
                }
                newBuilder3.putAllExtras(extraData);
                ButtonOptions buttonOptions = cardOptions2.getButtonOptions();
                if (buttonOptions == null || (internalSharedButtonParams = ButtonOptionsKt.toInternalButtonParams(buttonOptions)) == null) {
                    internalSharedButtonParams = InternalSharedButtonParams.getDefaultInstance();
                }
                newBuilder3.setButtonParams(internalSharedButtonParams);
                ThumbnailContent thumbnail = cardOptions2.getThumbnail();
                if (thumbnail == null || (internalSharedThumbnailParams = ThumbnailContentKt.toInternalThumbnailParams(thumbnail)) == null) {
                    internalSharedThumbnailParams = InternalSharedThumbnailParams.getDefaultInstance();
                }
                newBuilder3.setThumbnailContentParams(internalSharedThumbnailParams);
                CardContent cardContent = cardOptions2.getCardContent();
                if (cardContent == null || (internalSharedCardContentParams = CardContentKt.toInternalCardContentParams(cardContent)) == null) {
                    internalSharedCardContentParams = InternalSharedCardContentParams.getDefaultInstance();
                }
                newBuilder3.setCardContentParams(internalSharedCardContentParams);
                newBuilder3.setTitleAlignment(cardOptions2.getTitleAlignment().getValue());
                newBuilder.setCard(newBuilder3.build());
                newBuilder.setIsReShare(z2);
                bVar3.a("ipcShare", carambola2);
                SealedResult b = grapefruit.b(new watermelon(grapefruit, newBuilder.build()));
                bVar3.a("share sealedResult: " + b, carambola2);
                return new TaskResult(b.getResultCode());
            }
        });
    }
}
