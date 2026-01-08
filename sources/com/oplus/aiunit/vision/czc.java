package com.oplus.aiunit.vision;

import com.google.gson.JsonObject;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.oplus.gallery.framework.abilities.ocloudsync.statistics.CloudSyncTrackHelper;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataBackupProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataBackupProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataBackupProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupProcessor$processOriginalDataConflict$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,820:1\n1855#2,2:821\n*S KotlinDebug\n*F\n+ 1 MetadataBackupProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupProcessor$processOriginalDataConflict$1\n*L\n405#1:821,2\n*E\n"})
/* loaded from: classes9.dex */
public final class czc extends Lambda implements Function2<String, List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a>, Unit> {
    public static final czc INSTANCE = new czc();

    /* compiled from: MetadataBackupProcessor.kt */
    @SourceDebugExtension({"SMAP\nMetadataBackupProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataBackupProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataBackupProcessor$processOriginalDataConflict$1$1$singleResult$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,820:1\n1#2:821\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function2<String, String, Unit> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a $imageFile;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar) {
            super(2);
            this.$imageFile = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
            invoke(str, str2);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "originalData");
            Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 1>");
            ixb.f5668a.r(this.$imageFile.D, xn.a("_original_data", str));
        }
    }

    public czc() {
        super(2);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> list) {
        invoke(str, list);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, List<com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a> list) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(list, "imageFileList");
        com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a remove = list.remove(0);
        for (com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a aVar : list) {
            if (aVar.q()) {
                if (!gzc.l(aVar, new a(aVar))) {
                    SimpleDateFormat simpleDateFormat = CloudSyncTrackHelper.f14198a;
                    Intrinsics.checkNotNullParameter(remove, "retainImageFile");
                    Intrinsics.checkNotNullParameter(aVar, "renameFailImageFile");
                    String b = AccountManager.f14172a.c().b();
                    JsonObject jsonObject = new JsonObject();
                    SimpleDateFormat simpleDateFormat2 = CloudSyncTrackHelper.f14198a;
                    jsonObject.addProperty("retain_meta_data_info", ydb.h(CloudSyncTrackHelper.e(b, remove)));
                    jsonObject.addProperty("rename_fail_meta_data_info", ydb.h(CloudSyncTrackHelper.e(b, aVar)));
                    String jsonElement = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(jsonElement, "toString(...)");
                    CloudSyncTrackHelper.u(0, "backup_prepare_original_data_conflict", "backup_metadata", jsonElement);
                }
                kg8.F("MetadataBackupProcessor", "[processOriginalDataConflict], rename " + aVar);
            }
        }
    }
}
