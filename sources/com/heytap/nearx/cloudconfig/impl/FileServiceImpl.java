package com.heytap.nearx.cloudconfig.impl;

import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.EntityProvider;
import com.heytap.nearx.cloudconfig.api.FileService;
import com.heytap.nearx.cloudconfig.observable.Observable;
import com.heytap.nearx.cloudconfig.observable.OnSubscribe;
import com.heytap.nearx.cloudconfig.stat.Const;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j0c;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.BusinessConstants;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FileServiceImpl.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0002J\u001b\u0010\u000b\u001a\u00020\u00052\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0016R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/impl/FileServiceImpl;", "Lcom/heytap/nearx/cloudconfig/api/FileService;", "", "", TriggerEvent.NOTIFICATION_TAG, "", "print", "Lcom/heytap/nearx/cloudconfig/api/EntityProvider;", "provider", "watch$com_heytap_nearx_cloudconfig", "(Lcom/heytap/nearx/cloudconfig/api/EntityProvider;)V", "watch", "configId", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "Ljava/io/File;", "observeFile", BusinessConstants.AI_RECALL_RESOURCE_FILE, "", "listFiles", "Ljava/util/concurrent/ConcurrentHashMap;", "fileMap", "Ljava/util/concurrent/ConcurrentHashMap;", "configObservableMap", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", Const.PACKAGE_NAME, "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "Lcom/oplus/aiunit/vision/j0c;", "logger", "Lcom/oplus/aiunit/vision/j0c;", "<init>", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/oplus/aiunit/vision/j0c;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FileServiceImpl implements FileService {
    private final CloudConfigCtrl cloudconfig;
    private final j0c logger;
    private final ConcurrentHashMap<String, File> fileMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Observable<File>> configObservableMap = new ConcurrentHashMap<>();

    public FileServiceImpl(CloudConfigCtrl cloudConfigCtrl, j0c j0c) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, Const.PACKAGE_NAME);
        Intrinsics.checkParameterIsNotNull(j0c, "logger");
        this.cloudconfig = cloudConfigCtrl;
        this.logger = j0c;
    }

    private final void print(Object obj, String str) {
        j0c.b(this.logger, str, String.valueOf(obj), null, 12);
    }

    public static /* synthetic */ void print$default(FileServiceImpl fileServiceImpl, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = "FileService";
        }
        fileServiceImpl.print(obj, str);
    }

    @Override // com.heytap.nearx.cloudconfig.api.FileService
    public File file(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        File file = this.fileMap.get(str);
        if (file != null) {
            return file;
        }
        this.cloudconfig.preloadIfConfigUnExists$com_heytap_nearx_cloudconfig(str);
        Unit unit = Unit.INSTANCE;
        print$default(this, if3.a("config【", str, "】 is uncached, check file online .. "), null, 1, null);
        return null;
    }

    @Override // com.heytap.nearx.cloudconfig.api.FileService
    public List<File> listFiles() {
        Collection<File> values = this.fileMap.values();
        Intrinsics.checkExpressionValueIsNotNull(values, "fileMap.values");
        return CollectionsKt.toList(values);
    }

    @Override // com.heytap.nearx.cloudconfig.api.FileService
    public Observable<File> observeFile(String str) {
        Intrinsics.checkParameterIsNotNull(str, "configId");
        ConcurrentHashMap<String, Observable<File>> concurrentHashMap = this.configObservableMap;
        Observable<File> observable = concurrentHashMap.get(str);
        if (observable == null) {
            CloudConfigCtrl.newEntityProvider$com_heytap_nearx_cloudconfig$default(this.cloudconfig, str, 2, false, 4, null);
            observable = Observable.Companion.create(new OnSubscribe<File>(this, str) { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$observeFile$$inlined$getOrPut$lambda$1
                final /* synthetic */ String $configId$inlined;
                final /* synthetic */ FileServiceImpl this$0;

                {
                    this.this$0 = r1;
                    this.$configId$inlined = r2;
                }

                @Override // com.heytap.nearx.cloudconfig.observable.OnSubscribe
                public void call(Function1<? super File, Unit> function1) {
                    Intrinsics.checkParameterIsNotNull(function1, "subscriber");
                    File file = this.this$0.file(this.$configId$inlined);
                    if (file != null) {
                        function1.invoke(file);
                    }
                }
            }, new Function0<Unit>(this, str) { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$observeFile$$inlined$getOrPut$lambda$2
                final /* synthetic */ String $configId$inlined;
                final /* synthetic */ FileServiceImpl this$0;

                {
                    this.this$0 = r1;
                    this.$configId$inlined = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.configObservableMap.remove(this.$configId$inlined);
                }
            });
            Observable<File> putIfAbsent = concurrentHashMap.putIfAbsent(str, observable);
            if (putIfAbsent != null) {
                observable = putIfAbsent;
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(observable, "configObservableMap.getO…)\n            }\n        }");
        return observable;
    }

    public final void watch$com_heytap_nearx_cloudconfig(EntityProvider<?> entityProvider) {
        Intrinsics.checkParameterIsNotNull(entityProvider, "provider");
        if (entityProvider instanceof EntityFileProvider) {
            ((EntityFileProvider) entityProvider).observeFileChanged(new Function2<String, File, Unit>(this) { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$watch$1
                final /* synthetic */ FileServiceImpl this$0;

                {
                    this.this$0 = r1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, File file) {
                    invoke(str, file);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, File file) {
                    Intrinsics.checkParameterIsNotNull(str, "configId");
                    Intrinsics.checkParameterIsNotNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                    if (!Intrinsics.areEqual((File) this.this$0.fileMap.get(str), file)) {
                        this.this$0.fileMap.put(str, file);
                        ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (Intrinsics.areEqual((String) entry.getKey(), str)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            ((Observable) entry2.getValue()).invoke$com_heytap_nearx_cloudconfig(file);
                        }
                        FileServiceImpl fileServiceImpl = this.this$0;
                        FileServiceImpl.print$default(fileServiceImpl, "on File configChanged: " + str + " -> " + file + " ..", null, 1, null);
                    }
                }
            });
        }
        if (entityProvider instanceof EntityPluginFileProvider) {
            ((EntityPluginFileProvider) entityProvider).observeFileChanged(new Function2<String, File, Unit>(this) { // from class: com.heytap.nearx.cloudconfig.impl.FileServiceImpl$watch$2
                final /* synthetic */ FileServiceImpl this$0;

                {
                    this.this$0 = r1;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str, File file) {
                    invoke(str, file);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str, File file) {
                    Intrinsics.checkParameterIsNotNull(str, "configId");
                    Intrinsics.checkParameterIsNotNull(file, BusinessConstants.AI_RECALL_RESOURCE_FILE);
                    if (!Intrinsics.areEqual((File) this.this$0.fileMap.get(str), file)) {
                        this.this$0.fileMap.put(str, file);
                        ConcurrentHashMap concurrentHashMap = this.this$0.configObservableMap;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : concurrentHashMap.entrySet()) {
                            if (Intrinsics.areEqual((String) entry.getKey(), str)) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            ((Observable) entry2.getValue()).invoke$com_heytap_nearx_cloudconfig(file);
                        }
                        FileServiceImpl fileServiceImpl = this.this$0;
                        FileServiceImpl.print$default(fileServiceImpl, "on File configChanged: " + str + " -> " + file + " ..", null, 1, null);
                    }
                }
            });
        }
    }
}
