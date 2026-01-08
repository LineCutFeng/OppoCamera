package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MetadataRecoveryProcessor.kt */
@SourceDebugExtension({"SMAP\nMetadataRecoveryProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetadataRecoveryProcessor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/metadatasync/MetadataRecoveryProcessor$getMatchedMapByFilePath$1$1$renameSuccess$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,650:1\n1#2:651\n*E\n"})
/* loaded from: classes9.dex */
public final class szc extends Lambda implements Function2<String, String, Unit> {
    final /* synthetic */ a $imageDB;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public szc(a aVar) {
        super(2);
        this.$imageDB = aVar;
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
        if (this.$imageDB.q()) {
            ixb.f5668a.r(this.$imageDB.D, xn.a("_original_data", str));
        }
    }
}
