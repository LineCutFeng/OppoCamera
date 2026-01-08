package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.TransactionTooLargeException;
import carambola.dates;
import carambola.durian;
import carambola.lime;
import cherry.grapefruit;
import com.oplus.interconnect.share.InternalShareAgentClient;
import com.oplus.interconnect.share.InternalSharedData;
import com.oplus.interconnect.share.InternalSharedRecord;
import com.oplus.interconnect.share.SealedResult;
import com.oplus.interconnect.share.ShareRegisterParams;
import com.oplus.interconnect.share.sdk.Share;
import com.oplus.interconnect.share.sdk.ShareEventCallback;
import com.oplus.interconnect.share.sdk.data.MimeTypeKt;
import com.oplus.interconnect.share.sdk.data.ResultCode;
import com.oplus.interconnect.share.sdk.data.ShareEvent;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.SharedRecord;
import com.oplus.interconnect.share.sdk.data.TaskResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.DebugKt;
import watermelon.b;
import watermelon.cherry;

/* compiled from: ShareClientImpl.kt */
@SourceDebugExtension({"SMAP\nShareClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareClientImpl.kt\ncom/oplus/interconnect/share/sdk/impl/ShareClientImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,278:1\n1#2:279\n1747#3,3:280\n1549#3:283\n1620#3,3:284\n*S KotlinDebug\n*F\n+ 1 ShareClientImpl.kt\ncom/oplus/interconnect/share/sdk/impl/ShareClientImpl\n*L\n216#1:280,3\n259#1:283\n259#1:284,3\n*E\n"})
/* loaded from: classes.dex */
public final class fgo implements Share {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4128a;
    public final b b = b.a.a("ShareClient");
    public final ExecutorService c = Executors.newSingleThreadExecutor();
    public final List<String> d = CollectionsKt.listOf((Object[]) new String[]{"OPPO", "OnePlus", "realme"});

    public fgo(Context context) {
        this.f4128a = context;
    }

    public static SharedData c(byte[] bArr) {
        InternalSharedData parseFrom = InternalSharedData.parseFrom(bArr);
        List<InternalSharedRecord> recordsList = parseFrom.getRecordsList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(recordsList, 10));
        for (InternalSharedRecord internalSharedRecord : recordsList) {
            arrayList.add(new SharedRecord(MimeTypeKt.toMimeType(internalSharedRecord.getType()), internalSharedRecord.getContent(), internalSharedRecord.getUri(), internalSharedRecord.getExtras().toByteArray()));
        }
        return new SharedData(CollectionsKt.toMutableList((Collection) arrayList), parseFrom.getPackageNamesList(), parseFrom.getName());
    }

    public final InternalShareAgentClient a() {
        String str;
        InternalShareAgentClient.Builder newBuilder = InternalShareAgentClient.newBuilder();
        newBuilder.setAgentId(String.valueOf(System.identityHashCode(this)));
        Context context = this.f4128a;
        newBuilder.setPkg(context.getPackageName());
        newBuilder.setPid(Process.myPid());
        try {
            str = context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
        } catch (Exception e) {
            b bVar = this.b;
            bVar.getClass();
            bVar.a("get app name error, " + e.getMessage(), cherry.carambola.grapefruit);
            str = "";
        }
        newBuilder.setAppName(str);
        return newBuilder.build();
    }

    public final SealedResult b(Function0<byte[]> function0) {
        b bVar = this.b;
        try {
            return SealedResult.parseFrom(function0.invoke());
        } catch (TransactionTooLargeException e) {
            bVar.getClass();
            bVar.a("TransactionTooLargeException： " + e, cherry.carambola.grapefruit);
            return SealedResult.newBuilder().setResultCode(ResultCode.PARAMETER_ERROR.getValue()).build();
        } catch (Exception e2) {
            bVar.getClass();
            bVar.a("not support share " + e2, cherry.carambola.grapefruit);
            return SealedResult.newBuilder().setResultCode(ResultCode.INTERNAL_ERROR.getValue()).build();
        }
    }

    public final boolean d() {
        String str = Build.BRAND;
        List<String> list = this.d;
        boolean z = list instanceof Collection;
        b bVar = this.b;
        if (!z || !list.isEmpty()) {
            for (String str2 : list) {
                if (StringsKt__StringsJVMKt.equals(str2, str, true)) {
                    try {
                        Bundle bundle = this.f4128a.getPackageManager().getApplicationInfo("com.heytap.accessory", 128).metaData;
                        if (bundle != null) {
                            if (bundle.containsKey("oplus_interconnect_share")) {
                                return true;
                            }
                        }
                    } catch (Exception unused) {
                    }
                    bVar.getClass();
                    bVar.a("meta data not exist", cherry.carambola.grapefruit);
                    return false;
                }
            }
        }
        bVar.getClass();
        bVar.a("device brand not support", cherry.carambola.grapefruit);
        return false;
    }

    @Override // com.oplus.interconnect.share.sdk.Share
    public final SharedData getSharedData(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("share_data");
        b bVar = this.b;
        bVar.getClass();
        bVar.a("getSharedData: " + byteArrayExtra, cherry.carambola.f16403carambola);
        if (byteArrayExtra == null) {
            return null;
        }
        try {
            return c(byteArrayExtra);
        } catch (Exception e) {
            bVar.getClass();
            bVar.a("getSharedData: " + e.getMessage(), cherry.carambola.grapefruit);
            return null;
        }
    }

    @Override // com.oplus.interconnect.share.sdk.Share
    public final boolean isTapShareAvailable() {
        return d();
    }

    @Override // com.oplus.interconnect.share.sdk.Share
    @SuppressLint({"NewApi"})
    public final CompletableFuture<TaskResult> off(ShareEvent shareEvent) {
        return CompletableFuture.supplyAsync(new Supplier(shareEvent) { // from class: com.oplus.aiunit.vision.ego
            public final /* synthetic */ ShareEvent b;

            {
                this.b = r2;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                ShareEvent shareEvent2 = this.b;
                fgo fgo = fgo.this;
                fgo.getClass();
                b bVar = fgo.b;
                try {
                    ShareRegisterParams.Builder newBuilder = ShareRegisterParams.newBuilder();
                    newBuilder.setClient(fgo.a());
                    newBuilder.setEvent(shareEvent2.getValue());
                    SealedResult b = fgo.b(new dates(fgo, newBuilder.build()));
                    bVar.getClass();
                    bVar.a("sealedResult: " + b.getResultCode(), cherry.carambola.f16403carambola);
                    grapefruit.f377a.getClass();
                    grapefruit.carambola.b.getValue().c(fgo.f4128a);
                    return new TaskResult(b.getResultCode());
                } catch (Exception e) {
                    bVar.getClass();
                    bVar.a("ipcRequestOff: " + e.getMessage(), cherry.carambola.grapefruit);
                    return new TaskResult(ResultCode.INTERNAL_ERROR.getValue());
                }
            }
        }, this.c);
    }

    @Override // com.oplus.interconnect.share.sdk.Share
    public final CompletableFuture<TaskResult> on(ShareEvent shareEvent, ShareEventCallback shareEventCallback) {
        return CompletableFuture.supplyAsync(new Supplier(shareEvent, shareEventCallback) { // from class: com.oplus.aiunit.vision.dgo
            public final /* synthetic */ ShareEvent b;
            public final /* synthetic */ ShareEventCallback c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                ShareEvent shareEvent2 = this.b;
                ShareEventCallback shareEventCallback2 = this.c;
                fgo fgo = fgo.this;
                b bVar = fgo.b;
                bVar.getClass();
                bVar.a(DebugKt.DEBUG_PROPERTY_VALUE_ON, cherry.carambola.f16404cherry);
                try {
                    if (!fgo.d()) {
                        return new TaskResult(ResultCode.UNAVAILABLE_ERROR.getValue());
                    }
                    ShareRegisterParams.Builder newBuilder = ShareRegisterParams.newBuilder();
                    newBuilder.setClient(fgo.a());
                    newBuilder.setEvent(shareEvent2.getValue());
                    SealedResult b = fgo.b(new durian(fgo, newBuilder.build(), new lime(fgo, shareEventCallback2)));
                    bVar.getClass();
                    bVar.a("sealedResult: " + b.getResultCode(), cherry.carambola.f16403carambola);
                    return new TaskResult(b.getResultCode());
                } catch (Exception e) {
                    while (true) {
                        bVar.getClass();
                        bVar.a("ipcRequestOn: " + e.getMessage(), cherry.carambola.grapefruit);
                        return new TaskResult(ResultCode.INTERNAL_ERROR.getValue());
                    }
                }
            }
        }, this.c);
    }
}
