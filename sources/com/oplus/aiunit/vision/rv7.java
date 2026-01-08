package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilePathErrorProcessor.kt */
@SourceDebugExtension({"SMAP\nFilePathErrorProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePathErrorProcessor.kt\ncom/oplus/cloudkitlib/metadata/FilePathErrorProcessor$renameToShortName$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
/* loaded from: classes7.dex */
public final class rv7 extends Lambda implements Function2<String, String, Unit> {
    final /* synthetic */ a $imageFile;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rv7(a aVar) {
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
        if (this.$imageFile.q()) {
            ixb.f5668a.r(this.$imageFile.D, xn.a("_original_data", str));
        }
    }
}
