package com.oplus.gallery.framework.abilities.search.dmpsync.processor;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpTableChangeProcessor.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 176)
@SourceDebugExtension({"SMAP\nDmpTableChangeProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpTableChangeProcessor.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/processor/DmpTableChangeProcessor$onTableChange$1\n*L\n1#1,102:1\n*E\n"})
/* loaded from: classes9.dex */
public final class DmpTableChangeProcessor$onTableChange$1 extends Lambda implements Function0<String> {
    final /* synthetic */ HashSet<Object> $dataSet;
    final /* synthetic */ int $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DmpTableChangeProcessor$onTableChange$1(HashSet<Object> hashSet, int i) {
        super(0);
        this.$dataSet = hashSet;
        this.$type = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onTableChange size:" + this.$dataSet.size() + ", type:" + this.$type;
    }
}
